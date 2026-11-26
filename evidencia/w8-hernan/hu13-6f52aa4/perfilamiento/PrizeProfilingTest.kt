package co.edu.uniandes.vinilos

import android.content.res.Configuration
import android.graphics.Bitmap
import android.graphics.Canvas
import android.os.Debug
import android.os.Looper
import android.os.SystemClock
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.runner.lifecycle.ActivityLifecycleMonitorRegistry
import androidx.test.runner.lifecycle.Stage
import co.edu.uniandes.vinilos.data.*
import co.edu.uniandes.vinilos.model.Prize
import co.edu.uniandes.vinilos.ui.albums.AlbumCatalogFragment
import co.edu.uniandes.vinilos.ui.prizes.PrizeCatalogFragment
import kotlinx.coroutines.runBlocking
import okhttp3.OkHttpClient
import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.*
import org.junit.Assume.assumeTrue
import org.junit.Test
import org.junit.runner.RunWith
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.File
import java.lang.ref.WeakReference
import java.net.URI
import java.util.Collections
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger

/** Herramienta opt-in de diagnóstico; solo escribe en la instancia local aislada3001. */
@RunWith(AndroidJUnit4::class)
class PrizeProfilingTest {
    private val instrumentation get() = InstrumentationRegistry.getInstrumentation()
    private val app get() = ApplicationProvider.getApplicationContext<VinilosApplication>()
    private val output get() = File(app.getExternalFilesDir(null) ?: app.filesDir, "hu13-profile-6f52aa4").apply { mkdirs() }
    private fun onMain(action: (MainActivity) -> Unit) {
        var problem: Throwable? = null
        instrumentation.runOnMainSync {
            try {
                val activity = ActivityLifecycleMonitorRegistry.getInstance().getActivitiesInStage(Stage.RESUMED)
                    .filterIsInstance<MainActivity>().single()
                action(activity)
            } catch (failure: Throwable) { problem = failure }
        }
        problem?.let { throw it }
    }
    private fun await(reason: String, condition: (MainActivity) -> Boolean) {
        val end = SystemClock.elapsedRealtime() + 25_000
        while (true) {
            var ready = false
            onMain { ready = condition(it) }
            if (ready) return
            check(SystemClock.elapsedRealtime() < end) { reason }
            SystemClock.sleep(10)
        }
    }
    private fun click(id: Int) = onMain {
        val view = checkNotNull(it.findViewById<View>(id))
        check(view.isEnabled && view.isShown) { "Control no disponible: $id" }
        check(view.performClick())
    }
    private fun catalogueReady(a: MainActivity): Boolean {
        val list = a.findViewById<RecyclerView>(R.id.prize_list) ?: return false
        return a.supportFragmentManager.findFragmentById(R.id.fragment_container) is PrizeCatalogFragment &&
            a.findViewById<View>(R.id.prize_loading)?.visibility == View.GONE &&
            list.isLaidOut && !list.isLayoutRequested && !list.isComputingLayout && list.childCount > 0
    }
    private fun openCatalogue(): Double {
        val start = SystemClock.elapsedRealtimeNanos()
        click(R.id.open_prizes)
        await("Catálogo real no quedó presentado", ::catalogueReady)
        return (SystemClock.elapsedRealtimeNanos() - start) / 1_000_000.0
    }
    private fun returnToAlbums() {
        click(R.id.prize_back)
        await("No regresó a Álbumes") {
            it.supportFragmentManager.findFragmentById(R.id.fragment_container) is AlbumCatalogFragment &&
                it.findViewById<View>(R.id.open_prizes)?.isShown == true
        }
    }
    private fun memory(stage: String, requestGc: Boolean): JSONObject {
        if (requestGc) {
            Runtime.getRuntime().gc(); System.gc(); SystemClock.sleep(500)
        }
        val info = Debug.MemoryInfo(); Debug.getMemoryInfo(info)
        val runtime = Runtime.getRuntime()
        return JSONObject().put("stage", stage).put("elapsed_realtime_ms", SystemClock.elapsedRealtime())
            .put("gc_requested", requestGc).put("gc_wait_ms", if (requestGc) 500 else 0)
            .put("pss_kb", info.totalPss).put("private_dirty_kb", info.totalPrivateDirty)
            .put("java_heap_used_kb", (runtime.totalMemory() - runtime.freeMemory()) / 1024)
            .put("native_heap_allocated_kb", Debug.getNativeHeapAllocatedSize() / 1024)
    }
    private fun capture(name: String) {
        await("No hay dimensiones para $name") {
            val root = it.findViewById<View>(R.id.fragment_container)
            root.width > 0 && root.height > 0 && root.isLaidOut && !root.isLayoutRequested
        }
        onMain {
            val root = it.findViewById<View>(R.id.fragment_container)
            val bitmap = Bitmap.createBitmap(root.width, root.height, Bitmap.Config.ARGB_8888)
            try {
                root.draw(Canvas(bitmap))
                output.resolve("$name.png").outputStream().use { stream -> check(bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)) }
            } finally { bitmap.recycle() }
        }
    }

    @Test(timeout = 180_000) fun profileRealPrizeUiAndNavigationMemory() {
        val args = InstrumentationRegistry.getArguments()
        val base = args.getString("HU13_PROFILE_URL").orEmpty()
        assumeTrue(args.getString("HU13_PROFILE_ALLOW_WRITES") == "true" && base.isNotEmpty())
        require(URI(base).host in setOf("10.0.2.2", "127.0.0.1", "localhost") && URI(base).port == 3001)
        val collectorId = checkNotNull(args.getString("HU13_PROFILE_COLLECTOR_ID")).toInt()
        val runId = "HU13-perf-${System.currentTimeMillis()}"
        val result = JSONObject().put("run_id", runId).put("source_sha", args.getString("HU13_PROFILE_SHA"))
            .put("api", android.os.Build.VERSION.SDK_INT).put("base_url", base).put("ui_poll_ms", 10)
            .put("album_data", "empty repository fixture, no cover downloads")
            .put("prize_data", "real HTTP with production adapter; client timeout20s and no automatic connection retry")
            .put("completed", false)
        val network = Collections.synchronizedList(mutableListOf<JSONObject>())
        val repository = Collections.synchronizedList(mutableListOf<JSONObject>())
        val postCount = AtomicInteger()
        val client = OkHttpClient.Builder().callTimeout(20, TimeUnit.SECONDS).retryOnConnectionFailure(false)
            .addInterceptor { chain ->
                val start = SystemClock.elapsedRealtimeNanos()
                val request = chain.request()
                if (request.method == "POST") postCount.incrementAndGet()
                try {
                    chain.proceed(request).also { response ->
                        network += JSONObject().put("method", request.method).put("path", request.url.encodedPath)
                            .put("status", response.code).put("to_headers_ms", (SystemClock.elapsedRealtimeNanos() - start) / 1_000_000.0)
                            .put("thread", Thread.currentThread().name)
                    }
                } catch (failure: Exception) {
                    network += JSONObject().put("method", request.method).put("path", request.url.encodedPath).put("error", failure.toString())
                    throw failure
                }
            }.build()
        val remote = RemotePrizeRepository(PrizeServiceAdapter(Retrofit.Builder().baseUrl(base).client(client)
            .addConverterFactory(GsonConverterFactory.create()).build().create(PrizeService::class.java)))
        class Measured : PrizeRepository {
            @Volatile var lastList = emptyList<Prize>()
            @Volatile var lastCreated: Prize? = null
            override suspend fun getPrizes(): List<Prize> {
                val start = SystemClock.elapsedRealtimeNanos()
                val main = Looper.myLooper() == Looper.getMainLooper()
                return remote.getPrizes().also {
                    lastList = it
                    repository += JSONObject().put("method", "GET").put("duration_ms", (SystemClock.elapsedRealtimeNanos() - start) / 1_000_000.0)
                        .put("main_at_entry", main).put("main_at_return", Looper.myLooper() == Looper.getMainLooper()).put("records", it.size)
                }
            }
            override suspend fun createPrize(prize: NewPrize): Prize {
                val start = SystemClock.elapsedRealtimeNanos()
                val main = Looper.myLooper() == Looper.getMainLooper()
                return remote.createPrize(prize).also {
                    lastCreated = it
                    repository += JSONObject().put("method", "POST").put("duration_ms", (SystemClock.elapsedRealtimeNanos() - start) / 1_000_000.0)
                        .put("main_at_entry", main).put("main_at_return", Looper.myLooper() == Looper.getMainLooper()).put("id", it.id)
                }
            }
        }
        val measured = Measured()
        val oldPrizes = app.prizeRepository; val oldAlbums = app.albumRepository; val oldCollector = app.activeCollectorStore
        app.prizeRepository = measured
        app.albumRepository = AlbumRepository { emptyList() }
        app.activeCollectorStore = InMemoryActiveCollectorStore(ActiveCollector(collectorId, "Perfilamiento HU13"))
        val warm = JSONArray(); val creations = JSONArray(); val cycles = JSONArray(); val snapshots = JSONArray()
        val fragments = mutableListOf<WeakReference<Any>>(); val views = mutableListOf<WeakReference<View>>()
        try {
            ActivityScenario.launch(MainActivity::class.java).use {
                await("No abrió el menú") { a -> a.findViewById<View>(R.id.open_prizes)?.isShown == true }
                onMain { a ->
                    assertEquals(1f, a.resources.configuration.fontScale, 0.01f)
                    assertEquals(Configuration.ORIENTATION_PORTRAIT, a.resources.configuration.orientation)
                    result.put("font_scale", a.resources.configuration.fontScale)
                        .put("orientation", a.resources.configuration.orientation)
                        .put("screen_width_px", a.resources.displayMetrics.widthPixels)
                        .put("screen_height_px", a.resources.displayMetrics.heightPixels)
                }
                result.put("first_catalogue_ui_ms", openCatalogue())
                val originalRecords = measured.lastList.associateBy { prize -> prize.id }
                result.put("initial_normalized_records", originalRecords.size)
                    .put("initial_normalized_ids", JSONArray(originalRecords.keys.toList()))
                returnToAlbums()
                repeat(10) { warm.put(openCatalogue()); returnToAlbums() }
                val createdIds = mutableListOf<Int>()
                repeat(10) { index ->
                    openCatalogue(); click(R.id.prize_create)
                    await("No abrió el formulario") { a -> a.findViewById<View>(R.id.prize_save)?.isShown == true }
                    val name = "$runId-$index"
                    onMain { a ->
                        a.findViewById<EditText>(R.id.prize_name_input).setText(name)
                        a.findViewById<EditText>(R.id.prize_description_input).setText("Medición aislada HU13, muestra $index")
                        a.findViewById<EditText>(R.id.prize_organization_input).setText("Vinilos perfilamiento local")
                    }
                    val before = postCount.get()
                    val start = SystemClock.elapsedRealtimeNanos()
                    click(R.id.prize_save)
                    await("No confirmó y refrescó premio $index") { a ->
                        catalogueReady(a) && a.findViewById<TextView>(R.id.prize_catalog_notice)?.text?.contains(name) == true &&
                            measured.lastCreated?.name == name && measured.lastList.any { prize -> prize.id == measured.lastCreated?.id }
                    }
                    val duration = (SystemClock.elapsedRealtimeNanos() - start) / 1_000_000.0
                    val created = checkNotNull(measured.lastCreated)
                    assertEquals(1, postCount.get() - before)
                    assertFalse(originalRecords.containsKey(created.id)); assertFalse(createdIds.contains(created.id))
                    createdIds += created.id
                    creations.put(JSONObject().put("index", index).put("id", created.id).put("name", name)
                        .put("ui_ms", duration).put("post_count", postCount.get() - before))
                    if (index == 9) capture("$runId-creado")
                    returnToAlbums()
                }
                result.put("memory_phase_normalized_records", measured.lastList.size)
                snapshots.put(memory("before20", true))
                repeat(20) { index ->
                    cycles.put(openCatalogue())
                    onMain { a ->
                        val fragment = checkNotNull(a.supportFragmentManager.findFragmentById(R.id.fragment_container))
                        fragments += WeakReference<Any>(fragment); views += WeakReference(fragment.requireView())
                    }
                    returnToAlbums()
                    if (index == 9) snapshots.put(memory("after10_no_gc", false))
                }
                snapshots.put(memory("after20_gc", true))
                result.put("weak_after20", JSONObject().put("fragments", fragments.count { ref -> ref.get() != null }).put("views", views.count { ref -> ref.get() != null }))
                SystemClock.sleep(5000)
                snapshots.put(memory("after_idle5s_gc", true))
                result.put("weak_after_idle5s", JSONObject().put("fragments", fragments.count { ref -> ref.get() != null }).put("views", views.count { ref -> ref.get() != null }))
                val finalRecords = runBlocking { remote.getPrizes() }
                assertEquals(10, finalRecords.count { prize -> prize.name.startsWith(runId) })
                assertEquals(10, postCount.get())
                originalRecords.forEach { (id, prize) -> assertEquals(prize, finalRecords.single { current -> current.id == id }) }
                result.put("final_normalized_records", finalRecords.size).put("created_ids", JSONArray(createdIds))
                    .put("existing_normalized_records_unchanged", true).put("completed", true)
                capture("$runId-menu-final")
            }
        } catch (failure: Throwable) {
            result.put("failure", failure.toString()); throw failure
        } finally {
            app.prizeRepository = oldPrizes; app.albumRepository = oldAlbums; app.activeCollectorStore = oldCollector
            result.put("warm_catalogue_ui_ms", warm).put("creations", creations).put("memory_cycle_ui_ms", cycles)
                .put("memory", snapshots).put("post_count", postCount.get())
                .put("repository_calls", JSONArray(synchronized(repository) { repository.toList() }))
                .put("http_calls", JSONArray(synchronized(network) { network.toList() }))
            output.resolve("$runId.json").writeText(result.toString(2))
            output.resolve("LATEST.txt").writeText("$runId\n")
            client.connectionPool.evictAll(); client.dispatcher.executorService.shutdown()
        }
    }
}

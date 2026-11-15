package co.edu.uniandes.vinilos

import android.os.Looper
import android.os.SystemClock
import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import co.edu.uniandes.vinilos.data.ArtistAlbumDto
import co.edu.uniandes.vinilos.data.ArtistDetailDto
import co.edu.uniandes.vinilos.data.ArtistDetailService
import co.edu.uniandes.vinilos.data.ArtistDetailServiceAdapter
import co.edu.uniandes.vinilos.model.ArtistType
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.coroutines.CoroutineContext

@RunWith(AndroidJUnit4::class)
class DetailMappingDiagnosticTest {
    private class MeasuringDispatcher(private val delegate: CoroutineDispatcher) : CoroutineDispatcher() {
        var elapsedNs = 0L
        var mainNs = 0L
        var calls = 0
        override fun dispatch(context: CoroutineContext, block: Runnable) {
            delegate.dispatch(context) {
                val start = SystemClock.elapsedRealtimeNanos()
                try { block.run() } finally {
                    val elapsed = SystemClock.elapsedRealtimeNanos() - start
                    elapsedNs += elapsed
                    if (Thread.currentThread() === Looper.getMainLooper().thread) mainNs += elapsed
                    calls++
                }
            }
        }
    }

    @Test fun compararContextosDeMapeoRealConCargaSintetica() = runBlocking {
        val albums = (1..5000).map { ArtistAlbumDto(id = it, name = " Album $it ", genre = "Rock") }
        val dto = ArtistDetailDto(id = 101, name = " Artista ", albums = albums)
        val service = object : ArtistDetailService {
            override suspend fun getMusician(musicianId: Int) = dto
            override suspend fun getBand(bandId: Int) = dto
        }
        suspend fun sample(label: String, delegate: CoroutineDispatcher) {
            val dispatcher = MeasuringDispatcher(delegate)
            val adapter = ArtistDetailServiceAdapter(service, dispatcher)
            repeat(5) { withContext(Dispatchers.Main) { adapter.getArtistDetail(ArtistType.BAND, 101) } }
            dispatcher.elapsedNs = 0; dispatcher.mainNs = 0; dispatcher.calls = 0
            val start = SystemClock.elapsedRealtimeNanos()
            repeat(30) {
                val detail = withContext(Dispatchers.Main) { adapter.getArtistDetail(ArtistType.BAND, 101) }
                assertEquals(5000, detail.albums.size)
            }
            val wallNs = SystemClock.elapsedRealtimeNanos() - start
            Log.i("HU04_MAPPING", "mode=$label; iterations=30; albums=5000; dispatches=${dispatcher.calls}; block_ms=${dispatcher.elapsedNs / 1000000}; main_block_ms=${dispatcher.mainNs / 1000000}; wall_ms=${wallNs / 1000000}")
            assertTrue(dispatcher.calls >= 30)
            if (label == "main") assertTrue(dispatcher.mainNs > 0) else assertEquals(0L, dispatcher.mainNs)
        }
        sample("main", Dispatchers.Main)
        sample("default", Dispatchers.Default)
    }
}

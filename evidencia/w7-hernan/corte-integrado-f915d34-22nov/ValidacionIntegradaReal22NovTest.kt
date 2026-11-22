package co.edu.uniandes.vinilos

import android.content.pm.ActivityInfo
import android.content.res.Configuration
import android.os.SystemClock
import androidx.recyclerview.widget.RecyclerView
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.NoMatchingViewException
import androidx.test.espresso.PerformException
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.matcher.RootMatchers.isDialog
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import co.edu.uniandes.vinilos.data.InMemoryActiveCollectorStore
import org.hamcrest.Matchers.containsString
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

/** Solo ejecutar con BackVynils aislado y datos demo; repositorios HTTP reales. */
@RunWith(AndroidJUnit4::class)
class ValidacionIntegradaReal22NovTest {
    @Test fun hu06IdentidadContenidoYBusquedaAlVolver() {
        ActivityScenario.launch(MainActivity::class.java).use {
            esperar { onView(withId(R.id.open_collectors)).perform(click()) }
            esperar { onView(withId(R.id.search_collectors)).perform(replaceText("manolo"), closeSoftKeyboard()) }
            esperar { onView(withId(R.id.collector_list)).perform(RecyclerViewActions.actionOnItemAtPosition<RecyclerView.ViewHolder>(0, click())) }
            onView(withId(R.id.open_collector_detail)).perform(click())
            esperar { onView(withId(R.id.collector_detail_title)).check(matches(withText("Manolo Bellon"))) }
            onView(withId(R.id.collector_detail_email)).check(matches(withText("manollo@caracol.com.co")))
            onView(withText(containsString("Rubén Blades Bellido de Luna"))).perform(scrollTo()).check(matches(isDisplayed()))
            onView(withText(containsString("The most relevant album of Ruben Blades"))).perform(scrollTo()).check(matches(isDisplayed()))
            capturar("hu06-detalle")
            onView(withId(R.id.back_collector_detail)).perform(scrollTo(), click())
            onView(withId(R.id.search_collectors)).check(matches(withText("manolo")))
            capturar("hu06-busqueda-conservada")
        }
    }

    @Test fun hu08AlbumElegidoBorradorRotacionYPersistencia() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            abrirAlbum(0)
            esperar { onView(withId(R.id.add_track_button)).perform(scrollTo(), click()) }
            onView(withId(R.id.change_album_button)).perform(click())
            onView(withText(containsString("Poeta del pueblo"))).inRoot(isDialog()).perform(click())
            onView(withId(R.id.track_name_input)).perform(replaceText("HU08 Hernan integrado 22nov"), closeSoftKeyboard())
            onView(withId(R.id.track_duration_input)).perform(replaceText("3:45"), closeSoftKeyboard())
            scenario.onActivity { it.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE }
            esperar { scenario.onActivity { assertEquals(Configuration.ORIENTATION_LANDSCAPE, it.resources.configuration.orientation) } }
            onView(withId(R.id.selected_album)).check(matches(withText(containsString("Poeta del pueblo"))))
            onView(withId(R.id.track_name_input)).check(matches(withText("HU08 Hernan integrado 22nov")))
            onView(withId(R.id.track_duration_input)).check(matches(withText("3:45")))
            capturar("hu08-borrador-horizontal")
            scenario.onActivity { it.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT }
            esperar { scenario.onActivity { assertEquals(Configuration.ORIENTATION_PORTRAIT, it.resources.configuration.orientation) } }
            onView(withId(R.id.track_save_button)).perform(scrollTo(), click())
            esperar { onView(withId(R.id.detail_name)).check(matches(withText("Poeta del pueblo"))) }
            esperar { onView(withId(R.id.detail_tracks)).perform(scrollTo()).check(matches(withText(containsString("HU08 Hernan integrado 22nov")))) }
            capturar("hu08-guardado")
        }
    }

    @Test fun hu09ValidacionIdentidadBorradorYComentarioPersistido() {
        val app=ApplicationProvider.getApplicationContext<VinilosApplication>()
        val previous=app.activeCollectorStore
        app.activeCollectorStore=InMemoryActiveCollectorStore()
        try {
            ActivityScenario.launch(MainActivity::class.java).use { scenario ->
                abrirAlbum(1)
                esperar { onView(withId(R.id.add_comment_button)).perform(scrollTo(), click()) }
                esperar { onView(withText("Manolo Bellon")).perform(click()) }
                esperar { onView(withId(R.id.comment_collector)).check(matches(withText(containsString("Manolo Bellon")))) }
                onView(withId(R.id.publish_comment_button)).perform(scrollTo(), click())
                onView(withId(R.id.comment_description_error)).perform(scrollTo()).check(matches(isDisplayed()))
                onView(withId(R.id.comment_rating_error)).perform(scrollTo()).check(matches(isDisplayed()))
                capturar("hu09-errores")
                onView(withId(R.id.comment_input)).perform(scrollTo(), replaceText("HU09 Hernan integrado 22nov"), closeSoftKeyboard())
                onView(withId(R.id.rating_4)).perform(scrollTo(), click())
                scenario.recreate()
                onView(withId(R.id.comment_input)).perform(scrollTo()).check(matches(withText("HU09 Hernan integrado 22nov")))
                onView(withId(R.id.rating_4)).perform(scrollTo()).check(matches(isChecked()))
                onView(withId(R.id.comment_collector)).perform(scrollTo()).check(matches(withText(containsString("Manolo Bellon"))))
                capturar("hu09-borrador")
                onView(withId(R.id.publish_comment_button)).perform(scrollTo(), click())
                esperar { onView(withId(R.id.detail_name)).check(matches(withText("Poeta del pueblo"))) }
                esperar { onView(withId(R.id.detail_comments)).perform(scrollTo()).check(matches(withText(containsString("HU09 Hernan integrado 22nov")))) }
                capturar("hu09-publicado")
            }
        } finally { app.activeCollectorStore=previous }
    }
    private fun abrirAlbum(index:Int) {
        esperar { onView(withId(R.id.album_list)).perform(RecyclerViewActions.actionOnItemAtPosition<RecyclerView.ViewHolder>(index, click())) }
    }
    private fun capturar(name:String) {
        SystemClock.sleep(400)
        val ui=InstrumentationRegistry.getInstrumentation().uiAutomation
        ui.executeShellCommand("screencap -p /sdcard/Download/validacion22-$name.png").use {
            java.io.FileInputStream(it.fileDescriptor).use { stream -> stream.readBytes() }
        }
    }
    private fun esperar(check:()->Unit) {
        val end=SystemClock.elapsedRealtime()+20000
        while(true) {
            try {check();return}
            catch(e:AssertionError) {if(SystemClock.elapsedRealtime()>end) throw e}
            catch(e:NoMatchingViewException) {if(SystemClock.elapsedRealtime()>end) throw e}
            catch(e:PerformException) {if(SystemClock.elapsedRealtime()>end) throw e}
            SystemClock.sleep(200)
        }
    }
}

package co.edu.uniandes.vinilos

import co.edu.uniandes.vinilos.data.ArtistPrizeService
import co.edu.uniandes.vinilos.data.ArtistPrizeServiceAdapter
import co.edu.uniandes.vinilos.model.ArtistType
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.Assert.fail
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/** Regression probe: response for the right IDs but a different persisted date. No real backend. */
class Hu14ReviewProbeTest {
    @Test fun rechazaUnaConfirmacionConFechaDistinta() = runTest {
        val server = MockWebServer()
        server.start()
        try {
            server.enqueue(MockResponse().setResponseCode(200).setBody(
                """{"id":7,"prize":{"id":100},"performer":{"id":100},"premiationDate":"2020-01-05T00:00:00.000Z"}"""))
            val adapter = ArtistPrizeServiceAdapter(Retrofit.Builder().baseUrl(server.url("/"))
                .addConverterFactory(GsonConverterFactory.create()).build().create(ArtistPrizeService::class.java))
            try {
                adapter.assignPrize(ArtistType.MUSICIAN, 100, 100, "2020-05-01")
                fail("Se aceptó como exitosa una confirmación con fecha2020-01-05 para envío2020-05-01")
            } catch (_: IllegalArgumentException) {
                // A rejection is expected; accepting the wrong date must fail this probe.
            }
        } finally { server.shutdown() }
    }
}

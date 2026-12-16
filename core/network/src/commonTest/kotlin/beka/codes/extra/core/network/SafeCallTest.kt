package beka.codes.extra.core.network

import beka.codes.extra.core.common.DataError
import beka.codes.extra.core.common.DataResult
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import io.ktor.serialization.kotlinx.json.json
import io.ktor.client.network.sockets.ConnectTimeoutException
import io.ktor.utils.io.ByteChannel
import io.ktor.utils.io.cancel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.test.runTest
import kotlinx.io.IOException
import kotlinx.serialization.Serializable
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class SafeCallTest {

    @Serializable
    data class Dto(val id: Int)

    private fun client(status: HttpStatusCode, body: String) = HttpClient(MockEngine) {
        engine {
            addHandler { respond(body, status, headersOf(HttpHeaders.ContentType, "application/json")) }
        }
        install(ContentNegotiation) { json(defaultJson()) }
    }

    @Test
    fun successBodyIsDecoded() = runTest {
        val result = safeCall<Dto> { client(HttpStatusCode.OK, """{"id":7,"extra":"ignored"}""").get("x") }
        assertEquals(DataResult.Success(Dto(7)), result)
    }

    @Test
    fun statusCodesMapToTypedErrors() = runTest {
        val cases = mapOf(
            HttpStatusCode.Unauthorized to DataError.Network.UNAUTHORIZED,
            HttpStatusCode.NotFound to DataError.Network.NOT_FOUND,
            HttpStatusCode.TooManyRequests to DataError.Network.TOO_MANY_REQUESTS,
            HttpStatusCode.ServiceUnavailable to DataError.Network.SERVER_ERROR,
        )
        cases.forEach { (status, expected) ->
            assertEquals(DataResult.Failure(expected), safeCall<Dto> { client(status, "{}").get("x") })
        }
    }

    @Test
    fun malformedBodyIsASerializationError() = runTest {
        val result = safeCall<Dto> { client(HttpStatusCode.OK, """{"id":"not-a-number"}""").get("x") }
        assertEquals(DataResult.Failure(DataError.Network.SERIALIZATION), result)
    }

    @Test
    fun nonJsonSuccessBodyIsASerializationError() = runTest {
        // e.g. a captive portal answering 200 with an HTML page.
        val client = HttpClient(MockEngine) {
            engine {
                addHandler { respond("<html></html>", HttpStatusCode.OK, headersOf(HttpHeaders.ContentType, "text/html")) }
            }
            install(ContentNegotiation) { json(defaultJson()) }
        }
        assertEquals(DataResult.Failure(DataError.Network.SERIALIZATION), safeCall<Dto> { client.get("x") })
    }

    @Test
    fun connectionDroppedWhileReadingTheBodyIsANetworkError() = runTest {
        val client = HttpClient(MockEngine) {
            engine {
                addHandler {
                    val body = ByteChannel().apply { cancel(IOException("connection reset")) }
                    respond(body, HttpStatusCode.OK, headersOf(HttpHeaders.ContentType, "application/json"))
                }
            }
            install(ContentNegotiation) { json(defaultJson()) }
        }
        assertEquals(DataResult.Failure(DataError.Network.NO_INTERNET), safeCall<Dto> { client.get("x") })
    }

    @Test
    fun requestExceptionsMapToTypedErrors() = runTest {
        val cases = mapOf<Exception, DataError.Network>(
            IOException("offline") to DataError.Network.NO_INTERNET,
            ConnectTimeoutException("slow") to DataError.Network.REQUEST_TIMEOUT,
            IllegalStateException("bug") to DataError.Network.UNKNOWN,
        )
        cases.forEach { (exception, expected) ->
            val client = HttpClient(MockEngine) { engine { addHandler { throw exception } } }
            assertEquals(DataResult.Failure(expected), safeCall<Dto> { client.get("x") }, "for $exception")
        }
    }

    @Test
    fun cancellationIsRethrown() = runTest {
        val client = HttpClient(MockEngine) { engine { addHandler { throw CancellationException("left the screen") } } }
        assertFailsWith<CancellationException> { safeCall<Dto> { client.get("x") } }
    }
}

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
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.Serializable
import kotlin.test.Test
import kotlin.test.assertEquals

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
}

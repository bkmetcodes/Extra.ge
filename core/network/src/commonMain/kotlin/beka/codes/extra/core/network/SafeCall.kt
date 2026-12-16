package beka.codes.extra.core.network

import beka.codes.extra.core.common.DataError
import beka.codes.extra.core.common.DataResult
import io.ktor.client.call.NoTransformationFoundException
import io.ktor.client.call.body
import io.ktor.client.network.sockets.ConnectTimeoutException
import io.ktor.client.network.sockets.SocketTimeoutException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.statement.HttpResponse
import io.ktor.serialization.ContentConvertException
import kotlinx.coroutines.CancellationException
import kotlinx.io.IOException
import kotlinx.serialization.SerializationException

/**
 * Runs a request and maps the outcome to [DataResult]: every remote data source call goes through it,
 * so no Ktor exception reaches the domain layer. Only [CancellationException] is rethrown.
 */
suspend inline fun <reified T> safeCall(request: () -> HttpResponse): DataResult<T, DataError.Network> {
    val response = try {
        request()
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        return DataResult.Failure(e.toNetworkError())
    }
    return responseToResult(response)
}

suspend inline fun <reified T> responseToResult(response: HttpResponse): DataResult<T, DataError.Network> =
    when (response.status.value) {
        // The body is streamed, so reading it can fail just like the request itself.
        in 200..299 -> try {
            DataResult.Success(response.body<T>())
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            DataResult.Failure(e.toNetworkError())
        }
        401, 403 -> DataResult.Failure(DataError.Network.UNAUTHORIZED)
        404 -> DataResult.Failure(DataError.Network.NOT_FOUND)
        408 -> DataResult.Failure(DataError.Network.REQUEST_TIMEOUT)
        429 -> DataResult.Failure(DataError.Network.TOO_MANY_REQUESTS)
        in 500..599 -> DataResult.Failure(DataError.Network.SERVER_ERROR)
        else -> DataResult.Failure(DataError.Network.UNKNOWN)
    }

/** Public because the inline functions above call it from the caller's module. */
@PublishedApi
internal fun Exception.toNetworkError(): DataError.Network = when (this) {
    // The timeout exceptions are IOExceptions too, so they must be checked first.
    is HttpRequestTimeoutException, is ConnectTimeoutException, is SocketTimeoutException ->
        DataError.Network.REQUEST_TIMEOUT
    // Ktor wraps decoding errors from ContentNegotiation in JsonConvertException.
    is SerializationException, is ContentConvertException -> DataError.Network.SERIALIZATION
    // A 2xx body with a content type nothing can decode, e.g. an HTML page from a captive portal.
    is NoTransformationFoundException -> DataError.Network.SERIALIZATION
    is IOException -> DataError.Network.NO_INTERNET
    else -> DataError.Network.UNKNOWN
}

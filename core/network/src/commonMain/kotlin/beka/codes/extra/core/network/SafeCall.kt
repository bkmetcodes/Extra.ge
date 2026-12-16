package beka.codes.extra.core.network

import beka.codes.extra.core.common.DataError
import beka.codes.extra.core.common.DataResult
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.statement.HttpResponse
import io.ktor.serialization.ContentConvertException
import kotlinx.coroutines.CancellationException
import kotlinx.io.IOException
import kotlinx.serialization.SerializationException

/**
 * Runs a request and maps the outcome to [DataResult]: every remote data source call goes through it,
 * so no Ktor exception reaches the domain layer.
 */
suspend inline fun <reified T> safeCall(request: () -> HttpResponse): DataResult<T, DataError.Network> {
    val response = try {
        request()
    } catch (e: CancellationException) {
        throw e
    } catch (_: HttpRequestTimeoutException) {
        return DataResult.Failure(DataError.Network.REQUEST_TIMEOUT)
    } catch (_: IOException) {
        return DataResult.Failure(DataError.Network.NO_INTERNET)
    } catch (_: Exception) {
        return DataResult.Failure(DataError.Network.UNKNOWN)
    }
    return responseToResult(response)
}

suspend inline fun <reified T> responseToResult(response: HttpResponse): DataResult<T, DataError.Network> =
    when (response.status.value) {
        in 200..299 -> try {
            DataResult.Success(response.body<T>())
        } catch (_: SerializationException) {
            DataResult.Failure(DataError.Network.SERIALIZATION)
        } catch (_: ContentConvertException) {
            // Ktor wraps decoding errors from ContentNegotiation in JsonConvertException.
            DataResult.Failure(DataError.Network.SERIALIZATION)
        }
        401, 403 -> DataResult.Failure(DataError.Network.UNAUTHORIZED)
        404 -> DataResult.Failure(DataError.Network.NOT_FOUND)
        408 -> DataResult.Failure(DataError.Network.REQUEST_TIMEOUT)
        429 -> DataResult.Failure(DataError.Network.TOO_MANY_REQUESTS)
        in 500..599 -> DataResult.Failure(DataError.Network.SERVER_ERROR)
        else -> DataResult.Failure(DataError.Network.UNKNOWN)
    }

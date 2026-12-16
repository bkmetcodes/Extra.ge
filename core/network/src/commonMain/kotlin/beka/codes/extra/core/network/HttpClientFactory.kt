package beka.codes.extra.core.network

import beka.codes.extra.core.common.AppConfig
import beka.codes.extra.core.domain.session.SessionRepository
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.plugins.logging.SIMPLE
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

/**
 * Builds one configured [HttpClient] per [ExtraService]. All clients share one engine
 * (OkHttp on Android, Darwin/NSURLSession on iOS), like several Retrofit instances sharing one OkHttpClient.
 */
class HttpClientFactory(
    private val engine: HttpClientEngine,
    private val json: Json,
    private val sessionRepository: SessionRepository,
    private val appConfig: AppConfig,
) {
    fun create(service: ExtraService): HttpClient = HttpClient(engine) {
        expectSuccess = false

        defaultRequest {
            url(service.baseUrl)
            contentType(ContentType.Application.Json)
        }
        install(ContentNegotiation) {
            json(json)
        }
        install(HttpTimeout) {
            requestTimeoutMillis = 30_000
            connectTimeoutMillis = 15_000
            socketTimeoutMillis = 30_000
        }
        install(Auth) {
            bearer {
                loadTokens {
                    sessionRepository.currentTokens()?.let { BearerTokens(it.accessToken, it.refreshToken) }
                }
                // TODO: call the auth service's refresh endpoint once it is documented.
                refreshTokens { null }
                // Send the token up front instead of waiting for a 401 challenge.
                sendWithoutRequest { true }
            }
        }
        if (appConfig.isDebug) {
            install(Logging) {
                logger = Logger.SIMPLE
                level = LogLevel.BODY
            }
        }
    }
}

internal fun defaultJson(): Json = Json {
    ignoreUnknownKeys = true
    explicitNulls = false
    coerceInputValues = true
}

package beka.codes.extra.core.network

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.logging.ANDROID
import io.ktor.client.plugins.logging.Logger

internal actual fun createPlatformEngine(): HttpClientEngine = OkHttp.create()

internal actual fun platformLogger(): Logger = Logger.ANDROID

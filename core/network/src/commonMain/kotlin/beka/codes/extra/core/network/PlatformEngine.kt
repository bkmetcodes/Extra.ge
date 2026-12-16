package beka.codes.extra.core.network

import io.ktor.client.engine.HttpClientEngine

/** OkHttp on Android, Darwin on iOS. */
internal expect fun createPlatformEngine(): HttpClientEngine

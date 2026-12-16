package beka.codes.extra.core.network

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.logging.Logger

/** OkHttp on Android, Darwin on iOS. */
internal expect fun createPlatformEngine(): HttpClientEngine

/** Logcat on Android, the Xcode console on iOS. Only installed in debug builds. */
internal expect fun platformLogger(): Logger

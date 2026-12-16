package beka.codes.extra.core.network

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.darwin.Darwin

internal actual fun createPlatformEngine(): HttpClientEngine = Darwin.create()

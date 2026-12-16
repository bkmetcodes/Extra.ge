package beka.codes.extra.core.network

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.darwin.Darwin
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.SIMPLE

internal actual fun createPlatformEngine(): HttpClientEngine = Darwin.create()

internal actual fun platformLogger(): Logger = Logger.SIMPLE

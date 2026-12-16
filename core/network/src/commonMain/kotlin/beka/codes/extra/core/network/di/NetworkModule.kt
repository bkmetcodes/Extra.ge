package beka.codes.extra.core.network.di

import beka.codes.extra.core.network.ExtraService
import beka.codes.extra.core.network.HttpClientFactory
import beka.codes.extra.core.network.createPlatformEngine
import beka.codes.extra.core.network.defaultJson
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import org.koin.core.module.dsl.singleOf
import org.koin.core.qualifier.named
import org.koin.dsl.module
import org.koin.dsl.onClose

val networkModule = module {
    single { defaultJson() }
    single<HttpClientEngine> { createPlatformEngine() } onClose { it?.close() }
    singleOf(::HttpClientFactory)
    ExtraService.entries.forEach { service ->
        single<HttpClient>(named(service)) { get<HttpClientFactory>().create(service) } onClose { it?.close() }
    }
}

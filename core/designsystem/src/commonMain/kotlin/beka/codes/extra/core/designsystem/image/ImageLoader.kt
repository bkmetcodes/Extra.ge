package beka.codes.extra.core.designsystem.image

import androidx.compose.runtime.Composable
import coil3.ImageLoader
import coil3.compose.setSingletonImageLoaderFactory
import coil3.network.ktor3.KtorNetworkFetcherFactory
import coil3.request.crossfade
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine

/**
 * Coil 3 setup, called once from `App()`. Images load over the app's shared Ktor [engine], so they reuse
 * the API's connection pool, threads and TLS sessions instead of starting a second OkHttp/NSURLSession stack.
 * Coil's default memory cache (a share of the app's memory) and disk cache are kept.
 */
@Composable
fun InstallImageLoader(engine: HttpClientEngine) {
    setSingletonImageLoaderFactory { context ->
        ImageLoader.Builder(context)
            .components { add(KtorNetworkFetcherFactory(httpClient = { HttpClient(engine) })) }
            .crossfade(true)
            .build()
    }
}

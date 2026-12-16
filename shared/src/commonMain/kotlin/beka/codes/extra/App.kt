package beka.codes.extra

import androidx.compose.runtime.Composable
import beka.codes.extra.core.designsystem.image.InstallImageLoader
import beka.codes.extra.core.designsystem.theme.ExtraTheme
import beka.codes.extra.navigation.AppNavHost
import io.ktor.client.engine.HttpClientEngine
import org.koin.compose.koinInject

/** Entry point for both platforms. Koin must already be started (see `initKoin`). */
@Composable
fun App() {
    InstallImageLoader(engine = koinInject<HttpClientEngine>())
    ExtraTheme {
        AppNavHost()
    }
}

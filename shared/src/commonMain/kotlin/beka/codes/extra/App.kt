package beka.codes.extra

import androidx.compose.runtime.Composable
import beka.codes.extra.core.designsystem.image.InstallImageLoader
import beka.codes.extra.core.designsystem.theme.ExtraTheme
import beka.codes.extra.navigation.AppNavHost

/** Entry point for both platforms. Koin must already be started (see `initKoin`). */
@Composable
fun App() {
    InstallImageLoader()
    ExtraTheme {
        AppNavHost()
    }
}

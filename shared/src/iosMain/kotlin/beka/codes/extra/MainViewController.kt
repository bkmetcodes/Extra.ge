package beka.codes.extra

import androidx.compose.ui.window.ComposeUIViewController
import beka.codes.extra.core.common.AppConfig
import beka.codes.extra.di.initKoin
import org.koin.mp.KoinPlatform
import kotlin.experimental.ExperimentalNativeApi

@OptIn(ExperimentalNativeApi::class)
fun MainViewController() = ComposeUIViewController(
    configure = {
        if (KoinPlatform.getKoinOrNull() == null) {
            initKoin(AppConfig(isDebug = Platform.isDebugBinary))
        }
    },
) {
    App()
}

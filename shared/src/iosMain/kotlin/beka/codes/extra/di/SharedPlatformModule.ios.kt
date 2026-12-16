package beka.codes.extra.di

import beka.codes.extra.core.domain.external.ExternalApp
import beka.codes.extra.core.domain.external.ExternalAppLauncher
import org.koin.core.module.Module
import org.koin.dsl.module
import platform.Foundation.NSURL
import platform.UIKit.UIApplication

internal actual val sharedPlatformModule: Module = module {
    single<ExternalAppLauncher> { IosExternalAppLauncher() }
}

/** `canOpenURL` only works for schemes listed under `LSApplicationQueriesSchemes` in Info.plist. */
internal class IosExternalAppLauncher : ExternalAppLauncher {

    override fun openOrStore(app: ExternalApp) {
        val application = UIApplication.sharedApplication
        val appUrl = NSURL.URLWithString(app.iosUrlScheme)
        val url = if (appUrl != null && application.canOpenURL(appUrl)) {
            appUrl
        } else {
            NSURL.URLWithString("https://apps.apple.com/app/id${app.appStoreId}")
        } ?: return
        application.openURL(url, options = emptyMap<Any?, Any>(), completionHandler = null)
    }
}

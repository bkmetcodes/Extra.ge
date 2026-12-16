package beka.codes.extra.di

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import androidx.core.net.toUri
import beka.codes.extra.core.domain.external.ExternalApp
import beka.codes.extra.core.domain.external.ExternalAppLauncher
import org.koin.core.module.Module
import org.koin.dsl.module

internal actual val sharedPlatformModule: Module = module {
    single<ExternalAppLauncher> { AndroidExternalAppLauncher(get()) }
}

/** Needs a matching `<queries>` entry in the app manifest, or Android 11+ hides the installed app. */
internal class AndroidExternalAppLauncher(private val context: Context) : ExternalAppLauncher {

    override fun openOrStore(app: ExternalApp) {
        val pkg = app.androidPackage
        val launch = context.packageManager.getLaunchIntentForPackage(pkg)
        if (launch != null) {
            start(launch)
            return
        }
        try {
            start(Intent(Intent.ACTION_VIEW, "market://details?id=$pkg".toUri()))
        } catch (_: ActivityNotFoundException) {
            start(Intent(Intent.ACTION_VIEW, "https://play.google.com/store/apps/details?id=$pkg".toUri()))
        }
    }

    private fun start(intent: Intent) {
        // Started from the application context, so it needs its own task.
        context.startActivity(intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    }
}

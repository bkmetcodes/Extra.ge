package beka.codes.extra

import android.app.Application
import android.content.pm.ApplicationInfo
import beka.codes.extra.core.common.AppConfig
import beka.codes.extra.di.initKoin
import org.koin.android.ext.koin.androidContext

class ExtraApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        val isDebug = applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE != 0
        initKoin(AppConfig(isDebug = isDebug)) {
            androidContext(this@ExtraApplication)
        }
    }
}

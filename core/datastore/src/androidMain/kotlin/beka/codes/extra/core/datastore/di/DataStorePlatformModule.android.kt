package beka.codes.extra.core.datastore.di

import android.content.Context
import beka.codes.extra.core.datastore.SESSION_DATASTORE_FILE
import beka.codes.extra.core.datastore.createPreferencesDataStore
import org.koin.core.module.Module
import org.koin.dsl.module

internal actual val dataStorePlatformModule: Module = module {
    single(SessionDataStore) {
        val context = get<Context>()
        createPreferencesDataStore { context.filesDir.resolve(SESSION_DATASTORE_FILE).absolutePath }
    }
}

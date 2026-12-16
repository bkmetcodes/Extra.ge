package beka.codes.extra.core.datastore.di

import beka.codes.extra.core.common.applicationSupportDirectory
import beka.codes.extra.core.datastore.SESSION_DATASTORE_FILE
import beka.codes.extra.core.datastore.createPreferencesDataStore
import org.koin.core.module.Module
import org.koin.dsl.module

internal actual val dataStorePlatformModule: Module = module {
    single(SessionDataStore) {
        createPreferencesDataStore { applicationSupportDirectory() + "/" + SESSION_DATASTORE_FILE }
    }
}

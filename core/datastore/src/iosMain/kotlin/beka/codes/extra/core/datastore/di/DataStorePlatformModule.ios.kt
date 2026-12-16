package beka.codes.extra.core.datastore.di

import beka.codes.extra.core.datastore.SESSION_DATASTORE_FILE
import beka.codes.extra.core.datastore.createPreferencesDataStore
import kotlinx.cinterop.ExperimentalForeignApi
import org.koin.core.module.Module
import org.koin.dsl.module
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSURL
import platform.Foundation.NSUserDomainMask

@OptIn(ExperimentalForeignApi::class)
internal actual val dataStorePlatformModule: Module = module {
    single(SessionDataStore) {
        createPreferencesDataStore {
            val documents: NSURL? = NSFileManager.defaultManager.URLForDirectory(
                directory = NSDocumentDirectory,
                inDomain = NSUserDomainMask,
                appropriateForURL = null,
                create = false,
                error = null,
            )
            requireNotNull(documents?.path) + "/" + SESSION_DATASTORE_FILE
        }
    }
}

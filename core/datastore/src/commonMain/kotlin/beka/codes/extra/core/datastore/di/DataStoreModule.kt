package beka.codes.extra.core.datastore.di

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import beka.codes.extra.core.datastore.DataStoreSessionRepository
import beka.codes.extra.core.domain.session.SessionRepository
import org.koin.core.module.Module
import org.koin.core.qualifier.named
import org.koin.dsl.module

internal val SessionDataStore = named("session_datastore")

/** Provides the session `DataStore<Preferences>`; the file path is platform-specific. */
internal expect val dataStorePlatformModule: Module

val dataStoreModule = module {
    includes(dataStorePlatformModule)
    single<SessionRepository> { DataStoreSessionRepository(get<DataStore<Preferences>>(SessionDataStore)) }
}

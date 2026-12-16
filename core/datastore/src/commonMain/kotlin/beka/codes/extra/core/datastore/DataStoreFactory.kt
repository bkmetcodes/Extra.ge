package beka.codes.extra.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.emptyPreferences
import okio.Path.Companion.toPath

/** Excluded from Android backups in `androidApp/src/main/res/xml/`: keep the name in sync. */
internal const val SESSION_DATASTORE_FILE = "session.preferences_pb"

/**
 * A corrupted file (process killed mid-write, a bad restore) is replaced with empty preferences.
 * Without the handler every read would throw, and the app would crash on each launch.
 */
internal fun createPreferencesDataStore(producePath: () -> String): DataStore<Preferences> =
    PreferenceDataStoreFactory.createWithPath(
        corruptionHandler = ReplaceFileCorruptionHandler { emptyPreferences() },
        produceFile = { producePath().toPath() },
    )

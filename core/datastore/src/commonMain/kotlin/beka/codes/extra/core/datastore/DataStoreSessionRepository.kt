package beka.codes.extra.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import beka.codes.extra.core.common.DataError
import beka.codes.extra.core.common.DataResult
import beka.codes.extra.core.common.EmptyResult
import beka.codes.extra.core.domain.session.AuthTokens
import beka.codes.extra.core.domain.session.SessionRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
// DataStore throws okio's IOException; on iOS it is a different class from kotlinx.io's.
import okio.IOException

// TODO: tokens are stored in plain DataStore for now; move them to Keystore/Keychain-backed storage.
internal class DataStoreSessionRepository(
    private val dataStore: DataStore<Preferences>,
) : SessionRepository {

    /** A read error is treated as "no session" instead of crashing every collector. */
    private val preferences: Flow<Preferences> = dataStore.data.catch { e ->
        if (e is IOException) emit(emptyPreferences()) else throw e
    }

    override val isLoggedIn: Flow<Boolean> = preferences.map { it[ACCESS_TOKEN] != null }

    override suspend fun currentTokens(): AuthTokens? {
        val prefs = preferences.first()
        val access = prefs[ACCESS_TOKEN] ?: return null
        return AuthTokens(accessToken = access, refreshToken = prefs[REFRESH_TOKEN])
    }

    override suspend fun saveTokens(tokens: AuthTokens): EmptyResult<DataError.Local> = safeEdit { prefs ->
        prefs[ACCESS_TOKEN] = tokens.accessToken
        val refresh = tokens.refreshToken
        if (refresh != null) prefs[REFRESH_TOKEN] = refresh else prefs.remove(REFRESH_TOKEN)
    }

    override suspend fun clear(): EmptyResult<DataError.Local> = safeEdit { it.clear() }

    private suspend fun safeEdit(transform: (MutablePreferences) -> Unit): EmptyResult<DataError.Local> = try {
        dataStore.edit(transform)
        DataResult.Success(Unit)
    } catch (e: CancellationException) {
        throw e
    } catch (_: IOException) {
        DataResult.Failure(DataError.Local.UNKNOWN)
    }

    private companion object {
        val ACCESS_TOKEN = stringPreferencesKey("access_token")
        val REFRESH_TOKEN = stringPreferencesKey("refresh_token")
    }
}

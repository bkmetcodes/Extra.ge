package beka.codes.extra.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import beka.codes.extra.core.domain.session.AuthTokens
import beka.codes.extra.core.domain.session.SessionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

// TODO: tokens are stored in plain DataStore for now; move them to Keystore/Keychain-backed storage.
internal class DataStoreSessionRepository(
    private val dataStore: DataStore<Preferences>,
) : SessionRepository {

    override val isLoggedIn: Flow<Boolean> = dataStore.data.map { it[ACCESS_TOKEN] != null }

    override suspend fun currentTokens(): AuthTokens? {
        val prefs = dataStore.data.first()
        val access = prefs[ACCESS_TOKEN] ?: return null
        return AuthTokens(accessToken = access, refreshToken = prefs[REFRESH_TOKEN])
    }

    override suspend fun saveTokens(tokens: AuthTokens) {
        dataStore.edit { prefs ->
            prefs[ACCESS_TOKEN] = tokens.accessToken
            tokens.refreshToken?.let { prefs[REFRESH_TOKEN] = it } ?: prefs.remove(REFRESH_TOKEN)
        }
    }

    override suspend fun clear() {
        dataStore.edit { it.clear() }
    }

    private companion object {
        val ACCESS_TOKEN = stringPreferencesKey("access_token")
        val REFRESH_TOKEN = stringPreferencesKey("refresh_token")
    }
}

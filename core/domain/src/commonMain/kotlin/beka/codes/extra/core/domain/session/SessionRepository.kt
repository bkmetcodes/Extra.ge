package beka.codes.extra.core.domain.session

import kotlinx.coroutines.flow.Flow

/** Owns the logged-in user's tokens. Implemented in `:core:datastore`. */
interface SessionRepository {
    val isLoggedIn: Flow<Boolean>

    suspend fun currentTokens(): AuthTokens?

    suspend fun saveTokens(tokens: AuthTokens)

    suspend fun clear()
}

package beka.codes.extra.core.domain.session

import beka.codes.extra.core.common.DataError
import beka.codes.extra.core.common.EmptyResult
import kotlinx.coroutines.flow.Flow

/** Owns the logged-in user's tokens. Implemented in `:core:datastore`. None of these functions throw. */
interface SessionRepository {
    val isLoggedIn: Flow<Boolean>

    suspend fun currentTokens(): AuthTokens?

    suspend fun saveTokens(tokens: AuthTokens): EmptyResult<DataError.Local>

    suspend fun clear(): EmptyResult<DataError.Local>
}

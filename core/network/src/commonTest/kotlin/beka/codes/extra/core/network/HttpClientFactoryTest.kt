package beka.codes.extra.core.network

import beka.codes.extra.core.common.AppConfig
import beka.codes.extra.core.common.DataError
import beka.codes.extra.core.common.DataResult
import beka.codes.extra.core.common.EmptyResult
import beka.codes.extra.core.domain.session.AuthTokens
import beka.codes.extra.core.domain.session.SessionRepository
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respondOk
import io.ktor.client.request.get
import io.ktor.http.HttpHeaders
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class HttpClientFactoryTest {

    private class FakeSessionRepository : SessionRepository {
        val tokens = MutableStateFlow<AuthTokens?>(null)
        override val isLoggedIn: Flow<Boolean> = tokens.map { it != null }
        override suspend fun currentTokens(): AuthTokens? = tokens.value
        override suspend fun saveTokens(tokens: AuthTokens): EmptyResult<DataError.Local> {
            this.tokens.value = tokens
            return DataResult.Success(Unit)
        }
        override suspend fun clear(): EmptyResult<DataError.Local> {
            tokens.value = null
            return DataResult.Success(Unit)
        }
    }

    private val session = FakeSessionRepository()
    private val sentAuthHeaders = mutableListOf<String?>()
    private val engine = MockEngine { request ->
        sentAuthHeaders += request.headers[HttpHeaders.Authorization]
        respondOk()
    }
    private val client = HttpClientFactory(engine, defaultJson(), session, AppConfig(isDebug = false))
        .create(ExtraService.CATALOG)

    @Test
    fun theTokenFollowsTheSessionAcrossLoginLogoutAndAccountSwitch() = runTest {
        client.get("a")
        session.saveTokens(AuthTokens(accessToken = "first", refreshToken = null))
        client.get("a")
        session.clear()
        client.get("a")
        session.saveTokens(AuthTokens(accessToken = "second", refreshToken = null))
        client.get("a")

        assertEquals(listOf(null, "Bearer first", null, "Bearer second"), sentAuthHeaders)
    }

    @Test
    fun theTokenIsNeverSentToAnotherHost() = runTest {
        session.saveTokens(AuthTokens(accessToken = "secret", refreshToken = null))
        client.get("https://cdn.example.com/image.png")
        assertNull(sentAuthHeaders.single())
    }
}

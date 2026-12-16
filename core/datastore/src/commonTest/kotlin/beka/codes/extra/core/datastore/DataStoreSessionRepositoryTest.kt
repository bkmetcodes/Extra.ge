package beka.codes.extra.core.datastore

import beka.codes.extra.core.common.DataResult
import beka.codes.extra.core.domain.session.AuthTokens
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import okio.FileSystem
import okio.Path
import kotlin.random.Random
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class DataStoreSessionRepositoryTest {

    private val fileSystem = FileSystem.SYSTEM
    private val file: Path = FileSystem.SYSTEM_TEMPORARY_DIRECTORY / "session-test-${Random.nextLong()}.preferences_pb"

    @AfterTest
    fun deleteFile() {
        fileSystem.delete(file, mustExist = false)
    }

    private fun repository() = DataStoreSessionRepository(createPreferencesDataStore { file.toString() })

    @Test
    fun savesReadsAndClearsTokens() = runTest {
        val repository = repository()
        assertFalse(repository.isLoggedIn.first())

        val tokens = AuthTokens(accessToken = "access", refreshToken = "refresh")
        assertEquals(DataResult.Success(Unit), repository.saveTokens(tokens))
        assertTrue(repository.isLoggedIn.first())
        assertEquals(tokens, repository.currentTokens())

        repository.saveTokens(AuthTokens(accessToken = "access2", refreshToken = null))
        assertNull(repository.currentTokens()?.refreshToken)

        assertEquals(DataResult.Success(Unit), repository.clear())
        assertNull(repository.currentTokens())
    }

    @Test
    fun aCorruptedFileReadsAsLoggedOutInsteadOfThrowing() = runTest {
        fileSystem.write(file) { write(ByteArray(64) { 0x7F }) }
        val repository = repository()

        assertFalse(repository.isLoggedIn.first())
        assertNull(repository.currentTokens())
        // The corrupted file was replaced, so writes work again.
        assertEquals(DataResult.Success(Unit), repository.saveTokens(AuthTokens("access", null)))
    }
}

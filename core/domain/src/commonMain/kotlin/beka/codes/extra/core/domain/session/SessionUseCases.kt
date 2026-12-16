package beka.codes.extra.core.domain.session

import beka.codes.extra.core.common.DataError
import beka.codes.extra.core.common.EmptyResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged

class ObserveIsLoggedInUseCase(private val sessionRepository: SessionRepository) {
    operator fun invoke(): Flow<Boolean> = sessionRepository.isLoggedIn.distinctUntilChanged()
}

class SaveSessionUseCase(private val sessionRepository: SessionRepository) {
    suspend operator fun invoke(tokens: AuthTokens): EmptyResult<DataError.Local> = sessionRepository.saveTokens(tokens)
}

class LogoutUseCase(private val sessionRepository: SessionRepository) {
    suspend operator fun invoke(): EmptyResult<DataError.Local> = sessionRepository.clear()
}

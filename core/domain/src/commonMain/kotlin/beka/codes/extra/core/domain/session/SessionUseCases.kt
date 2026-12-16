package beka.codes.extra.core.domain.session

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged

class ObserveIsLoggedInUseCase(private val sessionRepository: SessionRepository) {
    operator fun invoke(): Flow<Boolean> = sessionRepository.isLoggedIn.distinctUntilChanged()
}

class SaveSessionUseCase(private val sessionRepository: SessionRepository) {
    suspend operator fun invoke(tokens: AuthTokens) = sessionRepository.saveTokens(tokens)
}

class LogoutUseCase(private val sessionRepository: SessionRepository) {
    suspend operator fun invoke() = sessionRepository.clear()
}

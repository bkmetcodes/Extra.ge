package beka.codes.extra.feature.profile.presentation

import androidx.lifecycle.viewModelScope
import beka.codes.extra.core.common.DataResult
import beka.codes.extra.core.domain.session.LogoutUseCase
import beka.codes.extra.core.domain.session.ObserveIsLoggedInUseCase
import beka.codes.extra.core.mvi.MviViewModel
import beka.codes.extra.core.navigation.AuthFlowRoute
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch

class ProfileViewModel(
    observeIsLoggedIn: ObserveIsLoggedInUseCase,
    private val logout: LogoutUseCase,
) : MviViewModel<ProfileState, ProfileIntent, ProfileEffect>(ProfileState()) {

    init {
        observeIsLoggedIn()
            .onEach { loggedIn -> setState { copy(isLoggedIn = loggedIn) } }
            .launchIn(viewModelScope)
    }

    override fun onIntent(intent: ProfileIntent) {
        when (intent) {
            ProfileIntent.LoginClicked -> sendEffect(ProfileEffect.Navigate(AuthFlowRoute))
            ProfileIntent.LogoutClicked -> logOut()
        }
    }

    private fun logOut() {
        if (currentState.isLoggingOut) return
        setState { copy(isLoggingOut = true, hasError = false) }
        viewModelScope.launch {
            val result = logout()
            setState { copy(isLoggingOut = false, hasError = result is DataResult.Failure) }
        }
    }
}

package beka.codes.extra.feature.auth.presentation.otp

import androidx.lifecycle.viewModelScope
import beka.codes.extra.core.common.DataResult
import beka.codes.extra.core.domain.session.AuthTokens
import beka.codes.extra.core.domain.session.SaveSessionUseCase
import beka.codes.extra.core.mvi.MviViewModel
import beka.codes.extra.core.navigation.OtpRoute
import kotlinx.coroutines.launch

class OtpViewModel(
    route: OtpRoute,
    private val saveSession: SaveSessionUseCase,
) : MviViewModel<OtpState, OtpIntent, OtpEffect>(OtpState(phone = route.phone)) {

    override fun onIntent(intent: OtpIntent) {
        when (intent) {
            is OtpIntent.CodeChanged -> setState { copy(code = intent.code.filter(Char::isDigit), hasError = false) }
            OtpIntent.VerifyClicked -> verify()
            OtpIntent.BackClicked -> sendEffect(OtpEffect.GoBack)
        }
    }

    private fun verify() {
        // canVerify is false while verifying, so a double tap can't start a second request.
        if (!currentState.canVerify) return
        setState { copy(isVerifying = true, hasError = false) }
        viewModelScope.launch {
            // TODO: verify the code with the auth service and save the tokens it returns.
            val result = saveSession(AuthTokens(accessToken = "skeleton-token", refreshToken = null))
            setState { copy(isVerifying = false, hasError = result is DataResult.Failure) }
            if (result is DataResult.Success) sendEffect(OtpEffect.LoggedIn)
        }
    }
}

package beka.codes.extra.feature.auth.presentation.login

import beka.codes.extra.core.mvi.MviViewModel

class LoginViewModel : MviViewModel<LoginState, LoginIntent, LoginEffect>(LoginState()) {

    override fun onIntent(intent: LoginIntent) {
        when (intent) {
            is LoginIntent.PhoneChanged -> setState { copy(phone = intent.phone) }
            // TODO: request an OTP from the auth service before moving on.
            LoginIntent.ContinueClicked -> if (currentState.canContinue) sendEffect(LoginEffect.OpenOtp(currentState.phone))
            LoginIntent.CloseClicked -> sendEffect(LoginEffect.Close)
        }
    }
}

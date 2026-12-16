package beka.codes.extra.feature.auth.presentation.login

import beka.codes.extra.core.mvi.UiEffect
import beka.codes.extra.core.mvi.UiIntent
import beka.codes.extra.core.mvi.UiState

data class LoginState(
    val phone: String = "",
) : UiState {
    // TODO: real validation rules (Georgian mobile numbers) once the auth API is documented.
    val canContinue: Boolean get() = phone.count(Char::isDigit) >= 9
}

sealed interface LoginIntent : UiIntent {
    data class PhoneChanged(val phone: String) : LoginIntent
    data object ContinueClicked : LoginIntent
    data object CloseClicked : LoginIntent
}

sealed interface LoginEffect : UiEffect {
    data class OpenOtp(val phone: String) : LoginEffect
    data object Close : LoginEffect
}

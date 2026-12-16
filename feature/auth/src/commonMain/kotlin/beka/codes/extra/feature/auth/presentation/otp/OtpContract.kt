package beka.codes.extra.feature.auth.presentation.otp

import beka.codes.extra.core.mvi.UiEffect
import beka.codes.extra.core.mvi.UiIntent
import beka.codes.extra.core.mvi.UiState

data class OtpState(
    val phone: String,
    val code: String = "",
    val isVerifying: Boolean = false,
    /** The last verification failed; cleared when the user edits the code. */
    val hasError: Boolean = false,
) : UiState {
    // TODO: real code length once the auth API is documented.
    val canVerify: Boolean get() = code.length >= 4 && !isVerifying
}

sealed interface OtpIntent : UiIntent {
    data class CodeChanged(val code: String) : OtpIntent
    data object VerifyClicked : OtpIntent
    data object BackClicked : OtpIntent
}

sealed interface OtpEffect : UiEffect {
    data object LoggedIn : OtpEffect
    data object GoBack : OtpEffect
}

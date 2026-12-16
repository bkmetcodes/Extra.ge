package beka.codes.extra.feature.profile.presentation

import beka.codes.extra.core.mvi.UiEffect
import beka.codes.extra.core.mvi.UiIntent
import beka.codes.extra.core.mvi.UiState
import beka.codes.extra.core.navigation.Route

data class ProfileState(
    /** null while the session is being read, so a logged-in user doesn't see the login button flash. */
    val isLoggedIn: Boolean? = null,
    val isLoggingOut: Boolean = false,
    /** The last logout failed. */
    val hasError: Boolean = false,
) : UiState

sealed interface ProfileIntent : UiIntent {
    data object LoginClicked : ProfileIntent
    data object LogoutClicked : ProfileIntent
}

sealed interface ProfileEffect : UiEffect {
    data class Navigate(val route: Route) : ProfileEffect
}

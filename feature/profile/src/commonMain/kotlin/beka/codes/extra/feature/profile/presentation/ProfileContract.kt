package beka.codes.extra.feature.profile.presentation

import beka.codes.extra.core.mvi.UiEffect
import beka.codes.extra.core.mvi.UiIntent
import beka.codes.extra.core.mvi.UiState
import beka.codes.extra.core.navigation.Route

data class ProfileState(
    val isLoggedIn: Boolean = false,
) : UiState

sealed interface ProfileIntent : UiIntent {
    data object LoginClicked : ProfileIntent
    data object LogoutClicked : ProfileIntent
}

sealed interface ProfileEffect : UiEffect {
    data class Navigate(val route: Route) : ProfileEffect
}

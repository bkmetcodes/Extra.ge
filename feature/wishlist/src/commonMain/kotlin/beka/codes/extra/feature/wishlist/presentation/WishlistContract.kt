package beka.codes.extra.feature.wishlist.presentation

import beka.codes.extra.core.mvi.UiEffect
import beka.codes.extra.core.mvi.UiIntent
import beka.codes.extra.core.mvi.UiState
import beka.codes.extra.core.navigation.Route

data class WishlistState(
    /** null while the session is being read. */
    val isLoggedIn: Boolean? = null,
) : UiState

sealed interface WishlistIntent : UiIntent {
    data object LoginClicked : WishlistIntent
    data class ProductClicked(val productId: String, val variantId: String) : WishlistIntent
}

sealed interface WishlistEffect : UiEffect {
    data class Navigate(val route: Route) : WishlistEffect
}

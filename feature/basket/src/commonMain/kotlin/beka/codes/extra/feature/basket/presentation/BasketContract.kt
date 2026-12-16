package beka.codes.extra.feature.basket.presentation

import beka.codes.extra.core.mvi.UiEffect
import beka.codes.extra.core.mvi.UiIntent
import beka.codes.extra.core.mvi.UiState
import beka.codes.extra.core.navigation.Route

data class BasketState(
    /** null while the session is being read. */
    val isLoggedIn: Boolean? = null,
) : UiState

sealed interface BasketIntent : UiIntent {
    data object LoginClicked : BasketIntent
    data class ProductClicked(val productId: String, val variantId: String) : BasketIntent
    data object CheckoutClicked : BasketIntent
}

sealed interface BasketEffect : UiEffect {
    data class Navigate(val route: Route) : BasketEffect
}

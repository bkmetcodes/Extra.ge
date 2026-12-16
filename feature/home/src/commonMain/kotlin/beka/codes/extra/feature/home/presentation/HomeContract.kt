package beka.codes.extra.feature.home.presentation

import beka.codes.extra.core.mvi.UiEffect
import beka.codes.extra.core.mvi.UiIntent
import beka.codes.extra.core.mvi.UiState
import beka.codes.extra.core.navigation.Route

data class HomeState(
    val searchQuery: String = "",
) : UiState

sealed interface HomeIntent : UiIntent {
    data class SearchQueryChanged(val query: String) : HomeIntent
    data object SearchSubmitted : HomeIntent
    data class ProductClicked(val productId: String, val variantId: String) : HomeIntent
    data class MerchantClicked(val merchantId: String) : HomeIntent
}

sealed interface HomeEffect : UiEffect {
    data class Navigate(val route: Route) : HomeEffect
}

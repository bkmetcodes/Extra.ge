package beka.codes.extra.feature.merchant.presentation

import beka.codes.extra.core.mvi.UiEffect
import beka.codes.extra.core.mvi.UiIntent
import beka.codes.extra.core.mvi.UiState
import beka.codes.extra.core.navigation.MerchantRoute
import beka.codes.extra.core.navigation.Route

data class MerchantState(
    val route: MerchantRoute,
) : UiState

sealed interface MerchantIntent : UiIntent {
    data object BackClicked : MerchantIntent
    data class ProductClicked(val productId: String, val variantId: String) : MerchantIntent
}

sealed interface MerchantEffect : UiEffect {
    data class Navigate(val route: Route) : MerchantEffect
    data object GoBack : MerchantEffect
}

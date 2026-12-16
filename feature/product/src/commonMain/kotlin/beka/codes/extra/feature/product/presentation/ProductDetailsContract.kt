package beka.codes.extra.feature.product.presentation

import beka.codes.extra.core.mvi.UiEffect
import beka.codes.extra.core.mvi.UiIntent
import beka.codes.extra.core.mvi.UiState
import beka.codes.extra.core.navigation.ProductDetailsRoute
import beka.codes.extra.core.navigation.Route

data class ProductDetailsState(
    val route: ProductDetailsRoute,
) : UiState

sealed interface ProductDetailsIntent : UiIntent {
    data object BackClicked : ProductDetailsIntent
    data class MerchantClicked(val merchantId: String) : ProductDetailsIntent
}

sealed interface ProductDetailsEffect : UiEffect {
    data class Navigate(val route: Route) : ProductDetailsEffect
    data object GoBack : ProductDetailsEffect
}

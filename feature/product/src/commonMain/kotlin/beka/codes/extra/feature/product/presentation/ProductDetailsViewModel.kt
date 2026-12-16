package beka.codes.extra.feature.product.presentation

import beka.codes.extra.core.mvi.MviViewModel
import beka.codes.extra.core.navigation.MerchantRoute
import beka.codes.extra.core.navigation.ProductDetailsRoute

/** Receives its [ProductDetailsRoute] as a Koin parameter: `koinViewModel { parametersOf(route) }`. */
class ProductDetailsViewModel(
    route: ProductDetailsRoute,
) : MviViewModel<ProductDetailsState, ProductDetailsIntent, ProductDetailsEffect>(ProductDetailsState(route)) {

    override fun onIntent(intent: ProductDetailsIntent) {
        when (intent) {
            ProductDetailsIntent.BackClicked -> sendEffect(ProductDetailsEffect.GoBack)
            is ProductDetailsIntent.MerchantClicked -> sendEffect(ProductDetailsEffect.Navigate(MerchantRoute(intent.merchantId)))
        }
    }
}

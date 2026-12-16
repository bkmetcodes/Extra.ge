package beka.codes.extra.feature.merchant.presentation

import beka.codes.extra.core.mvi.MviViewModel
import beka.codes.extra.core.navigation.MerchantRoute
import beka.codes.extra.core.navigation.ProductDetailsRoute

/** Receives its [MerchantRoute] as a Koin parameter: `koinViewModel { parametersOf(route) }`. */
class MerchantViewModel(
    route: MerchantRoute,
) : MviViewModel<MerchantState, MerchantIntent, MerchantEffect>(MerchantState(route)) {

    override fun onIntent(intent: MerchantIntent) {
        when (intent) {
            MerchantIntent.BackClicked -> sendEffect(MerchantEffect.GoBack)
            is MerchantIntent.ProductClicked ->
                sendEffect(MerchantEffect.Navigate(ProductDetailsRoute(intent.productId, intent.variantId)))
        }
    }
}

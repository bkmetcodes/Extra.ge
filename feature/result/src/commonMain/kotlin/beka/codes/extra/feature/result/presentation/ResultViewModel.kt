package beka.codes.extra.feature.result.presentation

import beka.codes.extra.core.mvi.MviViewModel
import beka.codes.extra.core.navigation.ProductDetailsRoute
import beka.codes.extra.core.navigation.ResultRoute

/** Receives its [ResultRoute] as a Koin parameter: `koinViewModel { parametersOf(route) }`. */
class ResultViewModel(
    route: ResultRoute,
) : MviViewModel<ResultState, ResultIntent, ResultEffect>(ResultState(route)) {

    override fun onIntent(intent: ResultIntent) {
        when (intent) {
            ResultIntent.BackClicked -> sendEffect(ResultEffect.GoBack)
            is ResultIntent.ProductClicked ->
                sendEffect(ResultEffect.Navigate(ProductDetailsRoute(intent.productId, intent.variantId)))
        }
    }
}

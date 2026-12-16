package beka.codes.extra.feature.home.presentation

import beka.codes.extra.core.mvi.MviViewModel
import beka.codes.extra.core.navigation.MerchantRoute
import beka.codes.extra.core.navigation.ProductDetailsRoute
import beka.codes.extra.core.navigation.ResultRoute

class HomeViewModel : MviViewModel<HomeState, HomeIntent, HomeEffect>(HomeState()) {

    override fun onIntent(intent: HomeIntent) {
        when (intent) {
            is HomeIntent.SearchQueryChanged -> setState { copy(searchQuery = intent.query) }
            HomeIntent.SearchSubmitted -> {
                val query = currentState.searchQuery.trim()
                if (query.isNotEmpty()) sendEffect(HomeEffect.Navigate(ResultRoute(query = query)))
            }
            is HomeIntent.ProductClicked ->
                sendEffect(HomeEffect.Navigate(ProductDetailsRoute(intent.productId, intent.variantId)))
            is HomeIntent.MerchantClicked -> sendEffect(HomeEffect.Navigate(MerchantRoute(intent.merchantId)))
        }
    }
}

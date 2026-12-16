package beka.codes.extra.feature.basket.presentation

import androidx.lifecycle.viewModelScope
import beka.codes.extra.core.domain.session.ObserveIsLoggedInUseCase
import beka.codes.extra.core.mvi.MviViewModel
import beka.codes.extra.core.navigation.AuthFlowRoute
import beka.codes.extra.core.navigation.CheckoutFlowRoute
import beka.codes.extra.core.navigation.ProductDetailsRoute
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class BasketViewModel(
    observeIsLoggedIn: ObserveIsLoggedInUseCase,
) : MviViewModel<BasketState, BasketIntent, BasketEffect>(BasketState()) {

    init {
        // The guest prompt turns into the real screen as soon as the Auth flow saves a session.
        observeIsLoggedIn()
            .onEach { loggedIn -> setState { copy(isLoggedIn = loggedIn) } }
            .launchIn(viewModelScope)
    }

    override fun onIntent(intent: BasketIntent) {
        when (intent) {
            BasketIntent.LoginClicked -> sendEffect(BasketEffect.Navigate(AuthFlowRoute))
            is BasketIntent.ProductClicked ->
                sendEffect(BasketEffect.Navigate(ProductDetailsRoute(intent.productId, intent.variantId)))
            BasketIntent.CheckoutClicked -> sendEffect(BasketEffect.Navigate(CheckoutFlowRoute))
        }
    }
}

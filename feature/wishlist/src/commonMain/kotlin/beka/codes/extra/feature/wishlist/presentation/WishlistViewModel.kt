package beka.codes.extra.feature.wishlist.presentation

import androidx.lifecycle.viewModelScope
import beka.codes.extra.core.domain.session.ObserveIsLoggedInUseCase
import beka.codes.extra.core.mvi.MviViewModel
import beka.codes.extra.core.navigation.AuthFlowRoute
import beka.codes.extra.core.navigation.ProductDetailsRoute
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

class WishlistViewModel(
    observeIsLoggedIn: ObserveIsLoggedInUseCase,
) : MviViewModel<WishlistState, WishlistIntent, WishlistEffect>(WishlistState()) {

    init {
        // The guest prompt turns into the real screen as soon as the Auth flow saves a session.
        observeIsLoggedIn()
            .onEach { loggedIn -> setState { copy(isLoggedIn = loggedIn) } }
            .launchIn(viewModelScope)
    }

    override fun onIntent(intent: WishlistIntent) {
        when (intent) {
            WishlistIntent.LoginClicked -> sendEffect(WishlistEffect.Navigate(AuthFlowRoute))
            is WishlistIntent.ProductClicked ->
                sendEffect(WishlistEffect.Navigate(ProductDetailsRoute(intent.productId, intent.variantId)))
        }
    }
}

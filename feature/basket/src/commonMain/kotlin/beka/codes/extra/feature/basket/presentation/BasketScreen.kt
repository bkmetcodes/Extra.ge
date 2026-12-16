package beka.codes.extra.feature.basket.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import beka.codes.extra.core.designsystem.component.DemoAction
import beka.codes.extra.core.designsystem.component.GuestPrompt
import beka.codes.extra.core.designsystem.component.PlaceholderScreen
import beka.codes.extra.core.designsystem.resources.*
import beka.codes.extra.core.mvi.CollectEffect
import beka.codes.extra.core.navigation.Navigator
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun BasketRoot(
    navigator: Navigator,
    viewModel: BasketViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    CollectEffect(viewModel.effects) { effect ->
        when (effect) {
            is BasketEffect.Navigate -> navigator.navigate(effect.route)
        }
    }
    BasketScreen(state = state, onIntent = viewModel::onIntent)
}

@Composable
fun BasketScreen(state: BasketState, onIntent: (BasketIntent) -> Unit) {
    PlaceholderScreen(title = stringResource(Res.string.tab_basket)) {
        when (state.isLoggedIn) {
            null -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
            false -> GuestPrompt(
                message = stringResource(Res.string.login_required_basket),
                onLoginClick = { onIntent(BasketIntent.LoginClicked) },
            )
            true -> {
                // TODO: real content once the basket endpoints are documented.
                Text(stringResource(Res.string.demo_logged_in))
                DemoAction(stringResource(Res.string.demo_open_product)) {
                    onIntent(BasketIntent.ProductClicked(productId = "demo-product", variantId = "demo-variant"))
                }
                DemoAction(stringResource(Res.string.demo_open_checkout)) { onIntent(BasketIntent.CheckoutClicked) }
            }
        }
    }
}

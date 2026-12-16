package beka.codes.extra.feature.wishlist.presentation

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import beka.codes.extra.core.designsystem.component.DemoAction
import beka.codes.extra.core.designsystem.component.GuestPrompt
import beka.codes.extra.core.designsystem.component.PlaceholderScreen
import beka.codes.extra.core.designsystem.resources.Res
import beka.codes.extra.core.designsystem.resources.demo_logged_in
import beka.codes.extra.core.designsystem.resources.demo_open_product
import beka.codes.extra.core.designsystem.resources.login_required_wishlist
import beka.codes.extra.core.designsystem.resources.tab_wishlist
import beka.codes.extra.core.mvi.CollectEffect
import beka.codes.extra.core.navigation.Navigator
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun WishlistRoot(
    navigator: Navigator,
    viewModel: WishlistViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    CollectEffect(viewModel.effects) { effect ->
        when (effect) {
            is WishlistEffect.Navigate -> navigator.navigate(effect.route)
        }
    }
    WishlistScreen(state = state, onIntent = viewModel::onIntent)
}

@Composable
fun WishlistScreen(state: WishlistState, onIntent: (WishlistIntent) -> Unit) {
    // The guest prompt and the spinner are centred, so only the logged-in content scrolls.
    PlaceholderScreen(title = stringResource(Res.string.tab_wishlist), scrollable = state.isLoggedIn == true) {
        when (state.isLoggedIn) {
            null -> CircularProgressIndicator()
            false -> GuestPrompt(
                message = stringResource(Res.string.login_required_wishlist),
                onLoginClick = { onIntent(WishlistIntent.LoginClicked) },
            )
            true -> {
                // TODO: real content once the wishlist endpoints are documented.
                Text(stringResource(Res.string.demo_logged_in))
                DemoAction(stringResource(Res.string.demo_open_product)) {
                    onIntent(WishlistIntent.ProductClicked(productId = "demo-product", variantId = "demo-variant"))
                }
            }
        }
    }
}

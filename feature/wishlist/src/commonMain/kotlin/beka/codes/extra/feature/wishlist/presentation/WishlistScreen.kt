package beka.codes.extra.feature.wishlist.presentation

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
    PlaceholderScreen(title = stringResource(Res.string.tab_wishlist)) {
        when (state.isLoggedIn) {
            null -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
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

package beka.codes.extra.feature.product.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import beka.codes.extra.core.designsystem.component.DemoAction
import beka.codes.extra.core.designsystem.component.PlaceholderScreen
import beka.codes.extra.core.designsystem.resources.*
import beka.codes.extra.core.mvi.CollectEffect
import beka.codes.extra.core.navigation.ProductDetailsRoute
import beka.codes.extra.core.navigation.Navigator
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun ProductDetailsRoot(
    route: ProductDetailsRoute,
    navigator: Navigator,
    viewModel: ProductDetailsViewModel = koinViewModel { parametersOf(route) },
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    CollectEffect(viewModel.effects) { effect ->
        when (effect) {
            is ProductDetailsEffect.Navigate -> navigator.navigate(effect.route)
            ProductDetailsEffect.GoBack -> navigator.goBack()
        }
    }
    ProductDetailsScreen(state = state, onIntent = viewModel::onIntent)
}

@Composable
fun ProductDetailsScreen(state: ProductDetailsState, onIntent: (ProductDetailsIntent) -> Unit) {
    // TODO: real content once the product endpoints are documented.
    PlaceholderScreen(
        title = stringResource(Res.string.screen_product_details),
        subtitle = "${state.route.productId} / ${state.route.variantId}",
        onBack = { onIntent(ProductDetailsIntent.BackClicked) },
    ) {
        DemoAction(stringResource(Res.string.demo_open_merchant)) {
            onIntent(ProductDetailsIntent.MerchantClicked(merchantId = "demo-merchant"))
        }
    }
}

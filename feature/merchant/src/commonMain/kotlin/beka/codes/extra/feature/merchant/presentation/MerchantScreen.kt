package beka.codes.extra.feature.merchant.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import beka.codes.extra.core.designsystem.component.DemoAction
import beka.codes.extra.core.designsystem.component.PlaceholderScreen
import beka.codes.extra.core.designsystem.resources.*
import beka.codes.extra.core.mvi.CollectEffect
import beka.codes.extra.core.navigation.MerchantRoute
import beka.codes.extra.core.navigation.Navigator
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun MerchantRoot(
    route: MerchantRoute,
    navigator: Navigator,
    viewModel: MerchantViewModel = koinViewModel { parametersOf(route) },
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    CollectEffect(viewModel.effects) { effect ->
        when (effect) {
            is MerchantEffect.Navigate -> navigator.navigate(effect.route)
            MerchantEffect.GoBack -> navigator.goBack()
        }
    }
    MerchantScreen(state = state, onIntent = viewModel::onIntent)
}

@Composable
fun MerchantScreen(state: MerchantState, onIntent: (MerchantIntent) -> Unit) {
    // TODO: real content once the merchant endpoints are documented.
    PlaceholderScreen(
        title = stringResource(Res.string.screen_merchant),
        subtitle = state.route.merchantId,
        onBack = { onIntent(MerchantIntent.BackClicked) },
    ) {
        DemoAction(stringResource(Res.string.demo_open_product)) {
            onIntent(MerchantIntent.ProductClicked(productId = "merchant-product", variantId = "merchant-variant"))
        }
    }
}

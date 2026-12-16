package beka.codes.extra.feature.result.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import beka.codes.extra.core.designsystem.component.DemoAction
import beka.codes.extra.core.designsystem.component.PlaceholderScreen
import beka.codes.extra.core.designsystem.resources.*
import beka.codes.extra.core.mvi.CollectEffect
import beka.codes.extra.core.navigation.ResultRoute
import beka.codes.extra.core.navigation.Navigator
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun ResultRoot(
    route: ResultRoute,
    navigator: Navigator,
    viewModel: ResultViewModel = koinViewModel { parametersOf(route) },
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    CollectEffect(viewModel.effects) { effect ->
        when (effect) {
            is ResultEffect.Navigate -> navigator.navigate(effect.route)
            ResultEffect.GoBack -> navigator.goBack()
        }
    }
    ResultScreen(state = state, onIntent = viewModel::onIntent)
}

@Composable
fun ResultScreen(state: ResultState, onIntent: (ResultIntent) -> Unit) {
    // TODO: real content once the result endpoints are documented.
    PlaceholderScreen(
        title = stringResource(Res.string.screen_results),
        subtitle = state.route.query ?: state.route.catalogId,
        onBack = { onIntent(ResultIntent.BackClicked) },
    ) {
        DemoAction(stringResource(Res.string.demo_open_product)) {
            onIntent(ResultIntent.ProductClicked(productId = "result-product", variantId = "result-variant"))
        }
    }
}

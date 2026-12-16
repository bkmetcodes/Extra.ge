package beka.codes.extra.feature.categories.presentation

import androidx.compose.runtime.Composable
import beka.codes.extra.core.designsystem.component.DemoAction
import beka.codes.extra.core.designsystem.component.PlaceholderScreen
import beka.codes.extra.core.designsystem.resources.Res
import beka.codes.extra.core.designsystem.resources.demo_open_results
import beka.codes.extra.core.designsystem.resources.tab_categories
import beka.codes.extra.core.mvi.CollectEffect
import beka.codes.extra.core.navigation.Navigator
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun CategoriesRoot(
    navigator: Navigator,
    viewModel: CategoriesViewModel = koinViewModel(),
) {
    CollectEffect(viewModel.effects) { effect ->
        when (effect) {
            is CategoriesEffect.Navigate -> navigator.navigate(effect.route)
        }
    }
    CategoriesScreen(onIntent = viewModel::onIntent)
}

@Composable
fun CategoriesScreen(onIntent: (CategoriesIntent) -> Unit) {
    // TODO: category tree once the catalog endpoints are documented.
    PlaceholderScreen(title = stringResource(Res.string.tab_categories)) {
        DemoAction(stringResource(Res.string.demo_open_results)) {
            onIntent(CategoriesIntent.CategoryClicked(catalogId = "demo-catalog"))
        }
    }
}

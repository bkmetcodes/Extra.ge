package beka.codes.extra.feature.home.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import beka.codes.extra.core.designsystem.component.DemoAction
import beka.codes.extra.core.designsystem.resources.Res
import beka.codes.extra.core.designsystem.resources.delivery_address_prompt
import beka.codes.extra.core.designsystem.resources.demo_open_merchant
import beka.codes.extra.core.designsystem.resources.demo_open_product
import beka.codes.extra.core.designsystem.resources.search_placeholder
import beka.codes.extra.core.designsystem.theme.ExtraTheme
import beka.codes.extra.core.mvi.CollectEffect
import beka.codes.extra.core.navigation.Navigator
import org.jetbrains.compose.resources.stringResource
import androidx.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun HomeRoot(
    navigator: Navigator,
    viewModel: HomeViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    CollectEffect(viewModel.effects) { effect ->
        when (effect) {
            is HomeEffect.Navigate -> navigator.navigate(effect.route)
        }
    }
    HomeScreen(state = state, onIntent = viewModel::onIntent)
}

@Composable
fun HomeScreen(
    state: HomeState,
    onIntent: (HomeIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize().statusBarsPadding().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        OutlinedTextField(
            value = state.searchQuery,
            onValueChange = { onIntent(HomeIntent.SearchQueryChanged(it)) },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text(stringResource(Res.string.search_placeholder)) },
            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
            singleLine = true,
            shape = MaterialTheme.shapes.extraLarge,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = { onIntent(HomeIntent.SearchSubmitted) }),
        )
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            Icon(Icons.Filled.LocationOn, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Text(stringResource(Res.string.delivery_address_prompt), style = MaterialTheme.typography.bodyMedium)
        }
        // TODO: banner carousel and product rows once the home feed endpoints are documented.
        DemoAction(stringResource(Res.string.demo_open_product)) {
            onIntent(HomeIntent.ProductClicked(productId = "demo-product", variantId = "demo-variant"))
        }
        DemoAction(stringResource(Res.string.demo_open_merchant)) {
            onIntent(HomeIntent.MerchantClicked(merchantId = "demo-merchant"))
        }
    }
}

@Preview
@Composable
private fun HomeScreenPreview() {
    ExtraTheme { HomeScreen(state = HomeState(), onIntent = {}) }
}

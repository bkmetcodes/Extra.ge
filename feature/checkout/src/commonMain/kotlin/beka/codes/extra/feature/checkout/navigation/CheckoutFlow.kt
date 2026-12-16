package beka.codes.extra.feature.checkout.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.scene.SinglePaneSceneStrategy
import androidx.navigation3.ui.NavDisplay
import beka.codes.extra.core.mvi.CollectEffect
import beka.codes.extra.core.navigation.BottomSheetSceneStrategy
import beka.codes.extra.core.navigation.CheckoutFlowRoute
import beka.codes.extra.core.navigation.CheckoutSummaryRoute
import beka.codes.extra.core.navigation.DeliveryMethodSheetRoute
import beka.codes.extra.core.navigation.NavSavedStateConfiguration
import beka.codes.extra.feature.checkout.CheckoutResult
import beka.codes.extra.feature.checkout.presentation.CheckoutEffect
import beka.codes.extra.feature.checkout.presentation.CheckoutSummaryScreen
import beka.codes.extra.feature.checkout.presentation.CheckoutViewModel
import beka.codes.extra.feature.checkout.presentation.DeliveryMethodSheet
import org.koin.compose.viewmodel.koinViewModel

/** Registers the Checkout flow on the root back stack. [onFinished] should pop [CheckoutFlowRoute]. */
fun EntryProviderScope<NavKey>.checkoutFlowEntry(onFinished: (CheckoutResult) -> Unit) {
    entry<CheckoutFlowRoute> { CheckoutFlow(onFinished) }
}

/** Replaces the old CheckoutActivity: its own back stack, with screens and bottom sheets. */
@Composable
fun CheckoutFlow(
    onFinished: (CheckoutResult) -> Unit,
    // Created here, outside the inner NavDisplay, so it lives as long as the flow.
    viewModel: CheckoutViewModel = koinViewModel(),
) {
    val backStack = rememberNavBackStack(NavSavedStateConfiguration, CheckoutSummaryRoute)
    val state by viewModel.state.collectAsStateWithLifecycle()

    CollectEffect(viewModel.effects) { effect ->
        when (effect) {
            // A double tap must not stack two sheets with the same key.
            CheckoutEffect.ShowDeliveryMethods ->
                if (backStack.lastOrNull() != DeliveryMethodSheetRoute) backStack.add(DeliveryMethodSheetRoute)
            CheckoutEffect.HideDeliveryMethods -> if (backStack.lastOrNull() == DeliveryMethodSheetRoute) backStack.removeLastOrNull()
            is CheckoutEffect.Finish -> onFinished(effect.result)
        }
    }

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        sceneStrategies = listOf(BottomSheetSceneStrategy(), SinglePaneSceneStrategy()),
        entryProvider = entryProvider {
            entry<CheckoutSummaryRoute> { CheckoutSummaryScreen(state, viewModel::onIntent) }
            entry<DeliveryMethodSheetRoute>(metadata = BottomSheetSceneStrategy.bottomSheet()) {
                DeliveryMethodSheet(state, viewModel::onIntent)
            }
        },
    )
}

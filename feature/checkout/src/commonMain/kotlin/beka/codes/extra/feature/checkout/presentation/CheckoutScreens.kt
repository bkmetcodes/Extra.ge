package beka.codes.extra.feature.checkout.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import beka.codes.extra.core.designsystem.component.DemoAction
import beka.codes.extra.core.designsystem.component.PlaceholderScreen
import beka.codes.extra.core.designsystem.resources.Res
import beka.codes.extra.core.designsystem.resources.checkout
import beka.codes.extra.core.designsystem.resources.delivery_courier
import beka.codes.extra.core.designsystem.resources.delivery_method
import beka.codes.extra.core.designsystem.resources.delivery_not_selected
import beka.codes.extra.core.designsystem.resources.delivery_pickup_point
import beka.codes.extra.core.designsystem.resources.place_order
import beka.codes.extra.feature.checkout.domain.DeliveryMethod
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun CheckoutSummaryScreen(state: CheckoutState, onIntent: (CheckoutIntent) -> Unit) {
    PlaceholderScreen(
        title = stringResource(Res.string.checkout),
        onBack = { onIntent(CheckoutIntent.CloseClicked) },
    ) {
        val method = state.deliveryMethod?.let { stringResource(it.label) } ?: stringResource(Res.string.delivery_not_selected)
        DemoAction("${stringResource(Res.string.delivery_method)}: $method") {
            onIntent(CheckoutIntent.ChooseDeliveryClicked)
        }
        Button(
            onClick = { onIntent(CheckoutIntent.PlaceOrderClicked) },
            enabled = state.canPlaceOrder,
            modifier = Modifier.fillMaxWidth(),
        ) { Text(stringResource(Res.string.place_order)) }
    }
}

/** Shown in a bottom sheet (see `BottomSheetSceneStrategy`). */
@Composable
internal fun DeliveryMethodSheet(state: CheckoutState, onIntent: (CheckoutIntent) -> Unit) {
    Column(Modifier.fillMaxWidth().navigationBarsPadding().padding(bottom = 16.dp)) {
        Text(
            text = stringResource(Res.string.delivery_method),
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        )
        DeliveryMethod.entries.forEach { method ->
            ListItem(
                headlineContent = { Text(stringResource(method.label)) },
                leadingContent = { RadioButton(selected = state.deliveryMethod == method, onClick = null) },
                modifier = Modifier.clickable { onIntent(CheckoutIntent.DeliveryMethodSelected(method)) },
            )
        }
    }
}

private val DeliveryMethod.label: StringResource
    get() = when (this) {
        DeliveryMethod.COURIER -> Res.string.delivery_courier
        DeliveryMethod.PICKUP_POINT -> Res.string.delivery_pickup_point
    }

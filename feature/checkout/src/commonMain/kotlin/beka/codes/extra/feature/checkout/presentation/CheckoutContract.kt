package beka.codes.extra.feature.checkout.presentation

import beka.codes.extra.core.mvi.UiEffect
import beka.codes.extra.core.mvi.UiIntent
import beka.codes.extra.core.mvi.UiState
import beka.codes.extra.feature.checkout.CheckoutResult
import beka.codes.extra.feature.checkout.domain.DeliveryMethod

data class CheckoutState(
    val deliveryMethod: DeliveryMethod? = null,
) : UiState {
    val canPlaceOrder: Boolean get() = deliveryMethod != null
}

sealed interface CheckoutIntent : UiIntent {
    data object ChooseDeliveryClicked : CheckoutIntent
    data class DeliveryMethodSelected(val method: DeliveryMethod) : CheckoutIntent
    data object PlaceOrderClicked : CheckoutIntent
    data object CloseClicked : CheckoutIntent
}

sealed interface CheckoutEffect : UiEffect {
    data object ShowDeliveryMethods : CheckoutEffect
    data object HideDeliveryMethods : CheckoutEffect
    data class Finish(val result: CheckoutResult) : CheckoutEffect
}

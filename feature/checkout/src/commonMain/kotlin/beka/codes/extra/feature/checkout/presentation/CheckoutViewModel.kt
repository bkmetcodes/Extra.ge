package beka.codes.extra.feature.checkout.presentation

import beka.codes.extra.core.mvi.MviViewModel
import beka.codes.extra.feature.checkout.CheckoutResult

/**
 * Scoped to the whole Checkout flow rather than to one screen, so every step and bottom sheet
 * of the flow reads and updates the same order draft.
 */
class CheckoutViewModel : MviViewModel<CheckoutState, CheckoutIntent, CheckoutEffect>(CheckoutState()) {

    override fun onIntent(intent: CheckoutIntent) {
        when (intent) {
            CheckoutIntent.ChooseDeliveryClicked -> sendEffect(CheckoutEffect.ShowDeliveryMethods)
            is CheckoutIntent.DeliveryMethodSelected -> {
                setState { copy(deliveryMethod = intent.method) }
                sendEffect(CheckoutEffect.HideDeliveryMethods)
            }
            // TODO: create the order with the orders service.
            CheckoutIntent.PlaceOrderClicked ->
                if (currentState.canPlaceOrder) sendEffect(CheckoutEffect.Finish(CheckoutResult.OrderPlaced))
            CheckoutIntent.CloseClicked -> sendEffect(CheckoutEffect.Finish(CheckoutResult.Cancelled))
        }
    }
}

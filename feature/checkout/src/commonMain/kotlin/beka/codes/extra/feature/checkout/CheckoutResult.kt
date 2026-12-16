package beka.codes.extra.feature.checkout

sealed interface CheckoutResult {
    data object OrderPlaced : CheckoutResult
    data object Cancelled : CheckoutResult
}

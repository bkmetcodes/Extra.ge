package beka.codes.extra.feature.result.presentation

import beka.codes.extra.core.mvi.UiEffect
import beka.codes.extra.core.mvi.UiIntent
import beka.codes.extra.core.mvi.UiState
import beka.codes.extra.core.navigation.ResultRoute
import beka.codes.extra.core.navigation.Route

data class ResultState(
    val route: ResultRoute,
) : UiState

sealed interface ResultIntent : UiIntent {
    data object BackClicked : ResultIntent
    data class ProductClicked(val productId: String, val variantId: String) : ResultIntent
}

sealed interface ResultEffect : UiEffect {
    data class Navigate(val route: Route) : ResultEffect
    data object GoBack : ResultEffect
}

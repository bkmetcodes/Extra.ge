package beka.codes.extra.feature.categories.presentation

import beka.codes.extra.core.mvi.UiEffect
import beka.codes.extra.core.mvi.UiIntent
import beka.codes.extra.core.mvi.UiState
import beka.codes.extra.core.navigation.Route

data object CategoriesState : UiState

sealed interface CategoriesIntent : UiIntent {
    data class CategoryClicked(val catalogId: String) : CategoriesIntent
}

sealed interface CategoriesEffect : UiEffect {
    data class Navigate(val route: Route) : CategoriesEffect
}

package beka.codes.extra.feature.categories.presentation

import beka.codes.extra.core.mvi.MviViewModel
import beka.codes.extra.core.navigation.ResultRoute

class CategoriesViewModel : MviViewModel<CategoriesState, CategoriesIntent, CategoriesEffect>(CategoriesState) {

    override fun onIntent(intent: CategoriesIntent) {
        when (intent) {
            is CategoriesIntent.CategoryClicked ->
                sendEffect(CategoriesEffect.Navigate(ResultRoute(catalogId = intent.catalogId)))
        }
    }
}

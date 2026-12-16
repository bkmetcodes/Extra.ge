package beka.codes.extra.feature.basket.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import beka.codes.extra.core.navigation.BasketRoute
import beka.codes.extra.core.navigation.Navigator
import beka.codes.extra.feature.basket.presentation.BasketRoot

fun EntryProviderScope<NavKey>.basketEntries(navigator: Navigator) {
    entry<BasketRoute> { BasketRoot(navigator) }
}

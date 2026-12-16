package beka.codes.extra.feature.product.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import beka.codes.extra.core.navigation.ProductDetailsRoute
import beka.codes.extra.core.navigation.Navigator
import beka.codes.extra.feature.product.presentation.ProductDetailsRoot

/** A shared destination: registered in every tab, so it opens inside whichever tab is active. */
fun EntryProviderScope<NavKey>.productEntries(navigator: Navigator) {
    entry<ProductDetailsRoute> { route -> ProductDetailsRoot(route, navigator) }
}

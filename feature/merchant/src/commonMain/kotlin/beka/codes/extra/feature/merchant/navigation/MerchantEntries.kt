package beka.codes.extra.feature.merchant.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import beka.codes.extra.core.navigation.MerchantRoute
import beka.codes.extra.core.navigation.Navigator
import beka.codes.extra.feature.merchant.presentation.MerchantRoot

/** A shared destination: registered in every tab, so it opens inside whichever tab is active. */
fun EntryProviderScope<NavKey>.merchantEntries(navigator: Navigator) {
    entry<MerchantRoute> { route -> MerchantRoot(route, navigator) }
}

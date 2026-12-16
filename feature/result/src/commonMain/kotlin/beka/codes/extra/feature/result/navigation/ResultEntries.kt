package beka.codes.extra.feature.result.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import beka.codes.extra.core.navigation.ResultRoute
import beka.codes.extra.core.navigation.Navigator
import beka.codes.extra.feature.result.presentation.ResultRoot

/** A shared destination: registered in every tab, so it opens inside whichever tab is active. */
fun EntryProviderScope<NavKey>.resultEntries(navigator: Navigator) {
    entry<ResultRoute> { route -> ResultRoot(route, navigator) }
}

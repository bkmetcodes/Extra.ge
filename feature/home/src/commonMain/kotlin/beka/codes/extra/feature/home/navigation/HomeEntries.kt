package beka.codes.extra.feature.home.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import beka.codes.extra.core.navigation.HomeRoute
import beka.codes.extra.core.navigation.Navigator
import beka.codes.extra.feature.home.presentation.HomeRoot

fun EntryProviderScope<NavKey>.homeEntries(navigator: Navigator) {
    entry<HomeRoute> { HomeRoot(navigator) }
}

package beka.codes.extra.feature.categories.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import beka.codes.extra.core.navigation.CategoriesRoute
import beka.codes.extra.core.navigation.Navigator
import beka.codes.extra.feature.categories.presentation.CategoriesRoot

fun EntryProviderScope<NavKey>.categoriesEntries(navigator: Navigator) {
    entry<CategoriesRoute> { CategoriesRoot(navigator) }
}

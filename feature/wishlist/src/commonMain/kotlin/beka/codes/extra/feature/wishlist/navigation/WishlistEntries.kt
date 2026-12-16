package beka.codes.extra.feature.wishlist.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import beka.codes.extra.core.navigation.WishlistRoute
import beka.codes.extra.core.navigation.Navigator
import beka.codes.extra.feature.wishlist.presentation.WishlistRoot

fun EntryProviderScope<NavKey>.wishlistEntries(navigator: Navigator) {
    entry<WishlistRoute> { WishlistRoot(navigator) }
}

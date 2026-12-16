package beka.codes.extra.feature.profile.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import beka.codes.extra.core.navigation.Navigator
import beka.codes.extra.core.navigation.ProfileRoute
import beka.codes.extra.feature.profile.presentation.ProfileRoot

fun EntryProviderScope<NavKey>.profileEntries(navigator: Navigator) {
    entry<ProfileRoute> { ProfileRoot(navigator) }
}

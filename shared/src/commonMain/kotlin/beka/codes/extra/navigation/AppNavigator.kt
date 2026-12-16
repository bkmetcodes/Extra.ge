package beka.codes.extra.navigation

import androidx.navigation3.runtime.NavKey
import beka.codes.extra.core.navigation.MainTabsRoute
import beka.codes.extra.core.navigation.Navigator
import beka.codes.extra.core.navigation.RootRoute
import beka.codes.extra.core.navigation.Route
import beka.codes.extra.core.navigation.TabNavigationState

/** Sends [RootRoute]s to the root back stack and everything else to the current tab. */
internal class AppNavigator(
    private val rootBackStack: MutableList<NavKey>,
    private val tabs: TabNavigationState,
) : Navigator {

    override fun navigate(route: Route) {
        when (route) {
            MainTabsRoute -> Unit
            is RootRoute -> if (rootBackStack.lastOrNull() != route) rootBackStack.add(route)
            else -> tabs.navigate(route)
        }
    }

    override fun goBack() {
        tabs.back()
    }
}

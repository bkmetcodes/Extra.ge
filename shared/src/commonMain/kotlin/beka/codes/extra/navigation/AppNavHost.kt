package beka.codes.extra.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import beka.codes.extra.core.navigation.AuthFlowRoute
import beka.codes.extra.core.navigation.CheckoutFlowRoute
import beka.codes.extra.core.navigation.MainTabsRoute
import beka.codes.extra.core.navigation.NavSavedStateConfiguration
import beka.codes.extra.core.navigation.RootRoute
import beka.codes.extra.feature.auth.navigation.authFlowEntry
import beka.codes.extra.feature.checkout.navigation.checkoutFlowEntry

/**
 * The root back stack: `[MainTabs]`, with full-screen flows (Auth, Checkout) pushed on top of it.
 * A flow covers the bottom bar and pops itself when it finishes.
 */
@Composable
internal fun AppNavHost() {
    val rootBackStack = rememberNavBackStack(NavSavedStateConfiguration, MainTabsRoute)

    NavDisplay(
        backStack = rootBackStack,
        // MainTabsRoute is never popped: NavDisplay throws on an empty back stack.
        onBack = { if (rootBackStack.size > 1) rootBackStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider<NavKey> {
            entry<MainTabsRoute> { MainTabs(rootBackStack) }
            // Wishlist and Basket observe the session, so they don't need the result:
            // they switch from the guest prompt to their content on their own.
            authFlowEntry(onFinished = { rootBackStack.popFlow(AuthFlowRoute) })
            checkoutFlowEntry(onFinished = { rootBackStack.popFlow(CheckoutFlowRoute) })
        },
    )
}

/**
 * Pops [flow] only if it is on top. A flow can report that it finished twice (a double tap on close,
 * a finish racing a back gesture); the second call must not pop whatever is underneath.
 */
private fun MutableList<NavKey>.popFlow(flow: RootRoute) {
    if (size > 1 && lastOrNull() == flow) removeLastOrNull()
}

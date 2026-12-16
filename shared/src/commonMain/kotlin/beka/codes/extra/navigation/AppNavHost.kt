package beka.codes.extra.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import beka.codes.extra.core.navigation.MainTabsRoute
import beka.codes.extra.core.navigation.NavSavedStateConfiguration
import beka.codes.extra.feature.auth.navigation.authFlowEntry
import beka.codes.extra.feature.checkout.navigation.checkoutFlowEntry

/**
 * The root back stack: `[MainTabs]`, with full-screen flows (Auth, Checkout) pushed on top of it.
 * A flow covers the bottom bar and pops itself when it finishes.
 */
@Composable
internal fun AppNavHost() {
    val rootBackStack = rememberNavBackStack(NavSavedStateConfiguration, MainTabsRoute)
    val popFlow: (Any) -> Unit = { if (rootBackStack.size > 1) rootBackStack.removeLastOrNull() }

    NavDisplay(
        backStack = rootBackStack,
        onBack = { rootBackStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider<NavKey> {
            entry<MainTabsRoute> { MainTabs(rootBackStack) }
            // Wishlist and Basket observe the session, so they don't need the result:
            // they switch from the guest prompt to their content on their own.
            authFlowEntry(onFinished = popFlow)
            checkoutFlowEntry(onFinished = popFlow)
        },
    )
}

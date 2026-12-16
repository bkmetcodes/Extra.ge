package beka.codes.extra.navigation

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberDecoratedNavEntries
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import beka.codes.extra.core.designsystem.resources.Res
import beka.codes.extra.core.designsystem.resources.tab_basket
import beka.codes.extra.core.designsystem.resources.tab_categories
import beka.codes.extra.core.designsystem.resources.tab_home
import beka.codes.extra.core.designsystem.resources.tab_moitane
import beka.codes.extra.core.designsystem.resources.tab_profile
import beka.codes.extra.core.designsystem.resources.tab_wishlist
import beka.codes.extra.core.domain.external.ExternalApp
import beka.codes.extra.core.domain.external.ExternalAppLauncher
import beka.codes.extra.core.navigation.Navigator
import beka.codes.extra.core.navigation.Tab
import beka.codes.extra.core.navigation.TabNavigationState
import beka.codes.extra.core.navigation.rememberTabNavigationState
import beka.codes.extra.feature.basket.navigation.basketEntries
import beka.codes.extra.feature.categories.navigation.categoriesEntries
import beka.codes.extra.feature.home.navigation.homeEntries
import beka.codes.extra.feature.merchant.navigation.merchantEntries
import beka.codes.extra.feature.product.navigation.productEntries
import beka.codes.extra.feature.profile.navigation.profileEntries
import beka.codes.extra.feature.result.navigation.resultEntries
import beka.codes.extra.feature.wishlist.navigation.wishlistEntries
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.koinInject

/**
 * The bottom bar and one back stack per tab.
 *
 * Every tab's entries are decorated on every composition (not only the visible tab's), so saved
 * state and ViewModels survive tab switches. Content keys carry the tab and the position in its
 * stack, so they are unique: the same product open in two tabs, or twice in one tab
 * (product → merchant → the same product), gets independent entries.
 */
@Composable
internal fun MainTabs(rootBackStack: MutableList<NavKey>) {
    val tabState = rememberTabNavigationState()
    val navigator: Navigator = remember(rootBackStack, tabState) { AppNavigator(rootBackStack, tabState) }
    val launcher = koinInject<ExternalAppLauncher>()

    val provider = remember(navigator) {
        entryProvider<NavKey> {
            homeEntries(navigator)
            categoriesEntries(navigator)
            wishlistEntries(navigator)
            basketEntries(navigator)
            profileEntries(navigator)
            // Shared destinations, available in every tab.
            productEntries(navigator)
            merchantEntries(navigator)
            resultEntries(navigator)
        }
    }
    val saveableStateDecorator = rememberSaveableStateHolderNavEntryDecorator<NavKey>()
    val viewModelStoreDecorator = rememberViewModelStoreNavEntryDecorator<NavKey>()
    val decorators = remember(saveableStateDecorator, viewModelStoreDecorator) {
        listOf(saveableStateDecorator, viewModelStoreDecorator)
    }
    val entriesByTab = Tab.entries.associateWith { tab ->
        // Reading the stack here subscribes to it; the entries are only rebuilt when this tab's stack changes.
        val keys = tabState.backStacks.getValue(tab).toList()
        val entries = remember(provider, keys) {
            keys.mapIndexed { index, key -> provider(key).scopedTo(tab, index, key) }
        }
        rememberDecoratedNavEntries(entries = entries, entryDecorators = decorators)
    }

    Scaffold(
        // The screens inside handle the status bar themselves.
        contentWindowInsets = WindowInsets(0),
        bottomBar = {
            ExtraBottomBar(
                tabState = tabState,
                onMoitaneClick = { launcher.openOrStore(ExternalApp.Moitane) },
            )
        },
    ) { padding ->
        NavDisplay(
            entries = tabState.visibleTabs.flatMap { entriesByTab.getValue(it) },
            onBack = { tabState.back() },
            modifier = Modifier.padding(padding).consumeWindowInsets(padding),
        )
    }
}

/**
 * Navigation 3 needs content keys that are unique within the displayed entries. Stacks only grow and
 * shrink at the top, so an entry keeps its index (and its key) for as long as it is on the stack.
 */
private fun NavEntry<NavKey>.scopedTo(tab: Tab, index: Int, key: NavKey): NavEntry<NavKey> {
    val entry = this
    return NavEntry(key = key, contentKey = "${tab.name}:$index:${entry.contentKey}", metadata = entry.metadata) {
        entry.Content()
    }
}

@Composable
private fun ExtraBottomBar(tabState: TabNavigationState, onMoitaneClick: () -> Unit) {
    NavigationBar {
        BottomBarItem.entries.forEach { item ->
            val tab = item.tab
            val selected = tab != null && tab == tabState.currentTab
            NavigationBarItem(
                selected = selected,
                onClick = { if (tab != null) tabState.select(tab) else onMoitaneClick() },
                icon = { Icon(if (selected) item.selectedIcon else item.icon, contentDescription = null) },
                label = { Text(stringResource(item.label), maxLines = 1, overflow = TextOverflow.Ellipsis) },
            )
        }
    }
}

/** Bottom bar order, as on extra.ge. Moitane has no [tab]: it opens another app. */
private enum class BottomBarItem(
    val tab: Tab?,
    val label: StringResource,
    val icon: ImageVector,
    val selectedIcon: ImageVector = icon,
) {
    HOME(Tab.HOME, Res.string.tab_home, Icons.Outlined.Home, Icons.Filled.Home),
    CATEGORIES(Tab.CATEGORIES, Res.string.tab_categories, Icons.Filled.Menu),
    MOITANE(null, Res.string.tab_moitane, Icons.AutoMirrored.Filled.List),
    WISHLIST(Tab.WISHLIST, Res.string.tab_wishlist, Icons.Outlined.FavoriteBorder, Icons.Filled.Favorite),
    BASKET(Tab.BASKET, Res.string.tab_basket, Icons.Outlined.ShoppingCart, Icons.Filled.ShoppingCart),
    PROFILE(Tab.PROFILE, Res.string.tab_profile, Icons.Outlined.Person, Icons.Filled.Person),
}

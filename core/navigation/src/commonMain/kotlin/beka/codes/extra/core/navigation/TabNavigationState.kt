package beka.codes.extra.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack

/**
 * One back stack per [Tab], all kept alive while the user switches tabs.
 *
 * - Selecting the current tab again pops it to its root.
 * - Back pops the current tab; at a tab root other than [startTab] it goes to [startTab].
 */
@Stable
class TabNavigationState(
    val startTab: Tab,
    currentTab: MutableState<Tab>,
    val backStacks: Map<Tab, MutableList<NavKey>>,
) {
    var currentTab: Tab by currentTab
        private set

    val currentStack: MutableList<NavKey> get() = backStacks.getValue(currentTab)

    /** Tabs whose entries are shown, bottom to top: the start tab stays underneath so back can reach it. */
    val visibleTabs: List<Tab> get() = if (currentTab == startTab) listOf(startTab) else listOf(startTab, currentTab)

    fun select(tab: Tab) {
        if (tab == currentTab) popToRoot(tab) else currentTab = tab
    }

    /**
     * Pushes [key] onto the current tab. A key equal to the current top is ignored: a double tap
     * would otherwise open the same screen twice.
     */
    fun navigate(key: NavKey) {
        val stack = currentStack
        if (stack.lastOrNull() != key) stack.add(key)
    }

    /** Returns false if there was nowhere to go back to, so the caller can let the system handle it. */
    fun back(): Boolean {
        val stack = currentStack
        return when {
            stack.size > 1 -> {
                stack.removeAt(stack.lastIndex)
                true
            }
            currentTab != startTab -> {
                currentTab = startTab
                true
            }
            else -> false
        }
    }

    private fun popToRoot(tab: Tab) {
        val stack = backStacks.getValue(tab)
        while (stack.size > 1) stack.removeAt(stack.lastIndex)
    }
}

@Composable
fun rememberTabNavigationState(startTab: Tab = Tab.HOME): TabNavigationState {
    val currentTab = rememberSaveable { mutableStateOf(startTab) }
    val backStacks = Tab.entries.associateWith { tab -> rememberNavBackStack(NavSavedStateConfiguration, tab.root) }
    return remember(currentTab, backStacks) {
        TabNavigationState(startTab = startTab, currentTab = currentTab, backStacks = backStacks)
    }
}

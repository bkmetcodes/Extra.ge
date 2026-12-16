package beka.codes.extra.core.navigation

import androidx.compose.runtime.mutableStateOf
import androidx.navigation3.runtime.NavKey
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class TabNavigationStateTest {

    private fun state() = TabNavigationState(
        startTab = Tab.HOME,
        currentTab = mutableStateOf(Tab.HOME),
        backStacks = Tab.entries.associateWith { mutableListOf<NavKey>(it.root) },
    )

    private val product = ProductDetailsRoute(productId = "1", variantId = "2")

    @Test
    fun eachTabKeepsItsOwnStack() {
        val state = state()
        state.navigate(product)
        state.select(Tab.CATEGORIES)
        state.navigate(MerchantRoute("m"))

        state.select(Tab.HOME)
        assertEquals(listOf<NavKey>(HomeRoute, product), state.currentStack)
        assertEquals(listOf<NavKey>(CategoriesRoute, MerchantRoute("m")), state.backStacks.getValue(Tab.CATEGORIES))
    }

    @Test
    fun reselectingTheCurrentTabPopsToItsRoot() {
        val state = state()
        state.select(Tab.BASKET)
        state.navigate(product)
        state.navigate(MerchantRoute("m"))

        state.select(Tab.BASKET)
        assertEquals(listOf<NavKey>(BasketRoute), state.currentStack)
    }

    @Test
    fun backPopsThenReturnsToStartTabThenGivesUp() {
        val state = state()
        state.select(Tab.PROFILE)
        state.navigate(product)

        assertTrue(state.back())
        assertEquals(listOf<NavKey>(ProfileRoute), state.currentStack)

        assertTrue(state.back())
        assertEquals(Tab.HOME, state.currentTab)

        assertFalse(state.back())
    }

    @Test
    fun startTabIsShownUnderneathOtherTabs() {
        val state = state()
        assertEquals(listOf(Tab.HOME), state.visibleTabs)
        state.select(Tab.WISHLIST)
        assertEquals(listOf(Tab.HOME, Tab.WISHLIST), state.visibleTabs)
    }

    @Test
    fun pushingTheCurrentTopAgainIsIgnored() {
        val state = state()
        state.navigate(product)
        state.navigate(product)
        assertEquals(listOf<NavKey>(HomeRoute, product), state.currentStack)
    }

    @Test
    fun theSameRouteCanReturnFurtherUpTheStack() {
        val state = state()
        state.navigate(product)
        state.navigate(MerchantRoute("m"))
        state.navigate(product)
        assertEquals(listOf<NavKey>(HomeRoute, product, MerchantRoute("m"), product), state.currentStack)
    }
}

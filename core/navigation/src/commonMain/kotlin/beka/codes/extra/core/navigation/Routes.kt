package beka.codes.extra.core.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

/**
 * Every destination in the app. It's one sealed hierarchy, so [NavSavedStateConfiguration] can
 * register all subtypes for back stack saving on iOS without listing them by hand.
 *
 * Features never import each other: to open another feature's screen they push its route.
 */
@Serializable
sealed interface Route : NavKey

/** A full-screen flow pushed on the root back stack, above the bottom bar (the old Activities). */
@Serializable
sealed interface RootRoute : Route

// region Root

@Serializable
data object MainTabsRoute : RootRoute

@Serializable
data object AuthFlowRoute : RootRoute

@Serializable
data object CheckoutFlowRoute : RootRoute

// endregion

// region Tab roots

@Serializable
data object HomeRoute : Route

@Serializable
data object CategoriesRoute : Route

@Serializable
data object WishlistRoute : Route

@Serializable
data object BasketRoute : Route

@Serializable
data object ProfileRoute : Route

// endregion

// region Shared destinations: can be opened inside any tab

@Serializable
data class ProductDetailsRoute(val productId: String, val variantId: String) : Route

@Serializable
data class MerchantRoute(val merchantId: String) : Route

/** Product list for a search query or a catalog. */
@Serializable
data class ResultRoute(val query: String? = null, val catalogId: String? = null) : Route

// endregion

// region Auth flow (inner back stack)

@Serializable
data object LoginRoute : Route

@Serializable
data class OtpRoute(val phone: String) : Route

// endregion

// region Checkout flow (inner back stack)

@Serializable
data object CheckoutSummaryRoute : Route

@Serializable
data object DeliveryMethodSheetRoute : Route

// endregion

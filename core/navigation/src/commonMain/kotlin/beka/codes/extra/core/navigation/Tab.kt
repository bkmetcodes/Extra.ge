package beka.codes.extra.core.navigation

/**
 * The bottom bar tabs that own a back stack. Moitane is a bottom bar item too, but it opens
 * another app, so it is not a [Tab].
 */
enum class Tab(val root: Route) {
    HOME(HomeRoute),
    CATEGORIES(CategoriesRoute),
    WISHLIST(WishlistRoute),
    BASKET(BasketRoute),
    PROFILE(ProfileRoute),
}

package beka.codes.extra.core.navigation

/** What a feature's entries use to move around. Implemented in `:shared`. */
interface Navigator {
    /** [RootRoute]s cover the bottom bar; any other route is pushed onto the current tab. */
    fun navigate(route: Route)

    fun goBack()
}

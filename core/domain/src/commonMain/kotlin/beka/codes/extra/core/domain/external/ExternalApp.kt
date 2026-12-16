package beka.codes.extra.core.domain.external

/** Another app the user can be sent to, e.g. Moitane from the bottom bar. */
data class ExternalApp(
    val androidPackage: String,
    val iosUrlScheme: String,
    val appStoreId: String,
) {
    companion object {
        // TODO: replace with the real Moitane identifiers.
        val Moitane = ExternalApp(
            androidPackage = "TODO.moitane.package",
            iosUrlScheme = "todo-moitane://",
            appStoreId = "TODO",
        )
    }
}

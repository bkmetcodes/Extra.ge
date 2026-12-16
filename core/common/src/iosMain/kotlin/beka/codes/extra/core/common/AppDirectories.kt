package beka.codes.extra.core.common

import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSApplicationSupportDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSURL
import platform.Foundation.NSUserDomainMask

/**
 * Where the app keeps its private files on iOS (the database, DataStore). Application Support is not
 * shown in the Files app, unlike Documents. It doesn't exist on first launch, hence `create = true`.
 */
@OptIn(ExperimentalForeignApi::class)
fun applicationSupportDirectory(): String {
    val url: NSURL? = NSFileManager.defaultManager.URLForDirectory(
        directory = NSApplicationSupportDirectory,
        inDomain = NSUserDomainMask,
        appropriateForURL = null,
        create = true,
        error = null,
    )
    return checkNotNull(url?.path) { "Application Support directory is unavailable" }
}

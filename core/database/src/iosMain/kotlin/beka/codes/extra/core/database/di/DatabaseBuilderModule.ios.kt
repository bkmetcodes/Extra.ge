package beka.codes.extra.core.database.di

import androidx.room.Room
import androidx.room.RoomDatabase
import beka.codes.extra.core.database.ExtraDatabase
import kotlinx.cinterop.ExperimentalForeignApi
import org.koin.core.module.Module
import org.koin.dsl.module
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSFileManager
import platform.Foundation.NSURL
import platform.Foundation.NSUserDomainMask

internal actual val databaseBuilderModule: Module = module {
    single<RoomDatabase.Builder<ExtraDatabase>> {
        Room.databaseBuilder<ExtraDatabase>(name = documentDirectory() + "/" + ExtraDatabase.FILE_NAME)
    }
}

@OptIn(ExperimentalForeignApi::class)
private fun documentDirectory(): String {
    val url: NSURL? = NSFileManager.defaultManager.URLForDirectory(
        directory = NSDocumentDirectory,
        inDomain = NSUserDomainMask,
        appropriateForURL = null,
        create = false,
        error = null,
    )
    return requireNotNull(url?.path) { "No documents directory" }
}

package beka.codes.extra.core.database.di

import androidx.room.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import beka.codes.extra.core.database.ExtraDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import org.koin.core.module.Module
import org.koin.dsl.module

/** Provides `RoomDatabase.Builder<ExtraDatabase>`; needs a Context on Android, a file path on iOS. */
internal expect val databaseBuilderModule: Module

val databaseModule = module {
    includes(databaseBuilderModule)
    single<ExtraDatabase> {
        get<RoomDatabase.Builder<ExtraDatabase>>()
            .setDriver(BundledSQLiteDriver())
            .setQueryCoroutineContext(Dispatchers.IO)
            .build()
    }
    single { get<ExtraDatabase>().searchHistoryDao() }
}

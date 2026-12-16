package beka.codes.extra.core.database.di

import androidx.room.Room
import androidx.room.RoomDatabase
import beka.codes.extra.core.common.applicationSupportDirectory
import beka.codes.extra.core.database.ExtraDatabase
import org.koin.core.module.Module
import org.koin.dsl.module

internal actual val databaseBuilderModule: Module = module {
    single<RoomDatabase.Builder<ExtraDatabase>> {
        Room.databaseBuilder<ExtraDatabase>(name = applicationSupportDirectory() + "/" + ExtraDatabase.FILE_NAME)
    }
}

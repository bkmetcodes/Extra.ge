package beka.codes.extra.core.database.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import beka.codes.extra.core.database.ExtraDatabase
import org.koin.core.module.Module
import org.koin.dsl.module

internal actual val databaseBuilderModule: Module = module {
    single<RoomDatabase.Builder<ExtraDatabase>> {
        val context = get<Context>().applicationContext
        Room.databaseBuilder<ExtraDatabase>(
            context = context,
            name = context.getDatabasePath(ExtraDatabase.FILE_NAME).absolutePath,
        )
    }
}

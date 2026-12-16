package beka.codes.extra.core.database

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import beka.codes.extra.core.database.searchhistory.SearchHistoryDao
import beka.codes.extra.core.database.searchhistory.SearchHistoryEntity

@Database(
    entities = [SearchHistoryEntity::class],
    version = 1,
    exportSchema = true,
)
@ConstructedBy(ExtraDatabaseConstructor::class)
abstract class ExtraDatabase : RoomDatabase() {
    abstract fun searchHistoryDao(): SearchHistoryDao

    companion object {
        const val FILE_NAME = "extra.db"
    }
}

/** Room generates the `actual` for each platform. */
@Suppress("KotlinNoActualForExpect")
expect object ExtraDatabaseConstructor : RoomDatabaseConstructor<ExtraDatabase> {
    override fun initialize(): ExtraDatabase
}

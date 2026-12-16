package beka.codes.extra.core.database.searchhistory

import androidx.room.Entity
import androidx.room.PrimaryKey

/** Recent search queries. A placeholder table until the first real feature needs local storage. */
@Entity(tableName = "search_history")
data class SearchHistoryEntity(
    @PrimaryKey val query: String,
    val searchedAtMillis: Long,
)

package com.rithik.openseed.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "downloads")
data class DownloadEntity(
    @PrimaryKey val infoHash: String,
    val name: String,
    val category: String,
    val sourceName: String?,
    val detailsUrl: String?,
    val torrentUrl: String?,
    val magnet: String?,
    val savePath: String,
    val addedAt: Long,
    val completedAt: Long? = null,
    val totalBytes: Long = 0,
    val removed: Boolean = false,
    /** Worst safety level found in the file list (INFO/WARNING/DANGER) or null. */
    val safetyLevel: String? = null,
    val safetyNote: String? = null,
)

@Entity(tableName = "search_history")
data class SearchHistoryEntity(
    @PrimaryKey val query: String,
    val count: Int,
    val lastUsed: Long,
)

@Dao
interface DownloadDao {
    @Query("SELECT * FROM downloads ORDER BY addedAt DESC")
    fun observeAll(): Flow<List<DownloadEntity>>

    @Query("SELECT * FROM downloads WHERE infoHash = :hash")
    suspend fun get(hash: String): DownloadEntity?

    @Upsert
    suspend fun upsert(e: DownloadEntity)

    @Query("UPDATE downloads SET completedAt = :at WHERE infoHash = :hash AND completedAt IS NULL")
    suspend fun markCompleted(hash: String, at: Long)

    @Query("UPDATE downloads SET name = :name, totalBytes = :size WHERE infoHash = :hash")
    suspend fun updateMeta(hash: String, name: String, size: Long)

    @Query("UPDATE downloads SET safetyLevel = :level, safetyNote = :note WHERE infoHash = :hash")
    suspend fun setSafety(hash: String, level: String?, note: String?)

    @Query("UPDATE downloads SET removed = 1 WHERE infoHash = :hash")
    suspend fun markRemoved(hash: String)

    @Query("DELETE FROM downloads WHERE removed = 1")
    suspend fun clearRemoved()

    @Query("DELETE FROM downloads WHERE infoHash = :hash")
    suspend fun delete(hash: String)
}

@Dao
interface HistoryDao {
    @Query("SELECT * FROM search_history ORDER BY lastUsed DESC LIMIT :limit")
    fun recent(limit: Int): Flow<List<SearchHistoryEntity>>

    @Query("SELECT * FROM search_history ORDER BY count DESC, lastUsed DESC LIMIT :limit")
    fun top(limit: Int): Flow<List<SearchHistoryEntity>>

    @Query("SELECT * FROM search_history WHERE query = :q")
    suspend fun get(q: String): SearchHistoryEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun put(e: SearchHistoryEntity)

    @Query("DELETE FROM search_history WHERE query = :q")
    suspend fun delete(q: String)

    @Query("DELETE FROM search_history")
    suspend fun clear()
}

@Database(entities = [DownloadEntity::class, SearchHistoryEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun downloads(): DownloadDao
    abstract fun history(): HistoryDao

    companion object {
        fun create(context: Context): AppDatabase =
            Room.databaseBuilder(context, AppDatabase::class.java, "openseed.db").fallbackToDestructiveMigration().build()
    }
}

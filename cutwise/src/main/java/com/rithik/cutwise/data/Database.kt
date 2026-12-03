package com.rithik.cutwise.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Index
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

enum class ProjectStatus { IMPORTED, ANALYSING, READY, FAILED, CANCELLED, EXPORTING, EXPORTED }

/** Analysis stages in the order they run. */
enum class Stage(val label: String) {
    EXTRACTING_AUDIO("Extracting audio"),
    DETECTING_SPEECH("Detecting speech segments"),
    PREPARING_ASR("Preparing speech recognition"),
    TRANSCRIBING("Transcribing"),
    FINDING_REPEATS("Identifying repeated sentences"),
    COMPARING_TAKES("Comparing takes"),
    AUDIO_QUALITY("Evaluating audio quality"),
    EDIT_DECISIONS("Generating editing decisions"),
    DONE("Done"),
}

@Entity(tableName = "projects")
data class ProjectEntity(
    @PrimaryKey val id: String,
    val name: String,
    /** Persisted SAF uri of the ORIGINAL file. The source is never copied or modified. */
    val sourceUri: String,
    val durationMs: Long,
    val width: Int,
    val height: Int,
    val rotation: Int,
    val frameRate: Float,
    val hasAudio: Boolean,
    val sizeBytes: Long,
    val videoMime: String?,
    val audioMime: String?,
    val status: ProjectStatus,
    val stage: Stage?,
    /** Real progress of the current stage, 0..1. */
    val stageProgress: Float,
    val errorMessage: String?,
    val language: String?,
    val editedDurationMs: Long,
    val wordCount: Int,
    val retakeGroups: Int,
    val reviewCount: Int,
    val exportUri: String?,
    val exportSettings: String?,
    val exportProgress: Float,
    val createdAt: Long,
    val updatedAt: Long,
)

@Entity(tableName = "history", indices = [Index("projectId")])
data class HistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val projectId: String,
    val time: Long,
    val level: String,
    val message: String,
)

@Dao
interface ProjectDao {
    @Query("SELECT * FROM projects ORDER BY updatedAt DESC")
    fun all(): Flow<List<ProjectEntity>>

    @Query("SELECT * FROM projects WHERE id = :id")
    fun observe(id: String): Flow<ProjectEntity?>

    @Query("SELECT * FROM projects WHERE id = :id")
    suspend fun get(id: String): ProjectEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(p: ProjectEntity)

    @Update
    suspend fun update(p: ProjectEntity)

    @Query("DELETE FROM projects WHERE id = :id")
    suspend fun delete(id: String)

    @Query("SELECT COUNT(*) FROM projects WHERE sourceUri = :uri")
    suspend fun countByUri(uri: String): Int

    @Query("SELECT * FROM projects")
    suspend fun allOnce(): List<ProjectEntity>

    @Query("UPDATE projects SET stage = :stage, stageProgress = :progress, status = :status, updatedAt = :now WHERE id = :id")
    suspend fun setStage(id: String, stage: Stage?, progress: Float, status: ProjectStatus, now: Long = System.currentTimeMillis())

    @Query("UPDATE projects SET stageProgress = :progress WHERE id = :id")
    suspend fun setProgress(id: String, progress: Float)

    @Query("UPDATE projects SET status = :status, errorMessage = :error, updatedAt = :now WHERE id = :id")
    suspend fun setStatus(id: String, status: ProjectStatus, error: String?, now: Long = System.currentTimeMillis())

    @Query("UPDATE projects SET exportProgress = :progress WHERE id = :id")
    suspend fun setExportProgress(id: String, progress: Float)

    @Insert
    suspend fun log(h: HistoryEntity)

    @Query("SELECT * FROM history WHERE projectId = :id ORDER BY time DESC LIMIT 200")
    fun history(id: String): Flow<List<HistoryEntity>>

    @Query("DELETE FROM history WHERE projectId = :id")
    suspend fun deleteHistory(id: String)
}

class Converters {
    @androidx.room.TypeConverter fun statusTo(s: ProjectStatus?) = s?.name
    @androidx.room.TypeConverter fun statusFrom(s: String?) = s?.let { ProjectStatus.valueOf(it) }
    @androidx.room.TypeConverter fun stageTo(s: Stage?) = s?.name
    @androidx.room.TypeConverter fun stageFrom(s: String?) = s?.let { runCatching { Stage.valueOf(it) }.getOrNull() }
}

@Database(entities = [ProjectEntity::class, HistoryEntity::class], version = 1, exportSchema = false)
@androidx.room.TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun projects(): ProjectDao

    companion object {
        @Volatile private var instance: AppDatabase? = null
        fun get(ctx: Context): AppDatabase = instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(ctx.applicationContext, AppDatabase::class.java, "cutwise.db").build().also { instance = it }
        }
    }
}

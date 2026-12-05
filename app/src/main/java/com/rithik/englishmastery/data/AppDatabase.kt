package com.rithik.englishmastery.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Upsert
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    // ---- attempts & evidence
    @Insert suspend fun insertAttempt(a: AttemptEntity): Long
    @Query("SELECT * FROM attempts ORDER BY createdAt DESC LIMIT :limit") suspend fun recentAttempts(limit: Int): List<AttemptEntity>
    @Query("SELECT exerciseId, MAX(createdAt) AS createdAt FROM attempts GROUP BY exerciseId") suspend fun lastSeen(): List<LastSeen>
    @Query("SELECT COUNT(*) FROM attempts") fun attemptCount(): Flow<Int>
    @Insert suspend fun insertEvidence(e: EvidenceEntity)
    @Query("SELECT * FROM evidence") suspend fun allEvidence(): List<EvidenceEntity>
    @Query("SELECT * FROM evidence") fun evidenceFlow(): Flow<List<EvidenceEntity>>

    // ---- mistakes
    @Query("SELECT * FROM mistakes WHERE signature = :sig LIMIT 1") suspend fun mistakeBySignature(sig: String): MistakeEntity?
    @Upsert suspend fun upsertMistake(m: MistakeEntity): Long
    @Query("SELECT * FROM mistakes ORDER BY lastSeen DESC") fun mistakes(): Flow<List<MistakeEntity>>
    @Query("SELECT * FROM mistakes WHERE id = :id") suspend fun mistake(id: Long): MistakeEntity?
    @Query("SELECT * FROM mistakes WHERE id = :id") fun mistakeFlow(id: Long): Flow<MistakeEntity?>
    @Query("DELETE FROM mistakes WHERE id = :id") suspend fun deleteMistake(id: Long)
    @Query("DELETE FROM mistakes") suspend fun deleteAllMistakes()
    @Query("SELECT * FROM mistakes WHERE category = :category ORDER BY count DESC, lastSeen DESC") suspend fun mistakesIn(category: String): List<MistakeEntity>

    // ---- revision
    @Query("SELECT * FROM revision_items WHERE `key` = :key") suspend fun revision(key: String): RevisionEntity?
    @Upsert suspend fun upsertRevision(r: RevisionEntity)
    @Query("SELECT * FROM revision_items") fun revisionsFlow(): Flow<List<RevisionEntity>>
    @Query("SELECT * FROM revision_items") suspend fun revisions(): List<RevisionEntity>
    @Query("DELETE FROM revision_items WHERE `key` = :key") suspend fun deleteRevision(key: String)

    // ---- lessons
    @Query("SELECT * FROM lesson_progress") fun lessonProgress(): Flow<List<LessonProgressEntity>>
    @Query("SELECT * FROM lesson_progress") suspend fun lessonProgressNow(): List<LessonProgressEntity>
    @Query("SELECT * FROM lesson_progress WHERE lessonId = :id") suspend fun lessonProgress(id: String): LessonProgressEntity?
    @Upsert suspend fun upsertLessonProgress(p: LessonProgressEntity)

    // ---- assessments
    @Insert suspend fun insertAssessment(a: AssessmentEntity): Long
    @Query("SELECT * FROM assessments ORDER BY createdAt DESC") fun assessments(): Flow<List<AssessmentEntity>>
    @Query("SELECT * FROM assessments WHERE id = :id") suspend fun assessment(id: Long): AssessmentEntity?

    // ---- skill levels & placement
    @Query("SELECT * FROM skill_levels") fun skillLevels(): Flow<List<SkillLevelEntity>>
    @Query("SELECT * FROM skill_levels") suspend fun skillLevelsNow(): List<SkillLevelEntity>
    @Upsert suspend fun upsertSkillLevel(s: SkillLevelEntity)
    @Insert suspend fun insertPlacement(p: PlacementEntity): Long
    @Query("SELECT * FROM placement_profiles ORDER BY createdAt DESC LIMIT 1") fun latestPlacement(): Flow<PlacementEntity?>

    // ---- study sessions
    @Insert suspend fun insertSession(s: StudySessionEntity)
    @Query("SELECT * FROM study_sessions WHERE epochDay >= :fromDay ORDER BY startedAt") fun sessionsSince(fromDay: Long): Flow<List<StudySessionEntity>>
    @Query("SELECT * FROM study_sessions WHERE epochDay = :day") suspend fun sessionsOn(day: Long): List<StudySessionEntity>
    @Query("SELECT COALESCE(SUM(minutes), 0) FROM study_sessions") fun totalMinutes(): Flow<Double>

    // ---- listening
    @Insert suspend fun insertAudio(a: AudioImportEntity): Long
    @Upsert suspend fun upsertAudio(a: AudioImportEntity)
    @Query("SELECT * FROM audio_imports ORDER BY createdAt DESC") fun audios(): Flow<List<AudioImportEntity>>
    @Query("SELECT * FROM audio_imports WHERE id = :id") fun audio(id: Long): Flow<AudioImportEntity?>
    @Query("DELETE FROM audio_imports WHERE id = :id") suspend fun deleteAudio(id: Long)
    @Insert suspend fun insertQuestion(q: ListeningQuestionEntity): Long
    @Upsert suspend fun upsertQuestion(q: ListeningQuestionEntity)
    @Query("SELECT * FROM listening_questions WHERE audioId = :audioId ORDER BY createdAt") fun questions(audioId: Long): Flow<List<ListeningQuestionEntity>>
    @Query("DELETE FROM listening_questions WHERE id = :id") suspend fun deleteQuestion(id: Long)
    @Query("DELETE FROM listening_questions WHERE audioId = :audioId") suspend fun deleteQuestionsFor(audioId: Long)

    // ---- full snapshots for backup
    @Query("SELECT * FROM attempts") suspend fun allAttempts(): List<AttemptEntity>
    @Query("SELECT * FROM attempts WHERE lessonId = :lessonId") suspend fun lessonAttempts(lessonId: String): List<AttemptEntity>
    @Query("SELECT DISTINCT lessonId, exerciseId FROM attempts WHERE lessonId IS NOT NULL") suspend fun answeredPairs(): List<LessonExercise>
    @Query("SELECT * FROM mistakes") suspend fun allMistakes(): List<MistakeEntity>
    @Query("SELECT * FROM assessments") suspend fun allAssessments(): List<AssessmentEntity>
    @Query("SELECT * FROM placement_profiles") suspend fun allPlacements(): List<PlacementEntity>
    @Query("SELECT * FROM study_sessions") suspend fun allSessions(): List<StudySessionEntity>
    @Query("SELECT * FROM audio_imports") suspend fun allAudios(): List<AudioImportEntity>
    @Query("SELECT * FROM listening_questions") suspend fun allQuestions(): List<ListeningQuestionEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertAttempts(x: List<AttemptEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertEvidenceList(x: List<EvidenceEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertMistakes(x: List<MistakeEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertRevisions(x: List<RevisionEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertLessonProgress(x: List<LessonProgressEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertAssessments(x: List<AssessmentEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertSkillLevels(x: List<SkillLevelEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertPlacements(x: List<PlacementEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertSessions(x: List<StudySessionEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertAudios(x: List<AudioImportEntity>)
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertQuestions(x: List<ListeningQuestionEntity>)

    @Query("DELETE FROM attempts") suspend fun clearAttempts()
    @Query("DELETE FROM evidence") suspend fun clearEvidence()
    @Query("DELETE FROM revision_items") suspend fun clearRevisions()
    @Query("DELETE FROM lesson_progress") suspend fun clearLessonProgress()
    @Query("DELETE FROM assessments") suspend fun clearAssessments()
    @Query("DELETE FROM skill_levels") suspend fun clearSkillLevels()
    @Query("DELETE FROM placement_profiles") suspend fun clearPlacements()
    @Query("DELETE FROM study_sessions") suspend fun clearSessions()
    @Query("DELETE FROM audio_imports") suspend fun clearAudios()
    @Query("DELETE FROM listening_questions") suspend fun clearQuestions()
}

data class LastSeen(val exerciseId: String, val createdAt: Long)
data class LessonExercise(val lessonId: String, val exerciseId: String)

@Database(
    entities = [
        AttemptEntity::class, EvidenceEntity::class, MistakeEntity::class, RevisionEntity::class,
        LessonProgressEntity::class, AssessmentEntity::class, SkillLevelEntity::class, PlacementEntity::class,
        StudySessionEntity::class, AudioImportEntity::class, ListeningQuestionEntity::class,
    ],
    version = 2,
    exportSchema = true,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun dao(): AppDao

    companion object {
        const val NAME = "english_mastery.db"

        /** v2: speaking recordings were removed from the app. Only that table is dropped; all other data is kept. */
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("DROP TABLE IF EXISTS `recordings`")
            }
        }

        fun create(context: Context): AppDatabase =
            Room.databaseBuilder(context, AppDatabase::class.java, NAME).addMigrations(MIGRATION_1_2).build()
    }
}

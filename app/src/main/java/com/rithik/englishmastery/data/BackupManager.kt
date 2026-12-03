package com.rithik.englishmastery.data

import android.content.Context
import androidx.room.withTransaction
import com.rithik.englishmastery.BuildConfig
import com.rithik.englishmastery.core.model.MistakeCategory
import com.rithik.englishmastery.core.model.Skill
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.Serializable
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import java.io.File
import java.io.InputStream
import java.io.OutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream

@Serializable
data class BackupManifest(
    val format: String = FORMAT,
    val version: Int = BackupManager.VERSION,
    val appVersion: String,
    val createdAt: Long,
    val counts: Map<String, Int>,
) {
    companion object { const val FORMAT = "english-mastery-backup" }
}

@Serializable
data class BackupData(
    val attempts: List<AttemptEntity>,
    val evidence: List<EvidenceEntity>,
    val mistakes: List<MistakeEntity>,
    val revisions: List<RevisionEntity>,
    val lessons: List<LessonProgressEntity>,
    val assessments: List<AssessmentEntity>,
    val skillLevels: List<SkillLevelEntity>,
    val placements: List<PlacementEntity>,
    val sessions: List<StudySessionEntity>,
    val recordings: List<RecordingEntity>,
    val audios: List<AudioImportEntity>,
    val questions: List<ListeningQuestionEntity>,
    val settings: AppSettings,
)

data class BackupPreview(val file: File, val manifest: BackupManifest, val recordingFiles: Int)

/**
 * Versioned, local-only backup: a ZIP with manifest.json, data.json and the recordings.
 * Restoring never silently overwrites progress: the caller shows a preview, the user confirms,
 * and a safety copy of the current data is written first so the restore can be undone.
 */
class BackupManager(private val context: Context, private val repo: LearningRepository) {
    companion object {
        const val VERSION = 1
        private const val MAX_SAFETY = 3
    }

    private val dao get() = repo.dao
    private val json get() = repo.json

    val safetyDir: File get() = File(context.filesDir, "safety-backups").apply { mkdirs() }

    private suspend fun snapshot() = BackupData(
        dao.allAttempts(), dao.allEvidence(), dao.allMistakes(), dao.revisions(), dao.lessonProgressNow(), dao.allAssessments(),
        dao.skillLevelsNow(), dao.allPlacements(), dao.allSessions(), dao.recordingsNow(), dao.allAudios(), dao.allQuestions(),
        repo.settings.current(),
    )

    private fun counts(d: BackupData) = mapOf(
        "attempts" to d.attempts.size, "mistakes" to d.mistakes.size, "lessons" to d.lessons.count { it.completedAt != null },
        "assessments" to d.assessments.size, "recordings" to d.recordings.size, "audio" to d.audios.size, "sessions" to d.sessions.size,
    )

    suspend fun writeBackup(out: OutputStream) = withContext(Dispatchers.IO) {
        val data = snapshot()
        val manifest = BackupManifest(appVersion = BuildConfig.VERSION_NAME, createdAt = System.currentTimeMillis(), counts = counts(data))
        ZipOutputStream(out.buffered()).use { zip ->
            zip.putNextEntry(ZipEntry("manifest.json")); zip.write(json.encodeToString(manifest).toByteArray()); zip.closeEntry()
            zip.putNextEntry(ZipEntry("data.json")); zip.write(json.encodeToString(data).toByteArray()); zip.closeEntry()
            for (r in data.recordings) {
                val f = repo.recordingFile(r)
                if (!f.exists()) continue
                zip.putNextEntry(ZipEntry("recordings/${f.name}"))
                f.inputStream().use { it.copyTo(zip) }
                zip.closeEntry()
            }
        }
    }

    /** Copy the chosen file to a private temp file and read its manifest. Nothing is changed yet. */
    suspend fun preview(input: InputStream): BackupPreview = withContext(Dispatchers.IO) {
        val tmp = File(context.cacheDir, "restore-pending.zip")
        input.use { i -> tmp.outputStream().use { i.copyTo(it) } }
        var manifest: BackupManifest? = null
        var recordings = 0
        var hasData = false
        ZipInputStream(tmp.inputStream().buffered()).use { zip ->
            var e = zip.nextEntry
            while (e != null) {
                when {
                    e.name == "manifest.json" -> manifest = json.decodeFromString<BackupManifest>(zip.readBytes().decodeToString())
                    e.name == "data.json" -> hasData = true
                    e.name.startsWith("recordings/") -> recordings++
                }
                e = zip.nextEntry
            }
        }
        val m = manifest ?: error("This file is not an English Mastery backup (no manifest).")
        require(m.format == BackupManifest.FORMAT) { "This file is not an English Mastery backup." }
        require(m.version <= VERSION) { "This backup was made by a newer version of the app (format ${m.version}). Please update the app first." }
        require(hasData) { "The backup file is incomplete (no data)." }
        BackupPreview(tmp, m, recordings)
    }

    /** Replace all data with the backup. A safety copy of the current data is saved first. */
    suspend fun restore(preview: BackupPreview): File = withContext(Dispatchers.IO) {
        val safety = File(safetyDir, "safety-${SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(Date())}.zip")
        safety.outputStream().use { writeBackup(it) }
        safetyDir.listFiles()?.sortedByDescending { it.lastModified() }?.drop(MAX_SAFETY)?.forEach { it.delete() }
        restoreFrom(preview.file)
        safety
    }

    /** Restore one of the automatic safety copies. */
    suspend fun restoreSafety(file: File) = withContext(Dispatchers.IO) { restoreFrom(file) }

    fun safetyBackups(): List<File> = safetyDir.listFiles()?.sortedByDescending { it.lastModified() }.orEmpty()

    private suspend fun restoreFrom(zipFile: File) {
        var data: BackupData? = null
        val tmpRecordings = File(context.cacheDir, "restore-recordings").apply { deleteRecursively(); mkdirs() }
        ZipInputStream(zipFile.inputStream().buffered()).use { zip ->
            var e = zip.nextEntry
            while (e != null) {
                when {
                    e.name == "data.json" -> data = json.decodeFromString<BackupData>(zip.readBytes().decodeToString())
                    e.name.startsWith("recordings/") && !e.isDirectory -> {
                        val name = File(e.name).name
                        if (!name.contains("..")) File(tmpRecordings, name).outputStream().use { zip.copyTo(it) }
                    }
                }
                e = zip.nextEntry
            }
        }
        val d = data ?: error("The backup has no data.")
        repo.db.withTransaction {
            dao.clearAttempts(); dao.clearEvidence(); dao.deleteAllMistakes(); dao.clearRevisions(); dao.clearLessonProgress()
            dao.clearAssessments(); dao.clearSkillLevels(); dao.clearPlacements(); dao.clearSessions(); dao.deleteAllRecordings()
            dao.clearAudios(); dao.clearQuestions()
            dao.insertAttempts(d.attempts); dao.insertEvidenceList(d.evidence); dao.insertMistakes(d.mistakes)
            dao.insertRevisions(d.revisions); dao.insertLessonProgress(d.lessons); dao.insertAssessments(d.assessments)
            dao.insertSkillLevels(d.skillLevels); dao.insertPlacements(d.placements); dao.insertSessions(d.sessions)
            dao.insertRecordings(d.recordings); dao.insertAudios(d.audios); dao.insertQuestions(d.questions)
        }
        repo.recordingsDir.listFiles()?.forEach { it.delete() }
        tmpRecordings.listFiles()?.forEach { it.copyTo(File(repo.recordingsDir, it.name), overwrite = true) }
        tmpRecordings.deleteRecursively()
        repo.settings.replace(d.settings.copy(onboardingDone = true))
    }

    // ---------------------------------------------------------------- exports

    suspend fun exportMistakesCsv(out: OutputStream) = withContext(Dispatchers.IO) {
        fun q(s: String?) = "\"" + (s ?: "").replace("\"", "\"\"") + "\""
        val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        out.bufferedWriter().use { w ->
            w.write("category,original,corrected,mistake,correction,explanation,rule,times,first_seen,last_seen,status\n")
            for (m in dao.allMistakes().sortedByDescending { it.count }) {
                val cat = runCatching { MistakeCategory.valueOf(m.category).title }.getOrDefault(m.category)
                w.write(listOf(q(cat), q(m.original), q(m.corrected), q(m.wrongPart), q(m.rightPart), q(m.explanation),
                    q(repo.data.rule(m.ruleId)?.title), m.count.toString(), fmt.format(Date(m.firstSeen)), fmt.format(Date(m.lastSeen)), m.status).joinToString(",") + "\n")
            }
        }
    }

    suspend fun exportProgressReport(out: OutputStream) = withContext(Dispatchers.IO) {
        val levels = repo.skillLevelsNow()
        val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val sessions = dao.allSessions()
        val lessons = dao.lessonProgressNow().count { it.completedAt != null }
        out.bufferedWriter().use { w ->
            w.write("English Mastery — progress report (${fmt.format(Date())})\n\n")
            w.write("Estimated CEFR stage: ${repo.overall(levels).display}\n")
            w.write("These are educational estimates from the app's own assessments, not official CEFR certification.\n\n")
            w.write("Skill levels\n")
            for (s in Skill.entries) w.write("  ${s.title}: ${levels[s]?.display}\n")
            w.write("\nLessons completed: $lessons of ${repo.data.lessons.size}\n")
            w.write("Total practice time: ${sessions.sumOf { it.minutes }.toInt()} minutes over ${sessions.map { it.epochDay }.toSet().size} days\n")
            w.write("Mistakes recorded: ${dao.allMistakes().size}\n\nAssessments\n")
            for (a in dao.allAssessments().sortedBy { it.createdAt }) {
                w.write("  ${fmt.format(Date(a.createdAt))} ${a.type} ${a.level}: ${(a.overall * 100).toInt()}%" + (a.passed?.let { if (it) " — passed" else " — not yet passed" } ?: "") + "\n")
            }
        }
    }
}

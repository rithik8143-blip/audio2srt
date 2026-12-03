package com.rithik.cutwise.data

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.OutOfQuotaPolicy
import androidx.work.WorkInfo
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.rithik.cutwise.media.MediaInfo
import com.rithik.cutwise.work.AnalysisWorker
import com.rithik.cutwise.work.ExportWorker
import kotlinx.coroutines.flow.Flow
import java.util.UUID

class Repository(private val context: Context, val db: AppDatabase, val settings: AppSettings) {
    val dao = db.projects()
    private val wm get() = WorkManager.getInstance(context)

    fun projects(): Flow<List<ProjectEntity>> = dao.all()
    fun project(id: String): Flow<ProjectEntity?> = dao.observe(id)
    fun history(id: String) = dao.history(id)
    fun store(id: String) = ProjectStore(context, id)

    suspend fun create(uri: Uri, info: MediaInfo): String {
        // Keep read access across reboots without copying the (possibly huge) source file.
        try { context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION) } catch (e: SecurityException) { /* provider may not allow it */ }
        val id = UUID.randomUUID().toString()
        val now = System.currentTimeMillis()
        dao.insert(ProjectEntity(id, info.displayName.substringBeforeLast('.'), uri.toString(), info.durationMs, info.width, info.height, info.rotation,
            info.frameRate, info.hasAudio, info.sizeBytes, info.videoMime, info.audioMime, ProjectStatus.IMPORTED, null, 0f, null, null,
            0, 0, 0, 0, null, null, 0f, now, now))
        log(id, "Imported ${info.displayName} (${info.width}x${info.height}, ${info.durationMs / 1000}s)")
        return id
    }

    suspend fun log(id: String, msg: String, level: String = "info") = dao.log(HistoryEntity(projectId = id, time = System.currentTimeMillis(), level = level, message = msg))

    fun analysisWorkName(id: String) = "analysis-$id"
    fun exportWorkName(id: String) = "export-$id"

    /** Starts (or resumes) analysis. Finished stages are skipped automatically. */
    suspend fun startAnalysis(id: String, redoFrom: RedoFrom = RedoFrom.NOTHING) {
        val s = store(id)
        when (redoFrom) {
            RedoFrom.TRANSCRIPTION -> { s.clearChunks(); s.clearTranscript(); s.clearAnalysis() }
            RedoFrom.DECISIONS -> s.clearAnalysis()
            RedoFrom.NOTHING -> {}
        }
        dao.setStatus(id, ProjectStatus.ANALYSING, null)
        val req = OneTimeWorkRequestBuilder<AnalysisWorker>()
            .setInputData(workDataOf("id" to id))
            .addTag("analysis")
            .build()
        wm.enqueueUniqueWork(analysisWorkName(id), ExistingWorkPolicy.KEEP, req)
    }

    fun cancelAnalysis(id: String) { wm.cancelUniqueWork(analysisWorkName(id)) }

    fun startExport(id: String, settingsJson: String, destination: Uri) {
        val req = OneTimeWorkRequestBuilder<ExportWorker>()
            .setInputData(workDataOf("id" to id, "settings" to settingsJson, "dest" to destination.toString()))
            .addTag("export")
            .build()
        wm.enqueueUniqueWork(exportWorkName(id), ExistingWorkPolicy.REPLACE, req)
    }

    fun cancelExport(id: String) { wm.cancelUniqueWork(exportWorkName(id)) }

    fun workInfo(name: String): Flow<List<WorkInfo>> = wm.getWorkInfosForUniqueWorkFlow(name)

    /** Removes the project's own data. The original video is never touched. */
    suspend fun delete(id: String) {
        cancelAnalysis(id); cancelExport(id)
        val p = dao.get(id)
        store(id).deleteAll()
        dao.deleteHistory(id)
        dao.delete(id)
        val src = p?.sourceUri ?: return
        // Another project may use the same video: only give up access when none does.
        if (dao.countByUri(src) == 0) try {
            context.contentResolver.releasePersistableUriPermission(Uri.parse(src), Intent.FLAG_GRANT_READ_URI_PERMISSION)
        } catch (e: Exception) { }
    }

    /** After the app was killed mid-analysis, mark projects whose work is gone as resumable. */
    suspend fun reconcile(projects: List<ProjectEntity>) {
        for (p in projects) {
            if (p.status != ProjectStatus.ANALYSING && p.status != ProjectStatus.EXPORTING) continue
            val name = if (p.status == ProjectStatus.ANALYSING) analysisWorkName(p.id) else exportWorkName(p.id)
            val infos = try { wm.getWorkInfosForUniqueWork(name).get() } catch (e: Exception) { emptyList() }
            val alive = infos.any { !it.state.isFinished }
            if (!alive) {
                if (p.status == ProjectStatus.ANALYSING) dao.setStatus(p.id, ProjectStatus.CANCELLED, "Analysis was interrupted. Tap Resume to continue where it stopped.")
                else dao.setStatus(p.id, ProjectStatus.READY, "Export was interrupted. Please export again.")
            }
        }
    }

    enum class RedoFrom { NOTHING, DECISIONS, TRANSCRIPTION }
}

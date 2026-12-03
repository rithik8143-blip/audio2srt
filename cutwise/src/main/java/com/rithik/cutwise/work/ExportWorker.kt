package com.rithik.cutwise.work

import android.content.Context
import android.net.Uri
import android.os.StatFs
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.rithik.cutwise.data.ProjectStatus
import com.rithik.cutwise.engine.Edl
import com.rithik.cutwise.media.ExportOptions
import com.rithik.cutwise.media.ExportPlanner
import com.rithik.cutwise.media.Exporter
import com.rithik.cutwise.media.MediaInfo
import com.rithik.cutwise.repo
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import java.io.File

class ExportWorker(ctx: Context, params: WorkerParameters) : CoroutineWorker(ctx, params) {
    private val repo = ctx.repo
    private val dao = repo.dao

    override suspend fun doWork(): Result {
        val id = inputData.getString("id") ?: return Result.failure()
        val dest = Uri.parse(inputData.getString("dest") ?: return Result.failure())
        val opts = ExportOptions.fromJson(inputData.getString("settings"))
        val p = dao.get(id) ?: return Result.failure()
        val store = repo.store(id)
        val tmp = File(applicationContext.cacheDir, "export-$id.mp4")
        val prevStatus = p.status
        return try {
            val edl = store.loadEdl() ?: throw IllegalStateException("No edit decisions yet — analyse the video first.")
            val clips = Edl.keptClips(edl)
            val editedMs = Edl.editedDuration(edl)
            val info = MediaInfo(p.name, p.sizeBytes, p.durationMs, p.width, p.height, p.rotation, p.frameRate, true, p.hasAudio, p.videoMime, p.audioMime, 0, 0)
            val plan = ExportPlanner.plan(info, opts)
            val need = plan.estimatedBytes(editedMs) * 2 + 50_000_000
            val free = StatFs(applicationContext.cacheDir.path).availableBytes
            if (free < need) throw IllegalStateException("Not enough free storage to export: about ${need / 1_000_000} MB needed, ${free / 1_000_000} MB free.")
            dao.update(p.copy(status = ProjectStatus.EXPORTING, exportProgress = 0f, errorMessage = null, exportSettings = opts.toJson(), updatedAt = System.currentTimeMillis()))
            repo.log(id, "Export started: ${plan.width}x${plan.height}, ${plan.videoBitrate / 1000} kbps, ${clips.size} clips")
            try { setForeground(Notify.foreground(applicationContext, 1002, this.id, "Exporting video", "Rendering ${clips.size} clips", 0f)) } catch (e: Exception) { }
            val gain = applicationContext.getSharedPreferences("gain", Context.MODE_PRIVATE).getFloat(id, 0f)
            var lastFg = 0L
            withContext(Dispatchers.Main) {
                Exporter.export(applicationContext, Uri.parse(p.sourceUri), clips, p.durationMs, plan, opts, gain, tmp) { f ->
                    launch(Dispatchers.IO) { dao.setExportProgress(id, f * 0.95f) }
                    val now = System.currentTimeMillis()
                    if (now - lastFg > 2000) {
                        lastFg = now
                        launch { try { setForeground(Notify.foreground(applicationContext, 1002, this@ExportWorker.id, "Exporting video", "${(f * 100).toInt()}%", f)) } catch (e: Exception) { } }
                    }
                }
            }
            withContext(Dispatchers.IO) {
                Exporter.validate(tmp, editedMs)?.let { throw IllegalStateException("Export check failed: $it") }
                applicationContext.contentResolver.openOutputStream(dest, "w").use { os ->
                    requireNotNull(os) { "Cannot write to the chosen location." }
                    tmp.inputStream().use { it.copyTo(os, 1 shl 16) }
                }
            }
            tmp.delete()
            dao.setExportProgress(id, 1f)
            val now = dao.get(id)!!
            dao.update(now.copy(status = ProjectStatus.EXPORTED, exportUri = dest.toString(), errorMessage = null, updatedAt = System.currentTimeMillis()))
            repo.log(id, "Export finished and verified (${editedMs / 1000}s)")
            Notify.done(applicationContext, id.hashCode() + 1, "Export complete", "${p.name} is saved")
            Result.success()
        } catch (e: CancellationException) {
            withContext(NonCancellable) {
                tmp.delete()
                dao.setStatus(id, if (prevStatus == ProjectStatus.EXPORTED) ProjectStatus.EXPORTED else ProjectStatus.READY, "Export cancelled.")
                repo.log(id, "Export cancelled")
            }
            throw e
        } catch (e: Throwable) {
            tmp.delete()
            val msg = e.message ?: e.javaClass.simpleName
            dao.setStatus(id, ProjectStatus.READY, msg)
            repo.log(id, "Export failed: $msg", "error")
            Notify.done(applicationContext, id.hashCode() + 1, "Export failed", msg)
            Result.failure()
        }
    }
}

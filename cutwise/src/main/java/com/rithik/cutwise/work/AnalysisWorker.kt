package com.rithik.cutwise.work

import android.app.ActivityManager
import android.content.Context
import android.net.Uri
import android.os.Build
import android.os.PowerManager
import android.os.StatFs
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.rithik.cutwise.data.ProjectStatus
import com.rithik.cutwise.data.Stage
import com.rithik.cutwise.engine.AudioQualityAnalyzer
import com.rithik.cutwise.engine.AutomaticEditingEngine
import com.rithik.cutwise.engine.BestTakeSelectionEngine
import com.rithik.cutwise.engine.ChunkPlanner
import com.rithik.cutwise.engine.Edl
import com.rithik.cutwise.engine.RetakeDetectionEngine
import com.rithik.cutwise.engine.ReviewNote
import com.rithik.cutwise.engine.Segmenter
import com.rithik.cutwise.engine.VadSegmenter
import com.rithik.cutwise.engine.Word
import com.rithik.cutwise.engine.AnalysisResult
import com.rithik.cutwise.media.AudioExtractor
import com.rithik.cutwise.media.ModelManager
import com.rithik.cutwise.media.NoAudioTrackException
import com.rithik.cutwise.media.PcmReader
import com.rithik.cutwise.media.SpeechPipeline
import com.rithik.cutwise.nativebridge.WhisperNative
import com.rithik.cutwise.repo
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext

/** Only one project runs whisper.cpp at a time (it uses every fast core, and the abort flag is global). */
object NativeLock {
    val mutex = Mutex()
    @Volatile var owner: String? = null
}

class InsufficientStorageException(needMb: Long, freeMb: Long) :
    Exception("Not enough free storage: analysis needs about $needMb MB but only $freeMb MB is free. Free up space and tap Resume.")

/**
 * Runs the analysis pipeline for one project. Every stage stores its result, so if the app is killed
 * or the user cancels, Resume continues from the last finished chunk instead of starting over.
 */
class AnalysisWorker(ctx: Context, params: WorkerParameters) : CoroutineWorker(ctx, params) {
    private val repo = ctx.repo
    private val dao = repo.dao
    private lateinit var projectId: String
    private var lastFg = 0L

    override suspend fun doWork(): Result {
        projectId = inputData.getString("id") ?: return Result.failure()
        val p = dao.get(projectId) ?: return Result.failure()
        // whisper.cpp runs as one blocking native call; when WorkManager stops this worker,
        // raise the native abort flag — but only if it is *this* project that is in native code.
        val watcher = CoroutineScope(Dispatchers.IO).launch {
            while (isActive) {
                if (isStopped && NativeLock.owner == projectId) { WhisperNative.cancel(); break }
                delay(250)
            }
        }
        return try {
            withContext(Dispatchers.Default) { pipeline(Uri.parse(p.sourceUri), p.durationMs, p.name) }
            Result.success()
        } catch (e: CancellationException) {
            withContext(kotlinx.coroutines.NonCancellable) {
                dao.setStatus(projectId, ProjectStatus.CANCELLED, "Analysis cancelled. Finished parts are saved — tap Resume to continue.")
                repo.log(projectId, "Analysis cancelled")
            }
            throw e
        } catch (e: InterruptedException) {
            withContext(kotlinx.coroutines.NonCancellable) {
                dao.setStatus(projectId, ProjectStatus.CANCELLED, "Analysis cancelled. Finished parts are saved — tap Resume to continue.")
            }
            Result.failure()
        } catch (e: OutOfMemoryError) {
            fail("The phone ran out of memory. Close other apps, choose the Battery Saver profile or a smaller speech model, then tap Resume.")
        } catch (e: Throwable) {
            fail(e.message ?: e.javaClass.simpleName)
        } finally {
            watcher.cancel()
        }
    }

    private suspend fun fail(msg: String): Result {
        dao.setStatus(projectId, ProjectStatus.FAILED, msg)
        repo.log(projectId, "Failed: $msg", "error")
        Notify.done(applicationContext, projectId.hashCode(), "Analysis stopped", msg)
        return Result.failure()
    }

    private suspend fun stage(s: Stage, progress: Float = 0f) {
        dao.setStage(projectId, s, progress, ProjectStatus.ANALYSING)
        foreground(s.label, progress)
        repo.log(projectId, s.label)
    }

    private suspend fun progress(s: Stage, p: Float) {
        dao.setProgress(projectId, p)
        val now = System.currentTimeMillis()
        if (now - lastFg > 1500) { lastFg = now; foreground(s.label, p) }
    }

    private suspend fun foreground(text: String, p: Float?) {
        try { setForeground(Notify.foreground(applicationContext, 1001, id, "Analysing video", text, p)) } catch (e: Exception) {
            // Starting a foreground service from the background can be refused (Android 12+); keep working.
        }
    }

    private suspend fun pipeline(source: Uri, durationMs: Long, name: String) {
        val ctx = applicationContext
        val store = repo.store(projectId)
        val settings = repo.settings.current

        // ---- 1. audio ----
        val needAudio = store.loadTranscript() == null || store.loadSpeech() == null || !store.envelope.exists()
        if (needAudio && !store.audioComplete) {
            stage(Stage.EXTRACTING_AUDIO)
            val needMb = durationMs / 1000 * 32_000 / 1_000_000 + 80
            val freeMb = StatFs(ctx.filesDir.path).availableBytes / 1_000_000
            if (freeMb < needMb) throw InsufficientStorageException(needMb, freeMb)
            store.clearAudio()
            try {
                val stats = AudioExtractor.extract(ctx, source, store.pcm, store.envelope, { f -> runBlocking { progress(Stage.EXTRACTING_AUDIO, f) } }, { isStopped })
                store.audioComplete = true
                repo.log(projectId, "Audio extracted: ${stats.samples / AudioExtractor.RATE}s, peak ${"%.2f".format(stats.peak)}")
                ctx.getSharedPreferences("peaks", Context.MODE_PRIVATE).edit().putFloat(projectId, stats.peak).apply()
            } catch (e: NoAudioTrackException) {
                store.clearAudio(); throw e
            } catch (e: SecurityException) {
                throw IllegalStateException("CUTWISE lost permission to read the video. Re-import it from the Import screen.")
            }
        }
        currentCoroutineContext().ensureActive()
        val env = AudioExtractor.readEnvelope(store.envelope)

        // ---- 2. speech segments (Silero VAD) ----
        var speech = store.loadSpeech()
        if (speech == null) {
            stage(Stage.DETECTING_SPEECH)
            val vad = try { ModelManager.vadFile(ctx) } catch (e: Exception) { null }
            speech = SpeechPipeline.detectSpeech(vad, store.pcm, 2, { f -> runBlocking { progress(Stage.DETECTING_SPEECH, f) } }, { isStopped })
            if (speech == null) {
                repo.log(projectId, "Silero VAD unavailable — used energy-based speech detection", "warn")
                speech = VadSegmenter.fromEnvelope(env, durationMs)
            }
            store.saveSpeech(speech)
            repo.log(projectId, "Speech segments: ${speech.size}, ${speech.sumOf { it.endMs - it.startMs } / 1000}s of speech")
        }
        currentCoroutineContext().ensureActive()

        // ---- 3 + 4. speech recognition ----
        var transcript = store.loadTranscript()
        if (transcript == null) {
            stage(Stage.PREPARING_ASR)
            val model = ModelManager.asrFile(ctx, settings.asrModel)
                ?: throw IllegalStateException("No speech model is installed. Import one in Settings → Speech model.")
            checkMemory(model.length())
            var chunks = store.loadChunks()
            if (chunks == null) { chunks = SpeechPipeline.planChunks(speech, env, durationMs); store.saveChunks(chunks) }
            repo.log(projectId, "Model ${model.name}, ${chunks.size} parts, profile ${settings.profile.label}")
            stage(Stage.TRANSCRIBING, 0f)
            val total = chunks.sumOf { it.endMs - it.startMs }.coerceAtLeast(1)
            var done = chunks.filter { store.hasChunk(it.index) }.sumOf { it.endMs - it.startMs }
            // Language: fixed by the user, or detected on the first parts and then locked for consistency.
            val langs = chunks.mapNotNull { store.loadChunk(it.index)?.second }.filter { it.isNotEmpty() && it != "auto" }
            var lang = if (settings.language != "auto") settings.language else langs.groupingBy { it }.eachCount().maxByOrNull { it.value }?.takeIf { langs.size >= 2 }?.key ?: "auto"
            val pending = chunks.filter { !store.hasChunk(it.index) }
            if (pending.isNotEmpty()) NativeLock.mutex.withLock {
                NativeLock.owner = projectId
                WhisperNative.resetCancel()
                try { SpeechPipeline.Transcriber(model, settings.profile).use { asr ->
                    PcmReader(store.pcm).use { pcm ->
                        val detected = ArrayList(langs)
                        for (c in pending) {
                            currentCoroutineContext().ensureActive()
                            coolDown()
                            val prompt = if (settings.transcribeFillers && lang == "en") SpeechPipeline.FILLER_PROMPT else ""
                            val (words, used) = asr.transcribe(pcm, c, lang, prompt) { f ->
                                runBlocking { progress(Stage.TRANSCRIBING, (done + (c.endMs - c.startMs) * f) / total) }
                            }
                            store.saveChunk(c.index, words, used)
                            done += c.endMs - c.startMs
                            progress(Stage.TRANSCRIBING, done.toFloat() / total)
                            if (lang == "auto" && used != "auto") {
                                detected.add(used)
                                if (detected.size >= 2) lang = detected.groupingBy { it }.eachCount().maxByOrNull { it.value }!!.key
                            }
                        }
                    }
                } } finally { NativeLock.owner = null }
            }
            val parts = chunks.mapNotNull { c -> store.loadChunk(c.index)?.let { c to it.first } }
            if (parts.size != chunks.size) throw IllegalStateException("Some transcript parts are missing. Tap Resume to redo them.")
            val words = ChunkPlanner.merge(parts)
            val finalLang = chunks.mapNotNull { store.loadChunk(it.index)?.second }.filter { it != "auto" && it.isNotEmpty() }
                .groupingBy { it }.eachCount().maxByOrNull { it.value }?.key ?: settings.language
            store.saveAsrTranscript(words, finalLang)
            transcript = words to finalLang
            repo.log(projectId, "Transcribed ${words.size} words (language: $finalLang)")
            // The 16 kHz copy is no longer needed; it can be regenerated if transcription is redone.
            store.dropAudioCache()
        }
        currentCoroutineContext().ensureActive()

        // ---- 5..8. retakes, take comparison, audio quality, edit decisions ----
        val words: List<Word> = transcript.first
        stage(Stage.FINDING_REPEATS)
        val utts = Segmenter.utterances(words)
        val det = RetakeDetectionEngine.detect(words, utts)
        progress(Stage.FINDING_REPEATS, 1f)

        stage(Stage.COMPARING_TAKES)
        val bctx = BestTakeSelectionEngine.Context(words, utts, det.flags, env)
        val groups = BestTakeSelectionEngine.select(bctx, det.groups, det.groupNeedsReview)
        progress(Stage.COMPARING_TAKES, 1f)

        stage(Stage.AUDIO_QUALITY)
        val peak = ctx.getSharedPreferences("peaks", Context.MODE_PRIVATE).getFloat(projectId, 1f)
        val aq = AudioQualityAnalyzer.analyze(env, speech, utts, peak)
        ctx.getSharedPreferences("gain", Context.MODE_PRIVATE).edit().putFloat(projectId, aq.normalizeGainDb).apply()
        repo.log(projectId, "Speech level ${"%.1f".format(aq.speechLevelDb)} dBFS, noise floor ${"%.1f".format(aq.noiseFloorDb)} dBFS, clipped frames ${aq.clippedFrames}")
        progress(Stage.AUDIO_QUALITY, 1f)

        stage(Stage.EDIT_DECISIONS)
        val flagNotes = det.flags.filter { !it.autoRemove }.map { ReviewNote(words[it.wordStart].startMs, words[it.wordEnd - 1].endMs, it.note) }
        val analysis = AnalysisResult(utts, det.flags, groups, (det.notes + flagNotes + aq.notes).sortedBy { it.startMs })
        val edl = AutomaticEditingEngine.generate(words, analysis, env, speech, durationMs, settings.editSettings())
        check(Edl.isValidPartition(edl, durationMs)) { "Internal error: edit decisions do not cover the video." }
        store.saveAnalysis(analysis)
        store.saveAutoEdl(edl)
        store.saveEdl(edl)
        progress(Stage.EDIT_DECISIONS, 1f)

        val p = dao.get(projectId)!!
        dao.update(p.copy(status = ProjectStatus.READY, stage = Stage.DONE, stageProgress = 1f, errorMessage = null, language = transcript.second,
            editedDurationMs = Edl.editedDuration(edl), wordCount = words.size, retakeGroups = groups.size,
            reviewCount = edl.count { it.needsReview } + groups.count { it.needsReview }, updatedAt = System.currentTimeMillis()))
        repo.log(projectId, "Analysis complete: ${groups.size} retake groups, ${edl.count { !it.keep }} cuts")
        Notify.done(ctx, projectId.hashCode(), "Analysis complete", "$name is ready to review")
    }

    private fun checkMemory(modelBytes: Long) {
        val am = applicationContext.getSystemService(ActivityManager::class.java)
        val mi = ActivityManager.MemoryInfo().also { am.getMemoryInfo(it) }
        // whisper.cpp needs roughly the model size plus ~150 MB of working buffers.
        val need = modelBytes + 150L * 1024 * 1024
        if (mi.availMem < need) runBlocking {
            repo.log(projectId, "Low memory: ${mi.availMem / 1_048_576} MB free, model needs ~${need / 1_048_576} MB", "warn")
        }
    }

    /** Pauses between chunks while the phone is overheating. */
    private suspend fun coolDown() {
        if (Build.VERSION.SDK_INT < 29) return
        val pm = applicationContext.getSystemService(PowerManager::class.java)
        var logged = false
        while (pm.currentThermalStatus >= PowerManager.THERMAL_STATUS_SEVERE) {
            if (!logged) { repo.log(projectId, "Phone is hot — pausing until it cools down", "warn"); logged = true }
            foreground("Paused: phone is too hot", null)
            delay(15_000)
        }
    }
}

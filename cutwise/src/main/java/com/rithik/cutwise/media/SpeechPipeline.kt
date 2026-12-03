package com.rithik.cutwise.media

import com.rithik.cutwise.data.ProcessingProfile
import com.rithik.cutwise.data.ProjectStore
import com.rithik.cutwise.engine.Chunk
import com.rithik.cutwise.engine.ChunkPlanner
import com.rithik.cutwise.engine.Envelope
import com.rithik.cutwise.engine.SpeechSegment
import com.rithik.cutwise.engine.VadSegmenter
import com.rithik.cutwise.engine.Word
import com.rithik.cutwise.nativebridge.AsrListener
import com.rithik.cutwise.nativebridge.WhisperNative
import java.io.File

class ModelLoadException(msg: String) : Exception(msg)

/** Silero VAD and Whisper over the on-disk 16 kHz audio, one bounded chunk at a time. */
object SpeechPipeline {
    private const val VAD_CHUNK_MS = 60_000L

    /** Silero VAD over the whole recording in 60 s pieces. Returns null if the VAD model is unavailable. */
    fun detectSpeech(vadModel: File?, pcm: File, durationMs: Long, threads: Int, onProgress: (Float) -> Unit, isCancelled: () -> Boolean): List<SpeechSegment>? {
        if (vadModel == null) return null
        val ctx = WhisperNative.vadInit(vadModel.path, threads)
        if (ctx == 0L) return null
        try {
            val all = ArrayList<SpeechSegment>()
            PcmReader(pcm).use { r ->
                val total = r.durationMs
                var t = 0L
                while (t < total) {
                    if (isCancelled()) throw InterruptedException("Cancelled")
                    val end = minOf(total, t + VAD_CHUNK_MS)
                    val audio = r.read(t, end)
                    if (audio.size >= 512) {
                        val probs = WhisperNative.vadDetect(ctx, audio) ?: return null
                        val frameMs = audio.size * 1000.0 / AudioExtractor.RATE / probs.size
                        for (s in VadSegmenter.segments(probs, frameMs, end - t)) {
                            val g = SpeechSegment(s.startMs + t, s.endMs + t)
                            // Join segments split by the piece boundary.
                            if (all.isNotEmpty() && g.startMs - all.last().endMs < 200) all[all.size - 1] = SpeechSegment(all.last().startMs, g.endMs)
                            else all.add(g)
                        }
                    }
                    t = end
                    onProgress(t.toFloat() / total)
                }
            }
            return all
        } finally {
            WhisperNative.vadFree(ctx)
        }
    }

    fun threadsFor(profile: ProcessingProfile) = when (profile) {
        ProcessingProfile.BATTERY_SAVER -> 2
        else -> WhisperNative.bigCores()
    }

    class Transcriber(model: File, private val profile: ProcessingProfile) : AutoCloseable {
        private val ctx = WhisperNative.initContext(model.path)
        val multilingual: Boolean

        init {
            if (ctx == 0L) throw ModelLoadException("The speech model \"${model.name}\" could not be loaded. It may be damaged — re-import it in Settings.")
            multilingual = WhisperNative.isMultilingual(ctx)
        }

        /** Transcribes one chunk; returns words on the global timeline and the language used. */
        fun transcribe(pcm: PcmReader, c: Chunk, language: String, prompt: String, onChunkProgress: (Float) -> Unit): Pair<List<Word>, String> {
            val audio = pcm.read(c.startMs, c.endMs)
            if (audio.size < AudioExtractor.RATE / 4) return emptyList<Word>() to language
            val lang = if (!multilingual) "en" else language
            val words = ArrayList<Word>()
            val rc = WhisperNative.transcribe(ctx, threadsFor(profile), audio, lang, profile == ProcessingProfile.MAX_QUALITY, prompt, object : AsrListener {
                override fun onProgress(progress: Int) = onChunkProgress(progress / 100f)
                override fun onWord(t0: Long, t1: Long, pMean: Float, pMin: Float, text: ByteArray) {
                    val s = String(text, Charsets.UTF_8).trim()
                    if (s.isEmpty() || isNonSpeech(s)) return
                    val a = c.startMs + t0 * 10
                    val b = (c.startMs + t1 * 10).coerceAtLeast(a + 10)
                    // Whisper glues leading punctuation-only tokens to words; merge them backwards.
                    if (s.all { !it.isLetterOrDigit() } && words.isNotEmpty()) {
                        val last = words.removeAt(words.size - 1)
                        words.add(last.copy(text = last.text + s))
                        return
                    }
                    words.add(Word(s, a.coerceAtMost(c.endMs), b.coerceAtMost(c.endMs), pMean, pMin))
                }
            })
            if (rc == -100) throw InterruptedException("Cancelled")
            if (rc != 0) throw IllegalStateException("Speech recognition failed on part ${c.index + 1} (code $rc).")
            val detected = if (lang == "auto") WhisperNative.detectedLanguage(ctx).ifEmpty { "auto" } else lang
            return words to detected
        }

        override fun close() = WhisperNative.freeContext(ctx)
    }

    /** "[Music]", "(applause)", "♪", "*sigh*" — sound descriptions, not speech. */
    fun isNonSpeech(s: String): Boolean {
        val t = s.trim()
        return (t.startsWith("[") && t.endsWith("]")) || (t.startsWith("(") && t.endsWith(")")) ||
            (t.startsWith("*") && t.endsWith("*") && t.length > 1) || t.contains('♪') || t.contains('♫')
    }

    fun planChunks(store: ProjectStore, speech: List<SpeechSegment>, env: Envelope, durationMs: Long): List<Chunk> =
        if (speech.isEmpty()) emptyList() else ChunkPlanner.plan(speech, durationMs, env)

    /** Prompt that makes Whisper write out "um"/"uh" instead of silently dropping them (English only). */
    const val FILLER_PROMPT = "Um, so, uh, I- I mean, let me, uh, start again. Okay."
}

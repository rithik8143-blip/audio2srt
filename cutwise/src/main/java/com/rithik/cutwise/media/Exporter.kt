package com.rithik.cutwise.media

import android.content.Context
import android.media.MediaExtractor
import android.media.MediaFormat
import android.media.MediaMetadataRetriever
import android.net.Uri
import android.os.Handler
import android.os.Looper
import androidx.annotation.OptIn
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.MimeTypes
import androidx.media3.common.audio.AudioProcessor
import androidx.media3.common.audio.BaseAudioProcessor
import androidx.media3.common.util.UnstableApi
import androidx.media3.effect.Presentation
import androidx.media3.transformer.Composition
import androidx.media3.transformer.DefaultEncoderFactory
import androidx.media3.transformer.EditedMediaItem
import androidx.media3.transformer.EditedMediaItemSequence
import androidx.media3.transformer.Effects
import androidx.media3.transformer.ExportException
import androidx.media3.transformer.ExportResult
import androidx.media3.transformer.ProgressHolder
import androidx.media3.transformer.Transformer
import androidx.media3.transformer.VideoEncoderSettings
import com.rithik.cutwise.engine.Clip
import kotlinx.coroutines.suspendCancellableCoroutine
import org.json.JSONObject
import java.io.File
import java.nio.ByteBuffer
import java.nio.ByteOrder
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.tanh

enum class ExportResolution(val label: String, val shortSide: Int) { P720("720p", 720), P1080("1080p", 1080), ORIGINAL("Original", 0) }
enum class ExportQuality(val label: String, val bitsPerPixel: Float) { HIGH("High", 0.12f), STANDARD("Standard", 0.08f), SMALL("Small file", 0.05f) }

data class ExportOptions(
    val resolution: ExportResolution = ExportResolution.ORIGINAL,
    val quality: ExportQuality = ExportQuality.HIGH,
    val normalizeLoudness: Boolean = true,
    val fadeMs: Int = 12,
) {
    fun toJson(): String = JSONObject().put("res", resolution.name).put("q", quality.name).put("norm", normalizeLoudness).put("fade", fadeMs).toString()

    companion object {
        fun fromJson(s: String?): ExportOptions = try {
            val o = JSONObject(s ?: "{}")
            ExportOptions(ExportResolution.valueOf(o.optString("res", "ORIGINAL")), ExportQuality.valueOf(o.optString("q", "HIGH")), o.optBoolean("norm", true), o.optInt("fade", 12))
        } catch (e: Exception) { ExportOptions() }
    }
}

data class OutputPlan(val width: Int, val height: Int, val fps: Float, val videoBitrate: Int, val scaleToHeight: Int?) {
    fun estimatedBytes(durationMs: Long) = ((videoBitrate + 128_000L) * durationMs / 8000)
}

object ExportPlanner {
    /** Output size in display orientation. Never upscales. */
    fun plan(info: MediaInfo, o: ExportOptions): OutputPlan {
        val dw = info.displayWidth.coerceAtLeast(2); val dh = info.displayHeight.coerceAtLeast(2)
        val short = minOf(dw, dh)
        val target = if (o.resolution.shortSide == 0 || o.resolution.shortSide >= short) short else o.resolution.shortSide
        val scale = target.toFloat() / short
        val w = even(dw * scale); val h = even(dh * scale)
        val fps = if (info.frameRate > 1) info.frameRate else 30f
        val br = (w.toLong() * h * fps * o.quality.bitsPerPixel).toLong().coerceIn(1_000_000, 40_000_000).toInt()
        return OutputPlan(w, h, fps, br, if (target < short) h else null)
    }

    private fun even(v: Float) = (v.roundToInt() / 2) * 2
}

/** Static gain + soft limiter + short fades at the clip edges, so cuts never click. */
@OptIn(UnstableApi::class)
class CutAudioProcessor(private val gainDb: Float, private val fadeInMs: Int, private val fadeOutMs: Int, private val durationMs: Long) : BaseAudioProcessor() {
    private val gain = 10f.pow(gainDb / 20f)
    private var frame = 0L
    private var totalFrames = 0L
    private var fadeIn = 0L
    private var fadeOut = 0L
    private var channels = 1
    private var float = false

    override fun onConfigure(inputAudioFormat: AudioProcessor.AudioFormat): AudioProcessor.AudioFormat {
        if (inputAudioFormat.encoding != C.ENCODING_PCM_16BIT && inputAudioFormat.encoding != C.ENCODING_PCM_FLOAT) {
            throw AudioProcessor.UnhandledAudioFormatException(inputAudioFormat)
        }
        channels = inputAudioFormat.channelCount
        float = inputAudioFormat.encoding == C.ENCODING_PCM_FLOAT
        val sr = inputAudioFormat.sampleRate
        totalFrames = durationMs * sr / 1000
        fadeIn = fadeInMs.toLong() * sr / 1000
        fadeOut = fadeOutMs.toLong() * sr / 1000
        return inputAudioFormat
    }

    private fun envelope(f: Long): Float {
        var g = gain
        if (fadeIn > 0 && f < fadeIn) g *= f.toFloat() / fadeIn
        val left = totalFrames - f
        if (fadeOut > 0 && left < fadeOut) g *= (left.coerceAtLeast(0)).toFloat() / fadeOut
        return g
    }

    private fun limit(x: Float): Float {
        // Transparent below -1 dBFS; above it, a soft knee instead of hard clipping.
        val t = 0.89f
        val a = kotlin.math.abs(x)
        if (a <= t) return x
        val y = t + (1f - t) * tanh(((a - t) / (1f - t)).toDouble()).toFloat()
        return if (x < 0) -y else y
    }

    override fun queueInput(inputBuffer: ByteBuffer) {
        val size = inputBuffer.remaining()
        if (size == 0) return
        inputBuffer.order(ByteOrder.nativeOrder())
        val out = replaceOutputBuffer(size)
        if (float) {
            while (inputBuffer.remaining() >= 4 * channels) {
                val g = envelope(frame)
                for (c in 0 until channels) out.putFloat(limit(inputBuffer.float * g))
                frame++
            }
        } else {
            while (inputBuffer.remaining() >= 2 * channels) {
                val g = envelope(frame)
                for (c in 0 until channels) {
                    val v = limit(inputBuffer.short / 32768f * g)
                    out.putShort((v * 32767f).toInt().coerceIn(-32768, 32767).toShort())
                }
                frame++
            }
        }
        // Drop any trailing partial frame bytes.
        inputBuffer.position(inputBuffer.limit())
        out.flip()
    }

    override fun onFlush() { frame = 0 }
    override fun onReset() { frame = 0 }
}

class ExportFailedException(msg: String) : Exception(msg)

@OptIn(UnstableApi::class)
object Exporter {

    /**
     * Renders the kept clips, in original order, into one H.264/AAC MP4 with Media3 Transformer.
     * Must be called from the main thread's coroutine context (Transformer needs a Looper).
     */
    suspend fun export(
        context: Context,
        source: Uri,
        clips: List<Clip>,
        sourceDurationMs: Long,
        plan: OutputPlan,
        opts: ExportOptions,
        gainDb: Float,
        out: File,
        onProgress: (Float) -> Unit,
    ): Unit = suspendCancellableCoroutine { cont ->
        if (clips.isEmpty()) { cont.resumeWithException(ExportFailedException("Every part of the video is marked as removed. Restore something first.")); return@suspendCancellableCoroutine }
        out.delete()
        val videoEffects = plan.scaleToHeight?.let { listOf(Presentation.createForHeight(it)) } ?: emptyList()
        val items = clips.map { c ->
            val mi = MediaItem.Builder().setUri(source)
                .setClippingConfiguration(MediaItem.ClippingConfiguration.Builder().setStartPositionMs(c.startMs).setEndPositionMs(c.endMs).build())
                .build()
            val fadeIn = if (c.startMs > 0) opts.fadeMs else 0
            val fadeOut = if (c.endMs < sourceDurationMs) opts.fadeMs else 0
            val audio = CutAudioProcessor(if (opts.normalizeLoudness) gainDb else 0f, fadeIn, fadeOut, c.durationMs)
            EditedMediaItem.Builder(mi).setEffects(Effects(listOf<AudioProcessor>(audio), videoEffects)).build()
        }
        val composition = Composition.Builder(listOf(EditedMediaItemSequence(items)))
            .setHdrMode(Composition.HDR_MODE_TONE_MAP_HDR_TO_SDR_USING_OPEN_GL)
            .build()
        val encoders = DefaultEncoderFactory.Builder(context.applicationContext)
            .setRequestedVideoEncoderSettings(VideoEncoderSettings.Builder().setBitrate(plan.videoBitrate).build())
            .setEnableFallback(true)
            .build()
        val handler = Handler(Looper.getMainLooper())
        val holder = ProgressHolder()
        lateinit var transformer: Transformer
        val poll = object : Runnable {
            override fun run() {
                if (transformer.getProgress(holder) == Transformer.PROGRESS_STATE_AVAILABLE) onProgress(holder.progress / 100f)
                if (cont.isActive) handler.postDelayed(this, 500)
            }
        }
        transformer = Transformer.Builder(context.applicationContext)
            .setVideoMimeType(MimeTypes.VIDEO_H264)
            .setAudioMimeType(MimeTypes.AUDIO_AAC)
            .setEncoderFactory(encoders)
            .addListener(object : Transformer.Listener {
                override fun onCompleted(composition: Composition, exportResult: ExportResult) {
                    handler.removeCallbacks(poll)
                    onProgress(1f)
                    if (cont.isActive) cont.resume(Unit)
                }

                override fun onError(composition: Composition, exportResult: ExportResult, exportException: ExportException) {
                    handler.removeCallbacks(poll)
                    out.delete()
                    if (cont.isActive) cont.resumeWithException(ExportFailedException(describe(exportException)))
                }
            })
            .build()
        cont.invokeOnCancellation {
            handler.post { try { transformer.cancel() } catch (e: Exception) { }; handler.removeCallbacks(poll); out.delete() }
        }
        transformer.start(composition, out.path)
        handler.post(poll)
    }

    private fun describe(e: ExportException): String = when (e.errorCode) {
        ExportException.ERROR_CODE_DECODER_INIT_FAILED, ExportException.ERROR_CODE_DECODING_FORMAT_UNSUPPORTED ->
            "This phone can't decode the video format. Try exporting at 720p."
        ExportException.ERROR_CODE_ENCODER_INIT_FAILED, ExportException.ERROR_CODE_ENCODING_FORMAT_UNSUPPORTED ->
            "This phone's H.264 encoder rejected these settings. Try a lower resolution or the Standard quality."
        ExportException.ERROR_CODE_IO_FILE_NOT_FOUND, ExportException.ERROR_CODE_IO_NO_PERMISSION ->
            "The original video can no longer be read. It may have been moved or deleted."
        ExportException.ERROR_CODE_MUXING_FAILED -> "Writing the MP4 failed. Check that there is enough free storage."
        else -> "Export failed: ${e.errorCodeName}${e.message?.let { " — $it" } ?: ""}"
    }

    /** Checks the rendered file before it is handed to the user. */
    fun validate(file: File, expectedMs: Long): String? {
        if (!file.exists() || file.length() < 1024) return "The exported file is empty."
        var video = false; var audio = false
        val ex = MediaExtractor()
        try {
            ex.setDataSource(file.path)
            for (i in 0 until ex.trackCount) {
                val m = ex.getTrackFormat(i).getString(MediaFormat.KEY_MIME) ?: continue
                if (m.startsWith("video/")) video = true
                if (m.startsWith("audio/")) audio = true
            }
        } catch (e: Exception) {
            return "The exported file can't be read back."
        } finally { ex.release() }
        if (!video) return "The exported file has no video track."
        if (!audio) return "The exported file has no audio track."
        val r = MediaMetadataRetriever()
        try {
            r.setDataSource(file.path)
            val d = r.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)?.toLongOrNull() ?: return "The exported file has no duration."
            val tol = maxOf(1500L, expectedMs / 50)
            if (kotlin.math.abs(d - expectedMs) > tol) return "Exported length ${d / 1000}s does not match the edit (${expectedMs / 1000}s)."
        } catch (e: Exception) {
            return "The exported file can't be read back."
        } finally { try { r.release() } catch (ignored: Exception) {} }
        return null
    }
}

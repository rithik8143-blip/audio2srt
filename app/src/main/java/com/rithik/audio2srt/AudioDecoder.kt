package com.rithik.audio2srt

import android.content.Context
import android.media.AudioFormat
import android.media.MediaCodec
import android.media.MediaExtractor
import android.media.MediaFormat
import android.net.Uri
import java.nio.ByteOrder
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/** Decodes any audio/video file Android can read into 16 kHz mono float PCM (what Whisper needs). */
object AudioDecoder {
    private const val TARGET = 16000

    class GrowFloat(initial: Int = 1 shl 20) {
        var data = FloatArray(initial)
        var size = 0
        fun add(v: Float) {
            if (size == data.size) data = data.copyOf(data.size * 2)
            data[size++] = v
        }
        fun toArray(): FloatArray = data.copyOf(size)
    }

    /** Streaming low-pass (biquad) + linear-interpolation resampler. */
    private class Resampler(private val srcRate: Int, private val out: GrowFloat) {
        private val step = srcRate.toDouble() / TARGET
        private var nextOut = 0.0
        private var index = 0L
        private var prev = 0f
        private val filter = srcRate > TARGET
        private var b0 = 0.0; private var b1 = 0.0; private var b2 = 0.0
        private var a1 = 0.0; private var a2 = 0.0
        private var x1 = 0.0; private var x2 = 0.0; private var y1 = 0.0; private var y2 = 0.0

        init {
            if (filter) {
                val fc = 7200.0
                val w0 = 2 * PI * fc / srcRate
                val alpha = sin(w0) / (2 * 0.7071)
                val cw = cos(w0)
                val a0 = 1 + alpha
                b0 = (1 - cw) / 2 / a0; b1 = (1 - cw) / a0; b2 = (1 - cw) / 2 / a0
                a1 = -2 * cw / a0; a2 = (1 - alpha) / a0
            }
        }

        fun push(sample: Float) {
            var x = sample.toDouble()
            if (filter) {
                val y = b0 * x + b1 * x1 + b2 * x2 - a1 * y1 - a2 * y2
                x2 = x1; x1 = x; y2 = y1; y1 = y
                x = y
            }
            val cur = x.toFloat()
            if (srcRate == TARGET) {
                out.add(cur)
            } else {
                while (nextOut <= index) {
                    val frac = (nextOut - (index - 1)).toFloat()
                    out.add(prev + (cur - prev) * frac)
                    nextOut += step
                }
            }
            prev = cur
            index++
        }
    }

    fun decode(context: Context, uri: Uri, onProgress: (Int) -> Unit, isCancelled: () -> Boolean): FloatArray {
        val extractor = MediaExtractor()
        context.contentResolver.openFileDescriptor(uri, "r").use { pfd ->
            requireNotNull(pfd) { "Cannot open file" }
            extractor.setDataSource(pfd.fileDescriptor)
        }
        var track = -1
        var format: MediaFormat? = null
        for (i in 0 until extractor.trackCount) {
            val f = extractor.getTrackFormat(i)
            if (f.getString(MediaFormat.KEY_MIME)?.startsWith("audio/") == true) {
                track = i; format = f; break
            }
        }
        if (track < 0 || format == null) {
            extractor.release()
            throw IllegalArgumentException("No audio track found in this file")
        }
        extractor.selectTrack(track)
        val mime = format.getString(MediaFormat.KEY_MIME)!!
        val durationUs = if (format.containsKey(MediaFormat.KEY_DURATION)) format.getLong(MediaFormat.KEY_DURATION) else 0L

        val codec = MediaCodec.createDecoderByType(mime)
        codec.configure(format, null, null, 0)
        codec.start()

        var channels = format.getInteger(MediaFormat.KEY_CHANNEL_COUNT)
        var rate = format.getInteger(MediaFormat.KEY_SAMPLE_RATE)
        var pcmFloat = false
        val out = GrowFloat(((durationUs / 1_000_000L + 5) * TARGET).toInt().coerceIn(1 shl 16, 1 shl 27))
        var resampler = Resampler(rate, out)

        val info = MediaCodec.BufferInfo()
        var inputDone = false
        var outputDone = false
        var lastPct = -1
        try {
            while (!outputDone) {
                if (isCancelled()) throw InterruptedException("Cancelled")
                if (!inputDone) {
                    val inIdx = codec.dequeueInputBuffer(10_000)
                    if (inIdx >= 0) {
                        val buf = codec.getInputBuffer(inIdx)!!
                        val n = extractor.readSampleData(buf, 0)
                        if (n < 0) {
                            codec.queueInputBuffer(inIdx, 0, 0, 0, MediaCodec.BUFFER_FLAG_END_OF_STREAM)
                            inputDone = true
                        } else {
                            val t = extractor.sampleTime
                            codec.queueInputBuffer(inIdx, 0, n, t, 0)
                            extractor.advance()
                            if (durationUs > 0) {
                                val pct = (t * 100 / durationUs).toInt().coerceIn(0, 100)
                                if (pct != lastPct) { lastPct = pct; onProgress(pct) }
                            }
                        }
                    }
                }
                val outIdx = codec.dequeueOutputBuffer(info, 10_000)
                if (outIdx == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED) {
                    val of = codec.outputFormat
                    channels = of.getInteger(MediaFormat.KEY_CHANNEL_COUNT)
                    val newRate = of.getInteger(MediaFormat.KEY_SAMPLE_RATE)
                    if (newRate != rate) { rate = newRate; resampler = Resampler(rate, out) }
                    pcmFloat = of.containsKey(MediaFormat.KEY_PCM_ENCODING) &&
                        of.getInteger(MediaFormat.KEY_PCM_ENCODING) == AudioFormat.ENCODING_PCM_FLOAT
                } else if (outIdx >= 0) {
                    val buf = codec.getOutputBuffer(outIdx)!!
                    buf.position(info.offset)
                    buf.limit(info.offset + info.size)
                    buf.order(ByteOrder.nativeOrder())
                    if (pcmFloat) {
                        val fb = buf.asFloatBuffer()
                        val frames = fb.remaining() / channels
                        for (f in 0 until frames) {
                            var s = 0f
                            for (c in 0 until channels) s += fb.get()
                            resampler.push(s / channels)
                        }
                    } else {
                        val sb = buf.asShortBuffer()
                        val frames = sb.remaining() / channels
                        for (f in 0 until frames) {
                            var s = 0f
                            for (c in 0 until channels) s += sb.get() / 32768f
                            resampler.push(s / channels)
                        }
                    }
                    codec.releaseOutputBuffer(outIdx, false)
                    if (info.flags and MediaCodec.BUFFER_FLAG_END_OF_STREAM != 0) outputDone = true
                }
            }
        } finally {
            try { codec.stop() } catch (ignored: Exception) {}
            codec.release()
            extractor.release()
        }
        return out.toArray()
    }
}

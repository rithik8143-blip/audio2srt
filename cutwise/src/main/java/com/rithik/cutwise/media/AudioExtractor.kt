package com.rithik.cutwise.media

import android.content.Context
import android.media.AudioFormat
import android.media.MediaCodec
import android.media.MediaExtractor
import android.media.MediaFormat
import android.net.Uri
import com.rithik.cutwise.engine.Envelope
import java.io.BufferedOutputStream
import java.io.DataInputStream
import java.io.DataOutputStream
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.RandomAccessFile
import java.nio.ByteBuffer
import java.nio.ByteOrder
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.log10
import kotlin.math.sin
import kotlin.math.sqrt

class NoAudioTrackException : Exception("This video has no audio track, so there is no speech to analyse.")

/**
 * Streams the source audio to disk as 16 kHz mono 16-bit PCM (what Whisper and Silero need),
 * computing a 10 ms loudness envelope and clipping counts on the way. The whole recording is
 * never held in memory: a 60-minute file needs ~115 MB of disk and a few MB of RAM.
 */
object AudioExtractor {
    const val RATE = 16_000
    const val FRAME = 160 // 10 ms

    data class Stats(val samples: Long, val peak: Float)

    fun extract(context: Context, uri: Uri, pcmOut: File, envOut: File, onProgress: (Float) -> Unit, isCancelled: () -> Boolean): Stats {
        val ex = MediaExtractor()
        context.contentResolver.openFileDescriptor(uri, "r").use { pfd ->
            requireNotNull(pfd) { "Cannot open file" }
            ex.setDataSource(pfd.fileDescriptor)
        }
        var track = -1
        var format: MediaFormat? = null
        for (i in 0 until ex.trackCount) {
            val f = ex.getTrackFormat(i)
            if (f.getString(MediaFormat.KEY_MIME)?.startsWith("audio/") == true) { track = i; format = f; break }
        }
        if (track < 0 || format == null) { ex.release(); throw NoAudioTrackException() }
        ex.selectTrack(track)
        val mime = format.getString(MediaFormat.KEY_MIME)!!
        val durationUs = if (format.containsKey(MediaFormat.KEY_DURATION)) format.getLong(MediaFormat.KEY_DURATION) else 0L
        val codec = try { MediaCodec.createDecoderByType(mime) } catch (e: Exception) {
            ex.release(); throw IllegalStateException("This phone has no decoder for the audio format ($mime).")
        }
        codec.configure(format, null, null, 0)
        codec.start()

        var channels = format.getInteger(MediaFormat.KEY_CHANNEL_COUNT)
        var rate = format.getInteger(MediaFormat.KEY_SAMPLE_RATE)
        var pcmFloat = false
        val sink = Sink(pcmOut)
        var resampler = Resampler(rate, sink)
        val info = MediaCodec.BufferInfo()
        var inputDone = false; var outputDone = false
        var lastReport = -1f
        var ok = false
        try {
            while (!outputDone) {
                if (isCancelled()) throw InterruptedException("Cancelled")
                if (!inputDone) {
                    val inIdx = codec.dequeueInputBuffer(10_000)
                    if (inIdx >= 0) {
                        val buf = codec.getInputBuffer(inIdx)!!
                        val n = ex.readSampleData(buf, 0)
                        if (n < 0) {
                            codec.queueInputBuffer(inIdx, 0, 0, 0, MediaCodec.BUFFER_FLAG_END_OF_STREAM); inputDone = true
                        } else {
                            val t = ex.sampleTime
                            codec.queueInputBuffer(inIdx, 0, n, t, 0)
                            ex.advance()
                            if (durationUs > 0) {
                                val p = (t.toFloat() / durationUs).coerceIn(0f, 1f)
                                if (p - lastReport >= 0.01f) { lastReport = p; onProgress(p) }
                            }
                        }
                    }
                }
                val outIdx = codec.dequeueOutputBuffer(info, 10_000)
                if (outIdx == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED) {
                    val of = codec.outputFormat
                    channels = of.getInteger(MediaFormat.KEY_CHANNEL_COUNT)
                    val nr = of.getInteger(MediaFormat.KEY_SAMPLE_RATE)
                    if (nr != rate) { rate = nr; resampler = Resampler(rate, sink) }
                    pcmFloat = of.containsKey(MediaFormat.KEY_PCM_ENCODING) && of.getInteger(MediaFormat.KEY_PCM_ENCODING) == AudioFormat.ENCODING_PCM_FLOAT
                } else if (outIdx >= 0) {
                    val buf = codec.getOutputBuffer(outIdx)!!
                    buf.position(info.offset); buf.limit(info.offset + info.size); buf.order(ByteOrder.nativeOrder())
                    if (pcmFloat) {
                        val fb = buf.asFloatBuffer()
                        val frames = fb.remaining() / channels
                        for (f in 0 until frames) { var s = 0f; for (c in 0 until channels) s += fb.get(); resampler.push(s / channels) }
                    } else {
                        val sb = buf.asShortBuffer()
                        val frames = sb.remaining() / channels
                        for (f in 0 until frames) { var s = 0f; for (c in 0 until channels) s += sb.get() / 32768f; resampler.push(s / channels) }
                    }
                    codec.releaseOutputBuffer(outIdx, false)
                    if (info.flags and MediaCodec.BUFFER_FLAG_END_OF_STREAM != 0) outputDone = true
                }
            }
            ok = true
        } finally {
            try { codec.stop() } catch (ignored: Exception) {}
            codec.release(); ex.release()
            sink.close(envOut, ok)
        }
        onProgress(1f)
        return Stats(sink.samples, sink.peak)
    }

    /** Writes PCM16 and accumulates per-10 ms loudness. */
    private class Sink(file: File) {
        private val out = FileOutputStream(file)
        private val buf = ByteArray(1 shl 16)
        private var pos = 0
        var samples = 0L; var peak = 0f
        private var acc = 0.0; private var n = 0; private var clip = 0
        private val db = FloatList(); private val clips = IntList()

        fun add(v: Float) {
            val s = v.coerceIn(-1f, 1f)
            val i = (s * 32767f).toInt()
            buf[pos] = (i and 0xff).toByte(); buf[pos + 1] = ((i shr 8) and 0xff).toByte()
            pos += 2
            if (pos == buf.size) { out.write(buf, 0, pos); pos = 0 }
            samples++
            val a = abs(s)
            if (a > peak) peak = a
            if (a >= 0.985f) clip++
            acc += (s * s).toDouble(); n++
            if (n == FRAME) flushFrame()
        }

        private fun flushFrame() {
            val rms = sqrt(acc / n)
            db.add(if (rms < 1e-5) -100f else (20 * log10(rms)).toFloat())
            clips.add(clip)
            acc = 0.0; n = 0; clip = 0
        }

        fun close(envFile: File, writeEnv: Boolean) {
            if (n > 0) flushFrame()
            if (pos > 0) out.write(buf, 0, pos)
            out.fd.sync()
            out.close()
            if (!writeEnv) return
            DataOutputStream(BufferedOutputStream(FileOutputStream(envFile))).use { d ->
                d.writeInt(10); d.writeInt(db.size)
                for (k in 0 until db.size) d.writeFloat(db[k])
                for (k in 0 until clips.size) d.writeInt(clips[k])
            }
        }
    }

    private class Resampler(private val srcRate: Int, private val out: Sink) {
        private val step = srcRate.toDouble() / RATE
        private var nextOut = 0.0
        private var index = 0L
        private var prev = 0f
        private val filter = srcRate > RATE
        private var b0 = 0.0; private var b1 = 0.0; private var b2 = 0.0; private var a1 = 0.0; private var a2 = 0.0
        private var x1 = 0.0; private var x2 = 0.0; private var y1 = 0.0; private var y2 = 0.0

        init {
            if (filter) {
                val w0 = 2 * PI * 7200.0 / srcRate
                val alpha = sin(w0) / (2 * 0.7071); val cw = cos(w0); val a0 = 1 + alpha
                b0 = (1 - cw) / 2 / a0; b1 = (1 - cw) / a0; b2 = (1 - cw) / 2 / a0; a1 = -2 * cw / a0; a2 = (1 - alpha) / a0
            }
        }

        fun push(sample: Float) {
            var x = sample.toDouble()
            if (filter) { val y = b0 * x + b1 * x1 + b2 * x2 - a1 * y1 - a2 * y2; x2 = x1; x1 = x; y2 = y1; y1 = y; x = y }
            val cur = x.toFloat()
            if (srcRate == RATE) out.add(cur) else {
                while (nextOut <= index) { val frac = (nextOut - (index - 1)).toFloat(); out.add(prev + (cur - prev) * frac); nextOut += step }
            }
            prev = cur; index++
        }
    }

    fun readEnvelope(file: File): Envelope {
        if (!file.exists()) return Envelope.EMPTY
        DataInputStream(FileInputStream(file).buffered()).use { d ->
            val frameMs = d.readInt(); val n = d.readInt()
            val db = FloatArray(n) { d.readFloat() }
            val clipped = IntArray(n) { d.readInt() }
            return Envelope(frameMs, db, clipped)
        }
    }
}

/** Random access to the 16 kHz PCM file. */
class PcmReader(file: File) : AutoCloseable {
    private val raf = RandomAccessFile(file, "r")
    val samples: Long = raf.length() / 2
    val durationMs get() = samples * 1000 / AudioExtractor.RATE

    fun read(startMs: Long, endMs: Long): FloatArray {
        val a = (startMs * AudioExtractor.RATE / 1000).coerceIn(0, samples)
        val b = (endMs * AudioExtractor.RATE / 1000).coerceIn(a, samples)
        val n = (b - a).toInt()
        val bytes = ByteArray(n * 2)
        raf.seek(a * 2); raf.readFully(bytes)
        val sb = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer()
        return FloatArray(n) { sb.get(it) / 32768f }
    }

    override fun close() = raf.close()
}

class FloatList { private var a = FloatArray(1024); var size = 0; private set
    fun add(v: Float) { if (size == a.size) a = a.copyOf(size * 2); a[size++] = v }
    operator fun get(i: Int) = a[i]
}
class IntList { private var a = IntArray(1024); var size = 0; private set
    fun add(v: Int) { if (size == a.size) a = a.copyOf(size * 2); a[size++] = v }
    operator fun get(i: Int) = a[i]
}

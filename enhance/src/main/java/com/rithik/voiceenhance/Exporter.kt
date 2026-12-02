package com.rithik.voiceenhance

import android.content.Context
import android.media.MediaCodec
import android.media.MediaCodecInfo
import android.media.MediaExtractor
import android.media.MediaFormat
import android.media.MediaMuxer
import android.net.Uri
import java.io.File
import java.io.FileOutputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder

object Exporter {
    private const val SR = AudioDecoder.TARGET

    class Sample(val data: ByteArray, val ptsUs: Long, val flags: Int)

    private fun toShort(v: Float): Short {
        val c = if (v > 1f) 1f else if (v < -1f) -1f else v
        return (c * 32767f).toInt().toShort()
    }

    /** 16-bit mono WAV (used for the in-app preview). */
    fun writeWav(pcm: FloatArray, file: File) {
        val dataLen = pcm.size * 2
        val bb = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN)
        bb.put("RIFF".toByteArray()); bb.putInt(36 + dataLen); bb.put("WAVE".toByteArray())
        bb.put("fmt ".toByteArray()); bb.putInt(16); bb.putShort(1); bb.putShort(1)
        bb.putInt(SR); bb.putInt(SR * 2); bb.putShort(2); bb.putShort(16)
        bb.put("data".toByteArray()); bb.putInt(dataLen)
        FileOutputStream(file).use { os ->
            os.write(bb.array())
            val chunk = ByteBuffer.allocate(65536).order(ByteOrder.LITTLE_ENDIAN)
            for (v in pcm) {
                if (chunk.remaining() < 2) { os.write(chunk.array(), 0, chunk.position()); chunk.clear() }
                chunk.putShort(toShort(v))
            }
            os.write(chunk.array(), 0, chunk.position())
        }
    }

    /** Encodes mono PCM to AAC-LC 48 kHz. Returns the output format and encoded frames. */
    fun encodeAac(pcm: FloatArray, onProgress: (Int) -> Unit): Pair<MediaFormat, List<Sample>> {
        val mime = MediaFormat.MIMETYPE_AUDIO_AAC
        val fmt = MediaFormat.createAudioFormat(mime, SR, 1).apply {
            setInteger(MediaFormat.KEY_BIT_RATE, 192_000)
            setInteger(MediaFormat.KEY_AAC_PROFILE, MediaCodecInfo.CodecProfileLevel.AACObjectLC)
            setInteger(MediaFormat.KEY_MAX_INPUT_SIZE, 16384)
        }
        val codec = MediaCodec.createEncoderByType(mime)
        codec.configure(fmt, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE)
        codec.start()
        val out = ArrayList<Sample>()
        var outFormat: MediaFormat? = null
        val info = MediaCodec.BufferInfo()
        var fed = 0
        var inputDone = false
        var done = false
        var lastPct = -1
        try {
            while (!done) {
                if (!inputDone) {
                    val idx = codec.dequeueInputBuffer(10_000)
                    if (idx >= 0) {
                        val buf = codec.getInputBuffer(idx)!!
                        buf.clear()
                        buf.order(ByteOrder.nativeOrder())
                        val frames = minOf(buf.capacity() / 2, 2048, pcm.size - fed)
                        val pts = fed.toLong() * 1_000_000L / SR
                        if (frames <= 0) {
                            codec.queueInputBuffer(idx, 0, 0, pts, MediaCodec.BUFFER_FLAG_END_OF_STREAM)
                            inputDone = true
                        } else {
                            for (i in 0 until frames) buf.putShort(toShort(pcm[fed + i]))
                            codec.queueInputBuffer(idx, 0, frames * 2, pts, 0)
                            fed += frames
                            val pct = (fed.toLong() * 100 / pcm.size).toInt()
                            if (pct != lastPct) { lastPct = pct; onProgress(pct) }
                        }
                    }
                }
                val o = codec.dequeueOutputBuffer(info, 10_000)
                if (o == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED) {
                    outFormat = codec.outputFormat
                } else if (o >= 0) {
                    val buf = codec.getOutputBuffer(o)!!
                    if (info.flags and MediaCodec.BUFFER_FLAG_CODEC_CONFIG == 0 && info.size > 0) {
                        val bytes = ByteArray(info.size)
                        buf.position(info.offset); buf.get(bytes, 0, info.size)
                        out.add(Sample(bytes, info.presentationTimeUs, info.flags and MediaCodec.BUFFER_FLAG_END_OF_STREAM.inv()))
                    }
                    codec.releaseOutputBuffer(o, false)
                    if (info.flags and MediaCodec.BUFFER_FLAG_END_OF_STREAM != 0) done = true
                }
            }
        } finally {
            try { codec.stop() } catch (ignored: Exception) {}
            codec.release()
        }
        return Pair(outFormat ?: throw RuntimeException("AAC encoder gave no format"), out)
    }

    fun writeM4a(file: File, fmt: MediaFormat, samples: List<Sample>) {
        val mux = MediaMuxer(file.absolutePath, MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4)
        val t = mux.addTrack(fmt)
        mux.start()
        val info = MediaCodec.BufferInfo()
        for (s in samples) {
            info.set(0, s.data.size, s.ptsUs, s.flags)
            mux.writeSampleData(t, ByteBuffer.wrap(s.data), info)
        }
        mux.stop(); mux.release()
    }

    /** Copies the original video track and replaces the audio with the enhanced one. */
    fun writeVideo(ctx: Context, src: Uri, file: File, fmt: MediaFormat, samples: List<Sample>) {
        val ex = MediaExtractor()
        ctx.contentResolver.openFileDescriptor(src, "r").use { pfd ->
            ex.setDataSource(pfd!!.fileDescriptor)
        }
        var vTrack = -1
        var vFmt: MediaFormat? = null
        for (i in 0 until ex.trackCount) {
            val f = ex.getTrackFormat(i)
            if (f.getString(MediaFormat.KEY_MIME)?.startsWith("video/") == true) { vTrack = i; vFmt = f; break }
        }
        if (vTrack < 0 || vFmt == null) { ex.release(); return writeM4a(file, fmt, samples) }
        ex.selectTrack(vTrack)
        val mux = MediaMuxer(file.absolutePath, MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4)
        if (vFmt.containsKey(MediaFormat.KEY_ROTATION)) mux.setOrientationHint(vFmt.getInteger(MediaFormat.KEY_ROTATION))
        val vt = mux.addTrack(vFmt)
        val at = mux.addTrack(fmt)
        mux.start()
        val maxSize = if (vFmt.containsKey(MediaFormat.KEY_MAX_INPUT_SIZE)) vFmt.getInteger(MediaFormat.KEY_MAX_INPUT_SIZE) else 0
        val buf = ByteBuffer.allocateDirect(maxOf(maxSize, 8 * 1024 * 1024))
        val info = MediaCodec.BufferInfo()
        var ai = 0
        while (true) {
            buf.clear()
            val n = ex.readSampleData(buf, 0)
            if (n < 0) break
            val t = ex.sampleTime
            while (ai < samples.size && samples[ai].ptsUs <= t) {
                val s = samples[ai++]
                info.set(0, s.data.size, s.ptsUs, s.flags)
                mux.writeSampleData(at, ByteBuffer.wrap(s.data), info)
            }
            val flags = if (ex.sampleFlags and MediaExtractor.SAMPLE_FLAG_SYNC != 0) MediaCodec.BUFFER_FLAG_KEY_FRAME else 0
            info.set(0, n, t, flags)
            mux.writeSampleData(vt, buf, info)
            ex.advance()
        }
        while (ai < samples.size) {
            val s = samples[ai++]
            info.set(0, s.data.size, s.ptsUs, s.flags)
            mux.writeSampleData(at, ByteBuffer.wrap(s.data), info)
        }
        mux.stop(); mux.release(); ex.release()
    }

    fun hasVideo(ctx: Context, src: Uri): Boolean = try {
        val ex = MediaExtractor()
        ctx.contentResolver.openFileDescriptor(src, "r").use { ex.setDataSource(it!!.fileDescriptor) }
        val r = (0 until ex.trackCount).any { ex.getTrackFormat(it).getString(MediaFormat.KEY_MIME)?.startsWith("video/") == true }
        ex.release(); r
    } catch (e: Exception) { false }
}

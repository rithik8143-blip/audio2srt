package com.rithik.englishmastery.audio

import android.annotation.SuppressLint
import android.content.Context
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaPlayer
import android.media.MediaRecorder
import android.net.Uri
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.io.File
import java.io.RandomAccessFile
import java.nio.ByteBuffer
import java.nio.ByteOrder
import kotlin.math.sqrt

/**
 * Records 16 kHz mono 16-bit PCM straight to a WAV file. Works fully offline.
 * WAV is used (rather than a compressed format) because the same file can be fed to the
 * on-device speech recogniser and analysed for pauses.
 */
class WavRecorder {
    companion object { const val SAMPLE_RATE = 16000 }

    private val _level = MutableStateFlow(0f)
    val level: StateFlow<Float> = _level
    private val _elapsedMs = MutableStateFlow(0L)
    val elapsedMs: StateFlow<Long> = _elapsedMs

    private var job: Job? = null
    private var record: AudioRecord? = null
    @Volatile private var running = false

    val isRecording: Boolean get() = running

    @SuppressLint("MissingPermission") // checked by the caller before start()
    fun start(scope: CoroutineScope, file: File) {
        val minBuf = AudioRecord.getMinBufferSize(SAMPLE_RATE, AudioFormat.CHANNEL_IN_MONO, AudioFormat.ENCODING_PCM_16BIT)
        val bufSize = maxOf(minBuf, SAMPLE_RATE / 5 * 2)
        val rec = AudioRecord(MediaRecorder.AudioSource.MIC, SAMPLE_RATE, AudioFormat.CHANNEL_IN_MONO, AudioFormat.ENCODING_PCM_16BIT, bufSize)
        check(rec.state == AudioRecord.STATE_INITIALIZED) { "The microphone could not be opened." }
        record = rec
        running = true
        _elapsedMs.value = 0
        job = scope.launch(Dispatchers.IO) {
            RandomAccessFile(file, "rw").use { raf ->
                raf.setLength(0)
                raf.write(ByteArray(44)) // header placeholder
                val buf = ShortArray(bufSize / 2)
                val bytes = ByteBuffer.allocate(buf.size * 2).order(ByteOrder.LITTLE_ENDIAN)
                var total = 0L
                rec.startRecording()
                while (running && isActive) {
                    val n = rec.read(buf, 0, buf.size)
                    if (n <= 0) continue
                    bytes.clear()
                    var sum = 0.0
                    for (i in 0 until n) { bytes.putShort(buf[i]); sum += buf[i].toDouble() * buf[i] }
                    raf.write(bytes.array(), 0, n * 2)
                    total += n * 2
                    _level.value = (sqrt(sum / n) / 8000.0).toFloat().coerceIn(0f, 1f)
                    _elapsedMs.value = total / 2 * 1000 / SAMPLE_RATE
                }
                runCatching { rec.stop() }
                writeHeader(raf, total)
            }
            rec.release()
        }
    }

    suspend fun stop(): Long {
        running = false
        job?.join()
        job = null
        record = null
        _level.value = 0f
        return _elapsedMs.value
    }

    private fun writeHeader(raf: RandomAccessFile, dataLen: Long) {
        val b = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN)
        b.put("RIFF".toByteArray()); b.putInt((36 + dataLen).toInt()); b.put("WAVE".toByteArray())
        b.put("fmt ".toByteArray()); b.putInt(16); b.putShort(1); b.putShort(1); b.putInt(SAMPLE_RATE)
        b.putInt(SAMPLE_RATE * 2); b.putShort(2); b.putShort(16)
        b.put("data".toByteArray()); b.putInt(dataLen.toInt())
        raf.seek(0); raf.write(b.array())
    }
}

/** Reads the PCM samples of a WAV file written by [WavRecorder]. */
object WavReader {
    fun readPcm(file: File): ShortArray {
        val bytes = file.readBytes()
        if (bytes.size <= 44) return ShortArray(0)
        val bb = ByteBuffer.wrap(bytes, 44, bytes.size - 44).order(ByteOrder.LITTLE_ENDIAN)
        val out = ShortArray((bytes.size - 44) / 2)
        for (i in out.indices) out[i] = bb.short
        return out
    }
}

/** Small MediaPlayer wrapper with observable position, for recordings and imported audio. */
class AudioPlayer(private val context: Context) {
    private var player: MediaPlayer? = null
    private var ticker: Job? = null
    private val _playing = MutableStateFlow(false)
    val playing: StateFlow<Boolean> = _playing
    private val _position = MutableStateFlow(0)
    val position: StateFlow<Int> = _position
    private val _duration = MutableStateFlow(0)
    val duration: StateFlow<Int> = _duration
    private var loaded: String? = null

    fun load(file: File) = load(Uri.fromFile(file))

    fun load(uri: Uri) {
        if (loaded == uri.toString() && player != null) return
        release()
        val p = MediaPlayer()
        p.setDataSource(context, uri)
        p.prepare()
        p.setOnCompletionListener { _playing.value = false; _position.value = _duration.value }
        player = p
        loaded = uri.toString()
        _duration.value = p.duration.coerceAtLeast(0)
        _position.value = 0
    }

    fun toggle(scope: CoroutineScope) {
        val p = player ?: return
        if (p.isPlaying) { p.pause(); _playing.value = false }
        else {
            if (_position.value >= _duration.value - 200) p.seekTo(0)
            p.start(); _playing.value = true
            ticker?.cancel()
            ticker = scope.launch {
                while (isActive && player != null) {
                    _position.value = player?.currentPosition ?: 0
                    delay(200)
                }
            }
        }
    }

    fun seekTo(ms: Int) {
        val p = player ?: return
        val target = ms.coerceIn(0, _duration.value)
        p.seekTo(target); _position.value = target
    }

    fun skip(deltaMs: Int) = seekTo(_position.value + deltaMs)

    fun pause() { player?.takeIf { it.isPlaying }?.pause(); _playing.value = false }

    fun release() {
        ticker?.cancel(); ticker = null
        runCatching { player?.release() }
        player = null; loaded = null
        _playing.value = false; _position.value = 0; _duration.value = 0
    }
}

fun formatMs(ms: Long): String {
    val s = ms / 1000
    return "%d:%02d".format(s / 60, s % 60)
}

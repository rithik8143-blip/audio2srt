package com.rithik.audio2srt

import android.os.Build
import android.util.Log
import java.io.File

interface TranscribeListener {
    fun onProgress(progress: Int)
    fun onSegment(t0: Long, t1: Long, text: ByteArray)
}

object WhisperLib {
    private const val TAG = "WhisperLib"

    init {
        var fp16 = false
        if (Build.SUPPORTED_ABIS.firstOrNull() == "arm64-v8a") {
            try {
                val info = File("/proc/cpuinfo").readText()
                if (info.contains("fphp")) fp16 = true
            } catch (e: Exception) {
                Log.w(TAG, "cpuinfo read failed", e)
            }
        }
        if (fp16) {
            try {
                System.loadLibrary("whisper_v8fp16_va")
            } catch (e: UnsatisfiedLinkError) {
                System.loadLibrary("whisper")
            }
        } else {
            System.loadLibrary("whisper")
        }
    }

    @JvmStatic external fun initContext(modelPath: String): Long
    @JvmStatic external fun freeContext(ptr: Long)
    @JvmStatic external fun cancel()
    @JvmStatic external fun transcribe(
        ptr: Long, threads: Int, audio: FloatArray, lang: String,
        translate: Boolean, beam: Boolean, maxLen: Int, listener: TranscribeListener
    ): Int
    @JvmStatic external fun systemInfo(): String

    /** Number of fast ("big") cores, at least 2, at most 8. */
    fun preferredThreads(): Int {
        val n = Runtime.getRuntime().availableProcessors()
        return try {
            val freqs = (0 until n).map { i ->
                File("/sys/devices/system/cpu/cpu$i/cpufreq/cpuinfo_max_freq").readText().trim().toLong()
            }
            val min = freqs.min()
            val big = freqs.count { it > min }
            (if (big == 0) n else big).coerceIn(2, 8)
        } catch (e: Exception) {
            (n - 2).coerceIn(2, 8)
        }
    }
}

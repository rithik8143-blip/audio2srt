package com.rithik.cutwise.nativebridge

import android.os.Build
import android.util.Log
import java.io.File

interface AsrListener {
    fun onProgress(progress: Int)
    /** t0/t1 in 10 ms units relative to the chunk start. */
    fun onWord(t0: Long, t1: Long, pMean: Float, pMin: Float, text: ByteArray)
}

/** JNI surface of libcutwise (whisper.cpp + Silero VAD). */
object WhisperNative {
    private const val TAG = "WhisperNative"

    val loaded: Boolean
    val loadError: String?

    init {
        var err: String? = null
        var ok = false
        var fp16 = false
        if (Build.SUPPORTED_ABIS.firstOrNull() == "arm64-v8a") {
            fp16 = try { File("/proc/cpuinfo").readText().contains("fphp") } catch (e: Exception) { false }
        }
        try {
            if (fp16) {
                try { System.loadLibrary("whisper_v8fp16_va") } catch (e: UnsatisfiedLinkError) { System.loadLibrary("whisper") }
            } else System.loadLibrary("whisper")
            ok = true
        } catch (e: Throwable) {
            err = e.message ?: e.toString()
            Log.e(TAG, "native load failed", e)
        }
        loaded = ok; loadError = err
    }

    @JvmStatic external fun initContext(modelPath: String): Long
    @JvmStatic external fun freeContext(ptr: Long)
    @JvmStatic external fun cancel()
    @JvmStatic external fun resetCancel()
    @JvmStatic external fun transcribe(ptr: Long, threads: Int, audio: FloatArray, lang: String, beam: Boolean, prompt: String, listener: AsrListener): Int
    @JvmStatic external fun detectedLanguage(ptr: Long): String
    @JvmStatic external fun isMultilingual(ptr: Long): Boolean
    @JvmStatic external fun vadInit(modelPath: String, threads: Int): Long
    @JvmStatic external fun vadFree(ptr: Long)
    @JvmStatic external fun vadDetect(ptr: Long, audio: FloatArray): FloatArray?
    @JvmStatic external fun systemInfo(): String

    /** Number of fast ("big") cores, 2..8. */
    fun bigCores(): Int {
        val n = Runtime.getRuntime().availableProcessors()
        return try {
            val freqs = (0 until n).map { i -> File("/sys/devices/system/cpu/cpu$i/cpufreq/cpuinfo_max_freq").readText().trim().toLong() }
            val min = freqs.min()
            val big = freqs.count { it > min }
            (if (big == 0) n else big).coerceIn(2, 8)
        } catch (e: Exception) {
            (n - 2).coerceIn(2, 8)
        }
    }
}

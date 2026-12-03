package com.rithik.englishmastery.audio

import android.content.Context
import android.content.Intent
import android.media.AudioFormat
import android.os.Build
import android.os.Bundle
import android.os.ParcelFileDescriptor
import android.speech.RecognitionListener
import android.speech.RecognitionSupport
import android.speech.RecognitionSupportCallback
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.annotation.RequiresApi
import androidx.core.content.ContextCompat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import java.io.File
import kotlin.coroutines.resume

/** What this device can do for offline transcription. */
enum class TranscriptionCapability(val message: String) {
    AVAILABLE("On-device English recognition is available. Transcription runs entirely on your phone."),
    MODEL_NOT_INSTALLED("Your phone supports on-device recognition, but the English model is not installed. You can ask Android to download it (Android does the download, not this app), or type your transcript."),
    LANGUAGE_UNSUPPORTED("Your phone's on-device recogniser does not support English. Type your transcript or use the self-assessment."),
    NEEDS_ANDROID_13("Transcribing a saved recording offline needs Android 13 or newer. Type your transcript or use the self-assessment."),
    UNAVAILABLE("No on-device speech recognition was found on this phone, so recordings cannot be transcribed offline. Type your transcript or use the self-assessment."),
}

/**
 * Transcribes a saved WAV recording with Android's *on-device* speech recogniser.
 *
 * Only SpeechRecognizer.createOnDeviceSpeechRecognizer is used, which processes audio locally.
 * The app itself has no INTERNET permission, and recordings are never uploaded.
 */
class OnDeviceTranscriber(private val context: Context) {

    suspend fun capability(): TranscriptionCapability {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
            return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && SpeechRecognizer.isOnDeviceRecognitionAvailable(context))
                TranscriptionCapability.NEEDS_ANDROID_13 else TranscriptionCapability.UNAVAILABLE
        }
        if (!SpeechRecognizer.isOnDeviceRecognitionAvailable(context)) return TranscriptionCapability.UNAVAILABLE
        return checkEnglish()
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    private suspend fun checkEnglish(): TranscriptionCapability = withContext(Dispatchers.Main) {
        suspendCancellableCoroutine { cont ->
            val rec = SpeechRecognizer.createOnDeviceSpeechRecognizer(context)
            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-US")
            fun finish(c: TranscriptionCapability) {
                runCatching { rec.destroy() }
                if (cont.isActive) cont.resume(c)
            }
            try {
                rec.checkRecognitionSupport(intent, ContextCompat.getMainExecutor(context), object : RecognitionSupportCallback {
                    override fun onSupportResult(support: RecognitionSupport) {
                        val installed = support.installedOnDeviceLanguages
                        when {
                            installed.any { it.startsWith("en") } -> finish(TranscriptionCapability.AVAILABLE)
                            (support.supportedOnDeviceLanguages + support.pendingOnDeviceLanguages).any { it.startsWith("en") } ->
                                finish(TranscriptionCapability.MODEL_NOT_INSTALLED)
                            else -> finish(TranscriptionCapability.LANGUAGE_UNSUPPORTED)
                        }
                    }
                    override fun onError(error: Int) = finish(TranscriptionCapability.UNAVAILABLE)
                })
            } catch (e: Exception) {
                finish(TranscriptionCapability.UNAVAILABLE)
            }
            cont.invokeOnCancellation { runCatching { rec.destroy() } }
        }
    }

    /** Ask Android to download the English on-device model (handled by the system, not this app). */
    fun requestModelDownload() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return
        runCatching {
            val rec = SpeechRecognizer.createOnDeviceSpeechRecognizer(context)
            rec.triggerModelDownload(Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-US"))
            rec.destroy()
        }
    }

    /** Transcribe a 16 kHz mono WAV file. Returns the text, or throws with a readable message. */
    suspend fun transcribe(wav: File): String {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) error(TranscriptionCapability.NEEDS_ANDROID_13.message)
        return transcribe33(wav)
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    private suspend fun transcribe33(wav: File): String = withContext(Dispatchers.Main) {
        suspendCancellableCoroutine { cont ->
            val rec = SpeechRecognizer.createOnDeviceSpeechRecognizer(context)
            val pipe = ParcelFileDescriptor.createPipe()
            val parts = ArrayList<String>()
            var done = false
            fun finish(result: Result<String>) {
                if (done) return
                done = true
                runCatching { rec.destroy() }
                runCatching { pipe[0].close() }
                if (cont.isActive) cont.resumeWith(result)
            }
            fun texts(b: Bundle?): String? = b?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull()?.takeIf { it.isNotBlank() }

            rec.setRecognitionListener(object : RecognitionListener {
                override fun onReadyForSpeech(params: Bundle?) {}
                override fun onBeginningOfSpeech() {}
                override fun onRmsChanged(rmsdB: Float) {}
                override fun onBufferReceived(buffer: ByteArray?) {}
                override fun onEndOfSpeech() {}
                override fun onPartialResults(partialResults: Bundle?) {}
                override fun onEvent(eventType: Int, params: Bundle?) {}
                override fun onSegmentResults(segmentResults: Bundle) { texts(segmentResults)?.let { parts += it } }
                override fun onEndOfSegmentedSession() = finish(Result.success(parts.joinToString(" ").trim()))
                override fun onResults(results: Bundle?) {
                    texts(results)?.let { parts += it }
                    finish(Result.success(parts.joinToString(" ").trim()))
                }
                override fun onError(error: Int) {
                    if (parts.isNotEmpty()) finish(Result.success(parts.joinToString(" ").trim()))
                    else finish(Result.failure(IllegalStateException(errorText(error))))
                }
            })

            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-US")
                putExtra(RecognizerIntent.EXTRA_PREFER_OFFLINE, true)
                putExtra(RecognizerIntent.EXTRA_AUDIO_SOURCE, pipe[0])
                putExtra(RecognizerIntent.EXTRA_AUDIO_SOURCE_CHANNEL_COUNT, 1)
                putExtra(RecognizerIntent.EXTRA_AUDIO_SOURCE_ENCODING, AudioFormat.ENCODING_PCM_16BIT)
                putExtra(RecognizerIntent.EXTRA_AUDIO_SOURCE_SAMPLING_RATE, WavRecorder.SAMPLE_RATE)
                putExtra(RecognizerIntent.EXTRA_SEGMENTED_SESSION, RecognizerIntent.EXTRA_AUDIO_SOURCE)
            }
            rec.startListening(intent)

            // Stream the PCM data (after the 44-byte header) into the pipe on a background thread.
            Thread {
                runCatching {
                    ParcelFileDescriptor.AutoCloseOutputStream(pipe[1]).use { out ->
                        wav.inputStream().use { input ->
                            input.skip(44)
                            val buf = ByteArray(6400)
                            while (true) {
                                val n = input.read(buf)
                                if (n <= 0) break
                                out.write(buf, 0, n)
                                Thread.sleep(20) // roughly real-time pacing keeps recognisers happy
                            }
                        }
                    }
                }
            }.start()

            cont.invokeOnCancellation { runCatching { rec.destroy() } }
        }
    }

    private fun errorText(code: Int) = when (code) {
        SpeechRecognizer.ERROR_NO_MATCH -> "No speech was recognised in the recording."
        SpeechRecognizer.ERROR_LANGUAGE_NOT_SUPPORTED, SpeechRecognizer.ERROR_LANGUAGE_UNAVAILABLE -> "English is not available for on-device recognition on this phone."
        SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "The recogniser was not allowed to process the audio."
        SpeechRecognizer.ERROR_SERVER_DISCONNECTED, SpeechRecognizer.ERROR_SERVER, SpeechRecognizer.ERROR_NETWORK, SpeechRecognizer.ERROR_NETWORK_TIMEOUT ->
            "The recogniser tried to use the network. This app only allows on-device recognition."
        else -> "On-device transcription failed (code $code)."
    }
}

package com.rithik.englishmastery.audio

import android.content.Context
import android.content.Intent
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import java.util.Locale

/**
 * Reads listening exercises aloud with the phone's own text-to-speech engine.
 * Uses an English voice installed on the phone, so it works offline. Nothing is recorded.
 */
class Speaker(private val context: Context) {

    enum class State { NOT_STARTED, STARTING, READY, NO_ENGLISH_VOICE, UNAVAILABLE }

    var state by mutableStateOf(State.NOT_STARTED)
        private set
    var speaking by mutableStateOf(false)
        private set

    private var tts: TextToSpeech? = null
    private var pending: Pair<String, Float>? = null

    /** Starts the engine the first time it is needed. */
    fun prepare() {
        if (state != State.NOT_STARTED && state != State.UNAVAILABLE) return
        state = State.STARTING
        tts = runCatching {
            TextToSpeech(context.applicationContext) { status ->
                if (status != TextToSpeech.SUCCESS) { state = State.UNAVAILABLE; return@TextToSpeech }
                val engine = tts ?: run { state = State.UNAVAILABLE; return@TextToSpeech }
                val chosen = listOf(Locale.UK, Locale.US, Locale("en", "IN"), Locale.ENGLISH).firstOrNull { l ->
                    val r = runCatching { engine.isLanguageAvailable(l) }.getOrDefault(TextToSpeech.LANG_NOT_SUPPORTED)
                    r >= TextToSpeech.LANG_AVAILABLE
                }
                if (chosen == null) { state = State.NO_ENGLISH_VOICE; return@TextToSpeech }
                engine.language = chosen
                engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) { speaking = true }
                    override fun onDone(utteranceId: String?) { speaking = false }
                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) { speaking = false }
                })
                state = State.READY
                pending?.let { (t, r) -> pending = null; speak(t, r) }
            }
        }.getOrElse { state = State.UNAVAILABLE; null }
    }

    /** Reads [text] aloud. [rate] 1.0 is normal speed; listening practice uses a little slower. */
    fun speak(text: String, rate: Float = NORMAL) {
        if (state != State.READY) { pending = text to rate; prepare(); return }
        val engine = tts ?: return
        engine.setSpeechRate(rate)
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "em-${text.hashCode()}")
    }

    fun stop() { runCatching { tts?.stop() }; speaking = false }

    /** Opens the phone's settings screen for downloading an offline English voice. */
    fun openVoiceSettings() {
        val intents = listOf(
            Intent(TextToSpeech.Engine.ACTION_INSTALL_TTS_DATA),
            Intent("com.android.settings.TTS_SETTINGS"),
            Intent(android.provider.Settings.ACTION_SETTINGS),
        )
        for (i in intents) {
            if (runCatching { context.startActivity(i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }.isSuccess) return
        }
    }

    companion object {
        const val NORMAL = 0.9f
        const val SLOW = 0.6f
    }
}

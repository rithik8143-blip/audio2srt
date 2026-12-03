package com.rithik.cutwise.data

import android.content.Context
import com.rithik.cutwise.engine.EditSettings
import com.rithik.cutwise.engine.PauseMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

enum class ProcessingProfile(val label: String, val description: String) {
    BATTERY_SAVER("Battery Saver", "2 CPU threads, fastest decoding. Slower overall but cooler and lighter on battery."),
    BALANCED("Balanced", "Uses the phone's fast cores with greedy decoding."),
    MAX_QUALITY("Maximum Quality", "Beam-search decoding on the fast cores. Most accurate, slowest."),
}

data class Settings(
    val language: String = "auto",
    val profile: ProcessingProfile = ProcessingProfile.BALANCED,
    val pauseMode: PauseMode = PauseMode.NATURAL,
    val removeFillers: Boolean = true,
    val transcribeFillers: Boolean = true,
    val normalizeLoudness: Boolean = true,
    val fadeMs: Int = 12,
    val asrModel: String? = null,
) {
    fun editSettings() = EditSettings(pauseMode = pauseMode, removeFillers = removeFillers)
}

/** Small key-value settings store (SharedPreferences) exposed as a StateFlow. */
class AppSettings(context: Context) {
    private val prefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE)
    private val state = MutableStateFlow(load())
    val flow: StateFlow<Settings> = state
    val current get() = state.value

    private fun load() = Settings(
        language = prefs.getString("language", "auto") ?: "auto",
        profile = runCatching { ProcessingProfile.valueOf(prefs.getString("profile", null) ?: "BALANCED") }.getOrDefault(ProcessingProfile.BALANCED),
        pauseMode = runCatching { PauseMode.valueOf(prefs.getString("pauseMode", null) ?: "NATURAL") }.getOrDefault(PauseMode.NATURAL),
        removeFillers = prefs.getBoolean("removeFillers", true),
        transcribeFillers = prefs.getBoolean("transcribeFillers", true),
        normalizeLoudness = prefs.getBoolean("normalizeLoudness", true),
        fadeMs = prefs.getInt("fadeMs", 12),
        asrModel = prefs.getString("asrModel", null),
    )

    fun update(f: (Settings) -> Settings) {
        val s = f(state.value)
        prefs.edit()
            .putString("language", s.language)
            .putString("profile", s.profile.name)
            .putString("pauseMode", s.pauseMode.name)
            .putBoolean("removeFillers", s.removeFillers)
            .putBoolean("transcribeFillers", s.transcribeFillers)
            .putBoolean("normalizeLoudness", s.normalizeLoudness)
            .putInt("fadeMs", s.fadeMs)
            .putString("asrModel", s.asrModel)
            .apply()
        state.value = s
    }

    companion object {
        val LANGUAGES = listOf(
            "auto" to "Auto-detect", "en" to "English", "hi" to "Hindi", "te" to "Telugu", "ta" to "Tamil",
            "kn" to "Kannada", "ml" to "Malayalam", "mr" to "Marathi", "bn" to "Bengali", "ur" to "Urdu",
            "es" to "Spanish", "fr" to "French", "de" to "German", "pt" to "Portuguese", "ar" to "Arabic",
            "ja" to "Japanese", "zh" to "Chinese", "ru" to "Russian",
        )
    }
}

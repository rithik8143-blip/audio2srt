package com.rithik.academy.data

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

enum class ThemeMode { SYSTEM, LIGHT, DARK }

data class Settings(
    val theme: ThemeMode = ThemeMode.SYSTEM,
    val reminderEnabled: Boolean = false,
    val reminderHour: Int = 20,
    val reminderMinute: Int = 0,
    val auditDone: Boolean = false,
    val currentLevel: Int = 1,
    val currentChapter: Int = 1,
    /** Highest level the learner may study. Raised only by passing a level exam. */
    val unlockedLevel: Int = 1,
    /** One-time v2 migration of preferences (cloud keys wiped). */
    val offlineMigrated: Boolean = false,
)

/** Small settings store on SharedPreferences, exposed as a StateFlow (same pattern as the other apps in this repo). */
class Prefs(context: Context) {
    private val sp = context.getSharedPreferences("academy_settings", Context.MODE_PRIVATE)
    private val state = MutableStateFlow(load())
    val flow: StateFlow<Settings> = state
    val current: Settings get() = state.value

    private fun load() = Settings(
        theme = runCatching { ThemeMode.valueOf(sp.getString("theme", null) ?: "SYSTEM") }.getOrDefault(ThemeMode.SYSTEM),
        reminderEnabled = sp.getBoolean("reminderEnabled", false),
        reminderHour = sp.getInt("reminderHour", 20),
        reminderMinute = sp.getInt("reminderMinute", 0),
        auditDone = sp.getBoolean("auditDone", false),
        currentLevel = sp.getInt("currentLevel", 1),
        currentChapter = sp.getInt("currentChapter", 1),
        unlockedLevel = sp.getInt("unlockedLevel", 1),
        offlineMigrated = sp.getBoolean("offlineMigrated", false),
    )

    fun update(f: (Settings) -> Settings) {
        val s = f(state.value)
        sp.edit()
            .putString("theme", s.theme.name)
            .putBoolean("reminderEnabled", s.reminderEnabled)
            .putInt("reminderHour", s.reminderHour)
            .putInt("reminderMinute", s.reminderMinute)
            .putBoolean("auditDone", s.auditDone)
            .putInt("currentLevel", s.currentLevel)
            .putInt("currentChapter", s.currentChapter)
            .putInt("unlockedLevel", s.unlockedLevel)
            .putBoolean("offlineMigrated", s.offlineMigrated)
            .apply()
        state.value = s
    }

    /** Removes v1 cloud-AI settings (provider, models, budget) that no longer exist. */
    fun dropLegacyKeys() {
        sp.edit().remove("provider").remove("modelOverrides").remove("budget").remove("inrPerUsd")
            .remove("autoResearch").remove("auditThreadId").apply()
    }
}

package com.rithik.ironpath.data.prefs

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

enum class ThemeMode(val label: String) { DARK("Dark"), LIGHT("Light"), SYSTEM("Follow system") }

data class Settings(
    val onboardingComplete: Boolean = false,
    val themeMode: ThemeMode = ThemeMode.DARK,
    val restSound: Boolean = true,
    val restVibrate: Boolean = true,
    val keepScreenOn: Boolean = true,
    val seededExerciseVersion: Int = 0,
    val seededFoods: Boolean = false,
    /** Absolute program week the user chose to turn into a deload (-1 = none). */
    val deloadOverrideWeek: Int = -1,
    val lastDeloadEpochDay: Long = -1
)

private val Context.dataStore by preferencesDataStore(name = "ironpath_settings")

/** Small key-value settings. Anything the user would lose sleep over (workouts, history) lives in Room instead. */
class SettingsStore(private val context: Context) {
    private object K {
        val onboarding = booleanPreferencesKey("onboarding_complete")
        val theme = stringPreferencesKey("theme_mode")
        val restSound = booleanPreferencesKey("rest_sound")
        val restVibrate = booleanPreferencesKey("rest_vibrate")
        val keepScreenOn = booleanPreferencesKey("keep_screen_on")
        val seededExercises = intPreferencesKey("seeded_exercise_version")
        val seededFoods = booleanPreferencesKey("seeded_foods")
        val deloadWeek = intPreferencesKey("deload_override_week")
        val lastDeload = longPreferencesKey("last_deload_epoch_day")
    }

    val settings: Flow<Settings> = context.dataStore.data.map { p ->
        Settings(
            onboardingComplete = p[K.onboarding] ?: false,
            themeMode = p[K.theme]?.let { n -> ThemeMode.entries.firstOrNull { it.name == n } } ?: ThemeMode.DARK,
            restSound = p[K.restSound] ?: true,
            restVibrate = p[K.restVibrate] ?: true,
            keepScreenOn = p[K.keepScreenOn] ?: true,
            seededExerciseVersion = p[K.seededExercises] ?: 0,
            seededFoods = p[K.seededFoods] ?: false,
            deloadOverrideWeek = p[K.deloadWeek] ?: -1,
            lastDeloadEpochDay = p[K.lastDeload] ?: -1L
        )
    }

    suspend fun current(): Settings = settings.first()

    suspend fun setOnboardingComplete(v: Boolean) = context.dataStore.edit { it[K.onboarding] = v }
    suspend fun setTheme(mode: ThemeMode) = context.dataStore.edit { it[K.theme] = mode.name }
    suspend fun setRestSound(v: Boolean) = context.dataStore.edit { it[K.restSound] = v }
    suspend fun setRestVibrate(v: Boolean) = context.dataStore.edit { it[K.restVibrate] = v }
    suspend fun setKeepScreenOn(v: Boolean) = context.dataStore.edit { it[K.keepScreenOn] = v }
    suspend fun setSeededExerciseVersion(v: Int) = context.dataStore.edit { it[K.seededExercises] = v }
    suspend fun setSeededFoods(v: Boolean) = context.dataStore.edit { it[K.seededFoods] = v }
    suspend fun setDeloadOverrideWeek(week: Int) = context.dataStore.edit { it[K.deloadWeek] = week }
    suspend fun setLastDeload(epochDay: Long) = context.dataStore.edit { it[K.lastDeload] = epochDay }
}

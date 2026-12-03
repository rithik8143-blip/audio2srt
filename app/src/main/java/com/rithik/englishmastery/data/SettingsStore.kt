package com.rithik.englishmastery.data

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.rithik.englishmastery.core.engine.MasteryPolicy
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.serialization.Serializable

private val Context.dataStore by preferencesDataStore(name = "settings")

@Serializable
data class AppSettings(
    val masteryThreshold: Float = MasteryPolicy.DEFAULT_THRESHOLD.toFloat(),
    val dailyGoalMinutes: Int = 60,
    val weeklyTargetDays: Int = 5,
    val remindersEnabled: Boolean = false,
    val reminderHour: Int = 19,
    val reminderMinute: Int = 0,
    val onboardingDone: Boolean = false,
    val placementDone: Boolean = false,
    val firstUseDay: Long = 0,
) {
    val policy: MasteryPolicy get() = MasteryPolicy(threshold = masteryThreshold.toDouble())
}

class SettingsStore(private val context: Context) {
    private object K {
        val threshold = floatPreferencesKey("mastery_threshold")
        val goal = intPreferencesKey("daily_goal")
        val weekly = intPreferencesKey("weekly_target_days")
        val reminders = booleanPreferencesKey("reminders")
        val hour = intPreferencesKey("reminder_hour")
        val minute = intPreferencesKey("reminder_minute")
        val onboarding = booleanPreferencesKey("onboarding_done")
        val placement = booleanPreferencesKey("placement_done")
        val firstDay = longPreferencesKey("first_use_day")
    }

    private fun read(p: Preferences) = AppSettings(
        masteryThreshold = p[K.threshold] ?: MasteryPolicy.DEFAULT_THRESHOLD.toFloat(),
        dailyGoalMinutes = p[K.goal] ?: 60,
        weeklyTargetDays = p[K.weekly] ?: 5,
        remindersEnabled = p[K.reminders] ?: false,
        reminderHour = p[K.hour] ?: 19,
        reminderMinute = p[K.minute] ?: 0,
        onboardingDone = p[K.onboarding] ?: false,
        placementDone = p[K.placement] ?: false,
        firstUseDay = p[K.firstDay] ?: 0L,
    )

    val settings: Flow<AppSettings> = context.dataStore.data.map(::read)

    suspend fun current(): AppSettings = settings.first()

    suspend fun update(transform: (AppSettings) -> AppSettings) {
        context.dataStore.edit { p ->
            val s = transform(read(p))
            p[K.threshold] = s.masteryThreshold
            p[K.goal] = s.dailyGoalMinutes
            p[K.weekly] = s.weeklyTargetDays
            p[K.reminders] = s.remindersEnabled
            p[K.hour] = s.reminderHour
            p[K.minute] = s.reminderMinute
            p[K.onboarding] = s.onboardingDone
            p[K.placement] = s.placementDone
            p[K.firstDay] = s.firstUseDay
        }
    }

    suspend fun replace(s: AppSettings) = update { s }

    suspend fun clear() = context.dataStore.edit { it.clear() }
}

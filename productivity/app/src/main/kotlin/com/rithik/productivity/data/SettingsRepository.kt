package com.rithik.productivity.data

import com.rithik.productivity.data.db.AppSettingEntity
import com.rithik.productivity.data.db.SettingsDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

enum class ThemeMode { DARK, LIGHT, SYSTEM }

data class AppSettings(
    val theme: ThemeMode = ThemeMode.DARK,
    val showStreak: Boolean = true,
    val confirmDelete: Boolean = true,
)

/** Small key/value settings stored in Room (so they are part of backups). */
class SettingsRepository(private val dao: SettingsDao) {
    val settings: Flow<AppSettings> = dao.observeAll().map { list ->
        val m = list.associate { it.key to it.value }
        AppSettings(
            theme = enumOr(m[KEY_THEME], ThemeMode.DARK),
            showStreak = m[KEY_STREAK]?.toBooleanStrictOrNull() ?: true,
            confirmDelete = m[KEY_CONFIRM_DELETE]?.toBooleanStrictOrNull() ?: true,
        )
    }.distinctUntilChanged()

    suspend fun setTheme(mode: ThemeMode) = dao.put(AppSettingEntity(KEY_THEME, mode.name))
    suspend fun setShowStreak(v: Boolean) = dao.put(AppSettingEntity(KEY_STREAK, v.toString()))
    suspend fun setConfirmDelete(v: Boolean) = dao.put(AppSettingEntity(KEY_CONFIRM_DELETE, v.toString()))

    companion object {
        const val KEY_THEME = "theme"
        const val KEY_STREAK = "showStreak"
        const val KEY_CONFIRM_DELETE = "confirmDelete"
    }
}

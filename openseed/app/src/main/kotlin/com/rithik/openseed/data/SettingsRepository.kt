package com.rithik.openseed.data

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.rithik.openseed.engine.EngineSettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "settings")

enum class ThemeMode(val label: String) { SYSTEM("System default"), LIGHT("Light"), DARK("Dark") }
enum class StorageMode(val label: String) { APP("App storage (no permission needed)"), PUBLIC("Downloads/OpenSeed folder") }

data class AppSettings(
    val theme: ThemeMode = ThemeMode.SYSTEM,
    val dynamicColor: Boolean = true,
    val storage: StorageMode = StorageMode.APP,
    val maxActive: Int = 3,
    val downloadLimitKb: Int = 0,
    val uploadLimitKb: Int = 0,
    val wifiOnly: Boolean = false,
    val seedAfterDownload: Boolean = false,
    val notifyComplete: Boolean = true,
    val disabledSources: Set<String> = emptySet(),
) {
    fun engine() = EngineSettings(
        maxActiveDownloads = maxActive,
        downloadLimit = downloadLimitKb * 1024,
        uploadLimit = uploadLimitKb * 1024,
        seedAfterDownload = seedAfterDownload,
    )
}

class SettingsRepository(private val context: Context) {
    private object K {
        val theme = stringPreferencesKey("theme")
        val dynamic = booleanPreferencesKey("dynamic")
        val storage = stringPreferencesKey("storage")
        val maxActive = intPreferencesKey("max_active")
        val dl = intPreferencesKey("dl_limit")
        val ul = intPreferencesKey("ul_limit")
        val wifi = booleanPreferencesKey("wifi_only")
        val seed = booleanPreferencesKey("seed_after")
        val notify = booleanPreferencesKey("notify_complete")
        val disabled = stringSetPreferencesKey("disabled_sources")
    }

    val settings: Flow<AppSettings> = context.dataStore.data.map { p -> read(p) }

    suspend fun current(): AppSettings = settings.first()

    private fun read(p: Preferences) = AppSettings(
        theme = p[K.theme]?.let { runCatching { ThemeMode.valueOf(it) }.getOrNull() } ?: ThemeMode.SYSTEM,
        dynamicColor = p[K.dynamic] ?: true,
        storage = p[K.storage]?.let { runCatching { StorageMode.valueOf(it) }.getOrNull() } ?: StorageMode.APP,
        maxActive = p[K.maxActive] ?: 3,
        downloadLimitKb = p[K.dl] ?: 0,
        uploadLimitKb = p[K.ul] ?: 0,
        wifiOnly = p[K.wifi] ?: false,
        seedAfterDownload = p[K.seed] ?: false,
        notifyComplete = p[K.notify] ?: true,
        disabledSources = p[K.disabled] ?: emptySet(),
    )

    suspend fun update(transform: (AppSettings) -> AppSettings) {
        context.dataStore.edit { p ->
            val n = transform(read(p))
            p[K.theme] = n.theme.name
            p[K.dynamic] = n.dynamicColor
            p[K.storage] = n.storage.name
            p[K.maxActive] = n.maxActive
            p[K.dl] = n.downloadLimitKb
            p[K.ul] = n.uploadLimitKb
            p[K.wifi] = n.wifiOnly
            p[K.seed] = n.seedAfterDownload
            p[K.notify] = n.notifyComplete
            p[K.disabled] = n.disabledSources
        }
    }
}

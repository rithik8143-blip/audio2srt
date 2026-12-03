package com.rithik.productivity.ui.settings

import android.content.ContentResolver
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rithik.productivity.AppContainer
import com.rithik.productivity.core.backup.BackupCodec
import com.rithik.productivity.core.backup.BackupData
import com.rithik.productivity.core.backup.BackupFormatException
import com.rithik.productivity.core.domain.DatabaseStats
import com.rithik.productivity.core.domain.RestoreMode
import com.rithik.productivity.data.AppSettings
import com.rithik.productivity.data.ThemeMode
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/** A backup that was read and validated and now waits for the user to choose Replace or Merge. */
data class PendingRestore(val data: BackupData, val fileName: String?) {
    val summary: String get() = buildString {
        append("${data.taskDefinitions.count { !it.isDeleted }} tasks, ${data.taskRecords.size} task records, ${data.periods.size} periods")
        append("\nExported ${java.time.Instant.ofEpochMilli(data.exportedAt).atZone(java.time.ZoneId.systemDefault()).toLocalDate()} · app ${data.appVersion} · schema ${data.schemaVersion}")
    }
}

class SettingsViewModel(private val c: AppContainer) : ViewModel() {
    private val repo = c.repository
    val settings: StateFlow<AppSettings> = c.settings.settings.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), AppSettings())

    private val _stats = MutableStateFlow<DatabaseStats?>(null)
    val stats = _stats.asStateFlow()
    private val _pending = MutableStateFlow<PendingRestore?>(null)
    val pending = _pending.asStateFlow()
    private val _message = MutableStateFlow<String?>(null)
    val message = _message.asStateFlow()
    private val _working = MutableStateFlow(false)
    val working = _working.asStateFlow()

    val appVersion get() = c.appVersion

    fun refreshStats() = viewModelScope.launch { _stats.value = repo.databaseStats() }
    fun clearMessage() { _message.value = null }

    fun setTheme(m: ThemeMode) = viewModelScope.launch { c.settings.setTheme(m) }
    fun setShowStreak(v: Boolean) = viewModelScope.launch { c.settings.setShowStreak(v) }

    fun suggestedFileName(): String = BackupCodec.suggestedFileName(c.time.today())

    fun export(resolver: ContentResolver, uri: Uri) = viewModelScope.launch {
        _working.value = true
        try {
            val data = repo.exportBackup(c.appVersion)
            withContext(Dispatchers.IO) {
                resolver.openOutputStream(uri, "wt")?.use { it.write(BackupCodec.encode(data).toByteArray(Charsets.UTF_8)) }
                    ?: error("Could not open the selected file")
            }
            _message.value = "Backup saved: ${data.taskDefinitions.size} tasks, ${data.taskRecords.size} records."
        } catch (e: Exception) {
            _message.value = "Export failed: ${e.message}"
        } finally { _working.value = false }
    }

    fun readBackup(resolver: ContentResolver, uri: Uri, name: String?) = viewModelScope.launch {
        _working.value = true
        try {
            val text = withContext(Dispatchers.IO) {
                resolver.openInputStream(uri)?.use { s ->
                    val bytes = s.readBytes()
                    require(bytes.size <= 50 * 1024 * 1024) { "File is too large to be a backup" }
                    bytes.toString(Charsets.UTF_8)
                } ?: error("Could not open the selected file")
            }
            val data = withContext(Dispatchers.Default) { BackupCodec.decode(text) }
            _pending.value = PendingRestore(data, name)
        } catch (e: BackupFormatException) {
            _message.value = "This backup can't be used:\n${e.message}"
        } catch (e: Exception) {
            _message.value = "Could not read backup: ${e.message}"
        } finally { _working.value = false }
    }

    fun cancelRestore() { _pending.value = null }

    fun restore(mode: RestoreMode) = viewModelScope.launch {
        val p = _pending.value ?: return@launch
        _pending.value = null
        _working.value = true
        try {
            val r = repo.restore(p.data, mode)
            _message.value = (if (mode == RestoreMode.REPLACE) "Data replaced" else "Backup merged") + ": ${r.definitions} tasks, ${r.records} records."
            _stats.value = repo.databaseStats()
        } catch (e: Exception) {
            _message.value = "Restore failed. Your existing data was not changed.\n${e.message}"
        } finally { _working.value = false }
    }

    fun eraseAll() = viewModelScope.launch {
        repo.eraseAllData()
        _stats.value = repo.databaseStats()
        _message.value = "All task data was erased."
    }
}

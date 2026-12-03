package com.rithik.productivity.ui.settings

import android.Manifest
import android.content.Intent
import android.os.Build
import android.provider.OpenableColumns
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Archive
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material.icons.rounded.Upload
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rithik.productivity.core.domain.RestoreMode
import com.rithik.productivity.data.ThemeMode
import com.rithik.productivity.data.db.AppDatabase
import com.rithik.productivity.reminders.Notifications
import com.rithik.productivity.ui.components.AppCard
import com.rithik.productivity.ui.components.SectionTitle
import com.rithik.productivity.ui.theme.Tokens

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(vm: SettingsViewModel, onBack: () -> Unit, onArchived: () -> Unit) {
    val context = LocalContext.current
    val settings by vm.settings.collectAsStateWithLifecycle()
    val stats by vm.stats.collectAsStateWithLifecycle()
    val pending by vm.pending.collectAsStateWithLifecycle()
    val message by vm.message.collectAsStateWithLifecycle()
    val working by vm.working.collectAsStateWithLifecycle()
    var notifAllowed by remember { mutableStateOf(Notifications.canPost(context)) }
    var confirmReplace by remember { mutableStateOf(false) }
    var confirmErase by remember { mutableStateOf(false) }
    var permissionAsks by remember { mutableIntStateOf(0) }

    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) { notifAllowed = Notifications.canPost(context); vm.refreshStats() }

    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        if (uri != null) vm.export(context.contentResolver, uri)
    }
    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            val name = runCatching {
                context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { if (it.moveToFirst()) it.getString(0) else null }
            }.getOrNull()
            vm.readBackup(context.contentResolver, uri, name)
        }
    }
    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { notifAllowed = Notifications.canPost(context) }

    Scaffold(
        containerColor = Tokens.colors.background,
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Back") } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Tokens.colors.background),
            )
        },
    ) { pad ->
        Column(
            Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal = 16.dp).testTag("settings"),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            if (working) LinearProgressIndicator(Modifier.fillMaxWidth())

            SectionTitle("Appearance")
            AppCard(Modifier.fillMaxWidth()) {
                Text("Theme", style = MaterialTheme.typography.titleSmall)
                Spacer(Modifier.height(8.dp))
                SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                    val modes = listOf(ThemeMode.DARK to "Dark", ThemeMode.LIGHT to "Light", ThemeMode.SYSTEM to "System")
                    modes.forEachIndexed { i, (m, label) ->
                        SegmentedButton(selected = settings.theme == m, onClick = { vm.setTheme(m) }, shape = SegmentedButtonDefaults.itemShape(i, modes.size)) { Text(label) }
                    }
                }
                Spacer(Modifier.height(12.dp))
                ToggleRow("Show consistency streak", "Informational only – missing a day never erases history.", settings.showStreak, vm::setShowStreak)
            }

            SectionTitle("Backup & restore")
            AppCard(Modifier.fillMaxWidth()) {
                Text(
                    "Save all tasks, history, progress, reminders and preferences to a JSON file you choose, or restore from one.",
                    style = MaterialTheme.typography.bodyMedium, color = Tokens.colors.textSecondary,
                )
                Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = { exportLauncher.launch(vm.suggestedFileName()) }, enabled = !working,
                        modifier = Modifier.weight(1f).testTag("export"), shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Tokens.colors.accent),
                    ) { Icon(Icons.Rounded.Upload, null); Spacer(Modifier.width(6.dp)); Text("Export") }
                    OutlinedButton(
                        onClick = { importLauncher.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) }, enabled = !working,
                        modifier = Modifier.weight(1f).testTag("import"), shape = RoundedCornerShape(14.dp),
                    ) { Icon(Icons.Rounded.Download, null); Spacer(Modifier.width(6.dp)); Text("Restore") }
                }
                Spacer(Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.Top) {
                    Icon(Icons.Rounded.Shield, null, tint = Tokens.colors.warning, modifier = Modifier.size(16.dp).padding(top = 2.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        "Backup files are not encrypted. Anyone who gets the file can read your tasks and history – store it somewhere private.",
                        style = MaterialTheme.typography.bodySmall, color = Tokens.colors.warning,
                    )
                }
            }

            SectionTitle("Notifications")
            AppCard(Modifier.fillMaxWidth().testTag("notification-status")) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Notifications, null, tint = if (notifAllowed) Tokens.colors.success else Tokens.colors.warning)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(if (notifAllowed) "Notifications allowed" else "Notifications are off", style = MaterialTheme.typography.titleSmall)
                        Text(
                            "Only reminders you set on individual tasks are sent. No automatic daily, weekly or monthly notifications.",
                            style = MaterialTheme.typography.bodySmall, color = Tokens.colors.textSecondary,
                        )
                    }
                }
                if (!notifAllowed) {
                    Spacer(Modifier.height(10.dp))
                    OutlinedButton(onClick = {
                        if (Build.VERSION.SDK_INT >= 33 && permissionAsks == 0) { permissionAsks++; permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS) }
                        else context.startActivity(Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS).putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName))
                    }) { Text("Allow notifications") }
                }
            }

            SectionTitle("Data")
            AppCard(Modifier.fillMaxWidth(), contentPadding = PaddingValues(vertical = 6.dp)) {
                NavRow(Icons.Rounded.Archive, "Archived tasks", "Restore or permanently remove archived tasks", onArchived)
                HorizontalDivider(color = Tokens.colors.divider)
                NavRow(Icons.Rounded.DeleteForever, "Erase all task data", "Deletes every task, record and backup-able history on this device", { confirmErase = true }, danger = true)
            }

            SectionTitle("Database")
            AppCard(Modifier.fillMaxWidth().testTag("db-info")) {
                val dbBytes = remember(stats) { context.getDatabasePath(AppDatabase.NAME).length() + context.getDatabasePath(AppDatabase.NAME + "-wal").length() }
                InfoLine(Icons.Rounded.Storage, "Local Room database · ${"%.1f".format(dbBytes / 1024.0)} KB · schema v${AppDatabase.VERSION}")
                stats?.let {
                    Text(
                        "${it.activeTasks} active tasks · ${it.archivedTasks} archived\n${it.periods} periods · ${it.records} task records\n${it.progressEntries} progress entries · ${it.reminders} reminders",
                        style = MaterialTheme.typography.bodySmall, color = Tokens.colors.textSecondary, modifier = Modifier.padding(start = 30.dp, top = 4.dp),
                    )
                }
            }

            SectionTitle("Privacy")
            AppCard(Modifier.fillMaxWidth()) {
                Text(
                    "Everything stays on this device. The app works fully offline: it has no internet permission, no account, no login, no cloud sync, no analytics and no ads.",
                    style = MaterialTheme.typography.bodyMedium, color = Tokens.colors.textSecondary,
                )
            }

            SectionTitle("About")
            AppCard(Modifier.fillMaxWidth()) {
                InfoLine(Icons.Rounded.Info, "Personal Productivity Tracker · version ${vm.appVersion}")
                Text("Daily, weekly and monthly goals you define yourself.", style = MaterialTheme.typography.bodySmall, color = Tokens.colors.textSecondary, modifier = Modifier.padding(start = 30.dp, top = 4.dp))
            }
            Spacer(Modifier.height(24.dp))
        }
    }

    pending?.let { p ->
        AlertDialog(
            onDismissRequest = vm::cancelRestore,
            title = { Text("Restore backup") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    p.fileName?.let { Text(it, style = MaterialTheme.typography.labelLarge) }
                    Text(p.summary, style = MaterialTheme.typography.bodySmall, color = Tokens.colors.textSecondary)
                    Text("Merge: adds the backup to your current data. Matching items keep whichever version is newer; nothing is duplicated.", style = MaterialTheme.typography.bodySmall)
                    Text("Replace: deletes all current data on this device and uses only the backup.", style = MaterialTheme.typography.bodySmall, color = Tokens.colors.danger)
                }
            },
            confirmButton = { TextButton(onClick = { vm.restore(RestoreMode.MERGE) }, modifier = Modifier.testTag("restore-merge")) { Text("Merge") } },
            dismissButton = {
                Row {
                    TextButton(onClick = { confirmReplace = true }, modifier = Modifier.testTag("restore-replace")) { Text("Replace", color = Tokens.colors.danger) }
                    TextButton(onClick = vm::cancelRestore) { Text("Cancel") }
                }
            },
            containerColor = Tokens.colors.surface,
        )
    }
    if (confirmReplace) {
        AlertDialog(
            onDismissRequest = { confirmReplace = false },
            title = { Text("Replace all data?") },
            text = { Text("All tasks, history and progress currently on this device will be deleted and replaced with the backup. This cannot be undone.") },
            confirmButton = { TextButton(onClick = { confirmReplace = false; vm.restore(RestoreMode.REPLACE) }, modifier = Modifier.testTag("confirm-replace")) { Text("Replace everything", color = Tokens.colors.danger) } },
            dismissButton = { TextButton(onClick = { confirmReplace = false }) { Text("Cancel") } },
            containerColor = Tokens.colors.surface,
        )
    }
    if (confirmErase) {
        AlertDialog(
            onDismissRequest = { confirmErase = false },
            title = { Text("Erase all task data?") },
            text = { Text("Every task, period, progress entry and reminder on this device will be permanently deleted. Consider exporting a backup first.") },
            confirmButton = { TextButton(onClick = { confirmErase = false; vm.eraseAll() }) { Text("Erase", color = Tokens.colors.danger) } },
            dismissButton = { TextButton(onClick = { confirmErase = false }) { Text("Cancel") } },
            containerColor = Tokens.colors.surface,
        )
    }
    message?.let { m ->
        AlertDialog(
            onDismissRequest = vm::clearMessage,
            text = { Text(m, modifier = Modifier.testTag("settings-message")) },
            confirmButton = { TextButton(onClick = vm::clearMessage) { Text("OK") } },
            containerColor = Tokens.colors.surface,
        )
    }
}

@Composable
private fun ToggleRow(title: String, subtitle: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = Tokens.colors.textSecondary)
        }
        Switch(checked = checked, onCheckedChange = onChange)
    }
}

@Composable
private fun NavRow(icon: ImageVector, title: String, subtitle: String, onClick: () -> Unit, danger: Boolean = false) {
    Row(Modifier.fillMaxWidth().clickable(onClick = onClick).padding(horizontal = 18.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = if (danger) Tokens.colors.danger else Tokens.colors.accent)
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall, color = if (danger) Tokens.colors.danger else Tokens.colors.textPrimary)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = Tokens.colors.textSecondary)
        }
        Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, null, tint = Tokens.colors.textSecondary)
    }
}

@Composable
private fun InfoLine(icon: ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = Tokens.colors.accent, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(12.dp))
        Text(text, style = MaterialTheme.typography.bodyMedium)
    }
}

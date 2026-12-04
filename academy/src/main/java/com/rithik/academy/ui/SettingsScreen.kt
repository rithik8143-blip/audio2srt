package com.rithik.academy.ui

import android.Manifest
import android.app.TimePickerDialog
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.rithik.academy.backup.BackupFormat
import com.rithik.academy.data.ThemeMode
import com.rithik.academy.mentor.LearnService
import com.rithik.academy.reminders.Reminders
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(nav: NavHostController) {
    val app = app()
    val s by app.prefs.flow.collectAsState()
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    var backupMsg by remember { mutableStateOf<String?>(null) }
    var restoreCheck by remember { mutableStateOf<BackupFormat.Check.Ok?>(null) }

    val notifPerm = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        app.prefs.update { it.copy(reminderEnabled = granted) }
        Reminders.schedule(context)
    }
    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { u ->
        if (u != null) scope.launch {
            backupMsg = runCatching { app.backup.export(u, app.versionName) }
                .fold({ c -> "Backup saved and verified: ${c.values.sum()} records.\n\nImported document files (PDFs etc.) are not inside the backup — only their details. Keep your original files." },
                    { "Backup failed: ${it.message}" })
        }
    }
    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { u ->
        if (u != null) scope.launch {
            when (val c = app.backup.inspect(u)) {
                is BackupFormat.Check.Ok -> restoreCheck = c
                is BackupFormat.Check.Bad -> backupMsg = c.reason
            }
        }
    }

    ScrollPage("Settings", nav) {
        SectionTitle("Appearance")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ThemeMode.values().forEach { m ->
                FilterChip(s.theme == m, { app.prefs.update { it.copy(theme = m) } }, { Text(m.name.lowercase().replaceFirstChar { it.uppercase() }) })
            }
        }

        SectionTitle("Daily reminder")
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Remind me to study", style = MaterialTheme.typography.bodyLarge)
                Muted("One gentle notification a day. No streaks, no guilt.")
            }
            Switch(s.reminderEnabled, { on ->
                if (on && Build.VERSION.SDK_INT >= 33) notifPerm.launch(Manifest.permission.POST_NOTIFICATIONS)
                else { app.prefs.update { it.copy(reminderEnabled = on) }; Reminders.schedule(context) }
            })
        }
        TextButton(enabled = s.reminderEnabled, onClick = {
            TimePickerDialog(context, { _, h, m -> app.prefs.update { it.copy(reminderHour = h, reminderMinute = m) }; Reminders.schedule(context) },
                s.reminderHour, s.reminderMinute, false).show()
        }) { Text("Time: %02d:%02d".format(s.reminderHour, s.reminderMinute)) }

        SectionTitle("Backup & restore")
        Muted("Manual only — nothing is uploaded. A backup holds your progress, assessments, notes, reflections, simulations, projects, memory, archive and settings. Imported document files are not included; keep the originals.")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 6.dp)) {
            Button(onClick = { exportLauncher.launch("academy-backup-${LearnService.today()}.json") }) { Text("Create backup") }
            OutlinedButton(onClick = { importLauncher.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) }) { Text("Restore…") }
        }

        SectionTitle("Memory & privacy")
        TextButton(onClick = { nav.navigate("memory") }) { Text("View, edit, export or delete learning memory") }
        TextButton(onClick = { nav.navigate("archive") }) { Text("Archive of the earlier AI version") }
        Muted("No account, no analytics, no sync and no internet permission: the app cannot send anything anywhere. Links to resources open in your browser only when you tap them.")

        SectionTitle("About")
        Muted("Offline Business Academy ${app.versionName}. Content: levels are released one at a time; each level's card shows how many chapters are complete. Spec, architecture and migration notes are in the GitHub repo under academy/.")
    }

    backupMsg?.let { msg ->
        AlertDialog(onDismissRequest = { backupMsg = null }, title = { Text("Backup") }, text = { Text(msg) },
            confirmButton = { TextButton(onClick = { backupMsg = null }) { Text("OK") } })
    }
    restoreCheck?.let { ok ->
        AlertDialog(
            onDismissRequest = { restoreCheck = null },
            title = { Text("Restore this backup?") },
            text = {
                Text("Created ${dateTime(ok.createdAt)} (app ${ok.appVersion}). Checksum verified.\n\n" +
                    ok.counts.filter { it.value > 0 }.entries.joinToString("\n") { "${it.key}: ${it.value}" } +
                    "\n\nThis REPLACES everything currently in the app. Create a backup of the current data first if you might need it.")
            },
            confirmButton = {
                TextButton(onClick = {
                    restoreCheck = null
                    scope.launch {
                        backupMsg = runCatching { app.backup.restore(ok) }.fold({ "Restore complete." }, { "Restore failed, nothing was changed: ${it.message}" })
                        Reminders.schedule(context)
                    }
                }) { Text("Replace my data") }
            },
            dismissButton = { TextButton(onClick = { restoreCheck = null }) { Text("Cancel") } },
        )
    }
}

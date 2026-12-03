package com.rithik.englishmastery.ui.screens

import android.Manifest
import android.app.TimePickerDialog
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.rithik.englishmastery.BuildConfig
import com.rithik.englishmastery.core.engine.MasteryPolicy
import com.rithik.englishmastery.data.AppSettings
import com.rithik.englishmastery.data.BackupPreview
import com.rithik.englishmastery.ui.appContainer
import com.rithik.englishmastery.ui.onMain
import com.rithik.englishmastery.ui.components.*
import com.rithik.englishmastery.ui.theme.Palette
import com.rithik.englishmastery.work.Reminders
import kotlinx.coroutines.launch
import java.io.File
import java.text.DateFormat
import java.util.Date

@Composable
fun SettingsScreen(nav: (String) -> Unit, onBack: () -> Unit, onReset: () -> Unit) {
    val ctx = LocalContext.current
    val c = appContainer()
    val repo = c.repository
    val scope = rememberCoroutineScope()
    val s by repo.settings.settings.collectAsState(initial = AppSettings())
    val recordings by repo.recordings.collectAsState(initial = emptyList())
    var message by remember { mutableStateOf<String?>(null) }
    var preview by remember { mutableStateOf<BackupPreview?>(null) }
    var confirmReset by remember { mutableStateOf(false) }
    var resetText by remember { mutableStateOf("") }
    var confirmRecordings by remember { mutableStateOf(false) }
    var safetyToRestore by remember { mutableStateOf<File?>(null) }

    val createBackup = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/zip")) { uri ->
        if (uri != null) scope.launch {
            message = runCatching { ctx.contentResolver.openOutputStream(uri)!!.use { c.backup.writeBackup(it) }; "Backup saved." }
                .getOrElse { "Backup failed: ${it.message}" }
        }
    }
    val openBackup = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) scope.launch {
            runCatching { c.backup.preview(ctx.contentResolver.openInputStream(uri)!!) }
                .onSuccess { preview = it }.onFailure { message = it.message ?: "This file could not be read." }
        }
    }
    val exportMistakes = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("text/csv")) { uri ->
        if (uri != null) scope.launch {
            message = runCatching { ctx.contentResolver.openOutputStream(uri)!!.use { c.backup.exportMistakesCsv(it) }; "Mistakes exported." }.getOrElse { "Export failed: ${it.message}" }
        }
    }
    val exportReport = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("text/plain")) { uri ->
        if (uri != null) scope.launch {
            message = runCatching { ctx.contentResolver.openOutputStream(uri)!!.use { c.backup.exportProgressReport(it) }; "Report exported." }.getOrElse { "Export failed: ${it.message}" }
        }
    }
    val notifPermission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (!granted) message = "Notifications are off for this app, so reminders can't be shown."
    }

    Screen("Settings", onBack) {
        message?.let { Panel(highlight = true) { Text(it) } }

        SectionTitle("Mastery")
        Panel {
            Text("Mastery threshold: ${(s.masteryThreshold * 100).toInt()}%", style = MaterialTheme.typography.titleSmall)
            Slider(
                value = s.masteryThreshold, onValueChange = { v -> scope.launch { repo.settings.update { it.copy(masteryThreshold = (Math.round(v * 20) / 20f)) } } },
                valueRange = MasteryPolicy.MIN_THRESHOLD.toFloat()..MasteryPolicy.MAX_THRESHOLD.toFloat(), steps = 6,
            )
            Muted("Applies to objective skills (grammar, sentences, vocabulary, reading). Speaking and organizing use a threshold 10 points lower because they are partly self-rated, and they need more evidence before they count. 80% is recommended.")
        }

        SectionTitle("Daily programme")
        Panel {
            KeyValue("Daily target", "${s.dailyGoalMinutes} minutes")
            Text("Weekly target: ${s.weeklyTargetDays} days", style = MaterialTheme.typography.titleSmall)
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                (3..7).forEach { d -> ToggleChip("$d", s.weeklyTargetDays == d) { scope.launch { repo.settings.update { it.copy(weeklyTargetDays = d) } } } }
            }
            Muted("Sentence 15 · Organizing 15 · Grammar 10 · Speaking 15 · Mistake revision 5. Vocabulary and reading are woven in.")
        }

        SectionTitle("Revision reminders")
        Panel {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("Daily reminder", style = MaterialTheme.typography.titleSmall)
                    Muted("At %02d:%02d, only if today's training isn't finished.".format(s.reminderHour, s.reminderMinute))
                }
                Switch(checked = s.remindersEnabled, onCheckedChange = { on ->
                    scope.launch {
                        repo.settings.update { it.copy(remindersEnabled = on) }
                        if (on) {
                            if (Build.VERSION.SDK_INT >= 33) notifPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
                            Reminders.schedule(ctx, s.reminderHour, s.reminderMinute)
                        } else Reminders.cancel(ctx)
                    }
                })
            }
            SmallTextButton("Change time") {
                TimePickerDialog(ctx, { _, h, m ->
                    scope.launch {
                        repo.settings.update { it.copy(reminderHour = h, reminderMinute = m) }
                        if (s.remindersEnabled) Reminders.schedule(ctx, h, m)
                    }
                }, s.reminderHour, s.reminderMinute, true).show()
            }
        }

        SectionTitle("Backup and restore")
        Panel {
            Muted("Backups are versioned ZIP files you save wherever you like (for example in Downloads). Nothing is uploaded.")
            PrimaryButton("Create backup") { createBackup.launch("english-mastery-backup-${java.text.SimpleDateFormat("yyyyMMdd", java.util.Locale.US).format(Date())}.zip") }
            SecondaryButton("Restore from backup…") { openBackup.launch(arrayOf("application/zip", "application/octet-stream", "*/*")) }
            val safety = remember(preview, message) { c.backup.safetyBackups() }
            if (safety.isNotEmpty()) {
                Muted("Safety copies (made automatically before each restore):")
                safety.forEach { f -> SmallTextButton("Undo restore: return to data from ${DateFormat.getDateTimeInstance().format(Date(f.lastModified()))}") { safetyToRestore = f } }
            }
        }

        SectionTitle("Export")
        Panel {
            SecondaryButton("Export Mistake Library (CSV)") { exportMistakes.launch("english-mastery-mistakes.csv") }
            SecondaryButton("Export progress report (text)") { exportReport.launch("english-mastery-progress.txt") }
        }

        SectionTitle("Recordings")
        Panel {
            val size = recordings.sumOf { repo.recordingFile(it).length() } / (1024.0 * 1024.0)
            KeyValue("Saved recordings", "${recordings.size} (%.1f MB)".format(size))
            Muted("Play or delete individual recordings from each speaking prompt.")
            SecondaryButton("Delete all recordings", enabled = recordings.isNotEmpty()) { confirmRecordings = true }
        }

        SectionTitle("Assessment")
        Panel {
            SecondaryButton("Retake the placement assessment") { nav("placement") }
            Muted("Retaking updates your skill levels from the new result.")
        }

        SectionTitle("Your data")
        Panel {
            SecondaryButton("Reset all learning data…") { confirmReset = true }
            Muted("Deletes progress, mistakes, recordings, assessments and settings from this phone. Make a backup first if you might want them back.")
        }

        SectionTitle("About")
        Panel {
            KeyValue("Version", BuildConfig.VERSION_NAME)
            Muted("Fully offline. No internet permission, no account, no subscription, no advertising and no analytics. Speech transcription uses only Android's on-device recogniser, where available.")
            Muted("CEFR estimates are educational and not official certification.")
        }
    }

    preview?.let { p ->
        AlertDialog(
            onDismissRequest = { preview = null },
            title = { Text("Restore this backup?") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Created ${DateFormat.getDateTimeInstance().format(Date(p.manifest.createdAt))} with version ${p.manifest.appVersion}.")
                    Text(p.manifest.counts.entries.joinToString { "${it.value} ${it.key}" })
                    Text("${p.recordingFiles} recording file(s).")
                    Text("This replaces ALL current progress on this phone. A safety copy of your current data will be saved first, so you can undo this from Settings.", color = Palette.Amber)
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    preview = null
                    scope.launch {
                        message = runCatching { c.backup.restore(p); "Backup restored. A safety copy of your previous data was kept." }
                            .getOrElse { "Restore failed, nothing was changed: ${it.message}" }
                    }
                }) { Text("Replace and restore") }
            },
            dismissButton = { TextButton(onClick = { preview = null }) { Text("Cancel") } },
        )
    }
    safetyToRestore?.let { f ->
        AlertDialog(
            onDismissRequest = { safetyToRestore = null },
            title = { Text("Return to the safety copy?") },
            text = { Text("This replaces your current data with the copy saved on ${DateFormat.getDateTimeInstance().format(Date(f.lastModified()))}.") },
            confirmButton = { TextButton(onClick = {
                safetyToRestore = null
                scope.launch { message = runCatching { c.backup.restoreSafety(f); "Safety copy restored." }.getOrElse { "Restore failed: ${it.message}" } }
            }) { Text("Restore") } },
            dismissButton = { TextButton(onClick = { safetyToRestore = null }) { Text("Cancel") } },
        )
    }
    if (confirmRecordings) AlertDialog(
        onDismissRequest = { confirmRecordings = false },
        title = { Text("Delete all recordings?") },
        text = { Text("All ${recordings.size} audio recordings and their transcripts will be deleted. Your speaking self-assessment results are kept.") },
        confirmButton = { TextButton(onClick = { confirmRecordings = false; scope.launch { repo.deleteAllRecordings(); message = "Recordings deleted." } }) { Text("Delete") } },
        dismissButton = { TextButton(onClick = { confirmRecordings = false }) { Text("Cancel") } },
    )
    if (confirmReset) AlertDialog(
        onDismissRequest = { confirmReset = false; resetText = "" },
        title = { Text("Reset all data?") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("This permanently deletes everything this app has stored. Type RESET to confirm.")
                OutlinedTextField(resetText, { resetText = it }, singleLine = true)
            }
        },
        confirmButton = {
            TextButton(enabled = resetText.trim() == "RESET", onClick = {
                confirmReset = false; resetText = ""
                scope.launch { Reminders.cancel(ctx); repo.resetAll(); onMain { onReset() } }
            }) { Text("Delete everything") }
        },
        dismissButton = { TextButton(onClick = { confirmReset = false; resetText = "" }) { Text("Cancel") } },
    )
}

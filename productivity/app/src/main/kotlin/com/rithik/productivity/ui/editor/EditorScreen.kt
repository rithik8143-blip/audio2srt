@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)

package com.rithik.productivity.ui.editor

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Archive
import androidx.compose.material.icons.rounded.CalendarToday
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rithik.productivity.core.model.PeriodType
import com.rithik.productivity.core.model.Priority
import com.rithik.productivity.core.model.TrackingType
import com.rithik.productivity.ui.components.AppCard
import com.rithik.productivity.ui.components.Format
import com.rithik.productivity.ui.components.SectionTitle
import com.rithik.productivity.ui.theme.Tokens
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneOffset

@Composable
fun EditorScreen(
    vm: EditorViewModel,
    type: PeriodType,
    onClose: () -> Unit,
    requestNotificationPermission: () -> Unit,
) {
    val s by vm.state.collectAsStateWithLifecycle()
    var confirm by remember { mutableStateOf<String?>(null) }
    var showDate by remember { mutableStateOf(false) }
    var showTime by remember { mutableStateOf(false) }

    LaunchedEffect(s.done) { if (s.done) onClose() }

    val noun = when (type) { PeriodType.DAILY -> "daily task"; PeriodType.WEEKLY -> "weekly task"; PeriodType.MONTHLY -> "monthly objective" }
    Scaffold(
        containerColor = Tokens.colors.background,
        topBar = {
            TopAppBar(
                title = { Text(if (s.isEdit) "Edit $noun" else "New $noun") },
                navigationIcon = { IconButton(onClick = onClose) { Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Back") } },
                actions = { TextButton(onClick = vm::save, enabled = !s.saving && !s.loading, modifier = Modifier.testTag("save-top")) { Text("Save") } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Tokens.colors.background),
            )
        },
    ) { pad ->
        Column(
            Modifier.fillMaxSize().padding(pad).imePadding().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            AppCard(Modifier.fillMaxWidth()) {
                OutlinedTextField(
                    value = s.title, onValueChange = { v -> vm.edit { it.copy(title = v.take(120)) } },
                    label = { Text("Task name *") }, singleLine = true,
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
                    modifier = Modifier.fillMaxWidth().testTag("field-title"),
                )
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(
                    value = s.description, onValueChange = { v -> vm.edit { it.copy(description = v.take(1000)) } },
                    label = { Text("Description (optional)") }, minLines = 2, maxLines = 5,
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
                    modifier = Modifier.fillMaxWidth().testTag("field-description"),
                )
            }

            SectionTitle("Tracking")
            AppCard(Modifier.fillMaxWidth()) {
                SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                    SegmentedButton(
                        selected = s.tracking == TrackingType.CHECKBOX, onClick = { vm.edit { it.copy(tracking = TrackingType.CHECKBOX) } },
                        shape = SegmentedButtonDefaults.itemShape(0, 2), modifier = Modifier.testTag("type-checkbox"),
                    ) { Text("Checkbox") }
                    SegmentedButton(
                        selected = s.tracking == TrackingType.NUMERICAL, onClick = { vm.edit { it.copy(tracking = TrackingType.NUMERICAL) } },
                        shape = SegmentedButtonDefaults.itemShape(1, 2), modifier = Modifier.testTag("type-numerical"),
                    ) { Text("Number target", maxLines = 1) }
                }
                AnimatedVisibility(s.tracking == TrackingType.NUMERICAL) {
                    Column {
                        Spacer(Modifier.height(14.dp))
                        OutlinedTextField(
                            value = s.targetText, onValueChange = { v -> vm.edit { it.copy(targetText = v.filter { ch -> ch.isDigit() || ch == '.' || ch == ',' }.take(12)) } },
                            label = { Text("Target *") }, singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            modifier = Modifier.fillMaxWidth().testTag("field-target"),
                        )
                        Spacer(Modifier.height(10.dp))
                        Text("Unit", style = MaterialTheme.typography.labelMedium, color = Tokens.colors.textSecondary)
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            PRESET_UNITS.forEach { u ->
                                FilterChip(
                                    selected = !s.customUnit && s.unit == u, onClick = { vm.edit { it.copy(unit = u, customUnit = false) } },
                                    label = { Text(u) }, modifier = Modifier.testTag("unit-$u"),
                                    colors = FilterChipDefaults.filterChipColors(selectedContainerColor = Tokens.colors.accent.copy(alpha = 0.25f)),
                                )
                            }
                            FilterChip(
                                selected = s.customUnit, onClick = { vm.edit { it.copy(customUnit = true, unit = if (it.customUnit) it.unit else "") } },
                                label = { Text("Custom…") }, modifier = Modifier.testTag("unit-custom"),
                                colors = FilterChipDefaults.filterChipColors(selectedContainerColor = Tokens.colors.accent.copy(alpha = 0.25f)),
                            )
                        }
                        if (s.customUnit) {
                            OutlinedTextField(
                                value = s.unit, onValueChange = { v -> vm.edit { it.copy(unit = v.take(24)) } },
                                label = { Text("Custom unit (e.g. km, glasses)") }, singleLine = true,
                                modifier = Modifier.fillMaxWidth().testTag("field-unit"),
                            )
                        }
                        if (s.isEdit) Text(
                            "Changing the target recalculates progress; recorded progress is kept.",
                            style = MaterialTheme.typography.bodySmall, color = Tokens.colors.textSecondary, modifier = Modifier.padding(top = 8.dp),
                        )
                    }
                }
            }

            SectionTitle("Priority")
            AppCard(Modifier.fillMaxWidth()) {
                SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                    Priority.entries.forEachIndexed { i, p ->
                        SegmentedButton(
                            selected = s.priority == p, onClick = { vm.edit { it.copy(priority = p) } },
                            shape = SegmentedButtonDefaults.itemShape(i, Priority.entries.size), modifier = Modifier.testTag("priority-${p.name}"),
                        ) { Text(p.name.lowercase().replaceFirstChar { c -> c.uppercase() }, maxLines = 1) }
                    }
                }
            }

            SectionTitle("Reminder")
            AppCard(Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("Remind me", style = MaterialTheme.typography.titleSmall)
                        Text("Only reminders you set here are ever sent.", style = MaterialTheme.typography.bodySmall, color = Tokens.colors.textSecondary)
                    }
                    Switch(
                        checked = s.reminderOn,
                        onCheckedChange = { on -> vm.edit { it.copy(reminderOn = on) }; if (on) requestNotificationPermission() },
                        modifier = Modifier.testTag("reminder-switch"),
                    )
                }
                AnimatedVisibility(s.reminderOn) {
                    Column {
                        Spacer(Modifier.height(12.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            if (type != PeriodType.DAILY) {
                                OutlinedButton(onClick = { showDate = true }, shape = RoundedCornerShape(12.dp)) {
                                    Icon(Icons.Rounded.CalendarToday, null); Spacer(Modifier.width(6.dp)); Text(Format.shortDate(s.reminderDate))
                                }
                            }
                            OutlinedButton(onClick = { showTime = true }, shape = RoundedCornerShape(12.dp), modifier = Modifier.testTag("reminder-time")) {
                                Icon(Icons.Rounded.Schedule, null); Spacer(Modifier.width(6.dp)); Text(Format.time(s.reminderTime))
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                "Repeat for every new ${when (type) { PeriodType.DAILY -> "day"; PeriodType.WEEKLY -> "week"; PeriodType.MONTHLY -> "month" }}",
                                style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f),
                            )
                            Switch(checked = s.reminderRepeats, onCheckedChange = { r -> vm.edit { it.copy(reminderRepeats = r) } })
                        }
                    }
                }
            }

            if (s.errors.isNotEmpty()) {
                Column(Modifier.testTag("editor-errors")) {
                    s.errors.forEach { Text("• $it", color = Tokens.colors.danger, style = MaterialTheme.typography.bodyMedium) }
                }
            }

            Button(
                onClick = vm::save, enabled = !s.saving && !s.loading,
                modifier = Modifier.fillMaxWidth().height(52.dp).testTag("save"),
                shape = RoundedCornerShape(16.dp), colors = ButtonDefaults.buttonColors(containerColor = Tokens.colors.accent),
            ) { Text(if (s.isEdit) "Save changes" else "Add task") }

            if (s.isEdit) {
                Text(
                    "Edits apply to ${Format.periodNoun(type)} and future periods. Past records keep their original name and target.",
                    style = MaterialTheme.typography.bodySmall, color = Tokens.colors.textSecondary,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    if (!s.archived) OutlinedButton(onClick = { confirm = "archive" }, modifier = Modifier.weight(1f).testTag("archive")) {
                        Icon(Icons.Rounded.Archive, null); Spacer(Modifier.width(6.dp)); Text("Archive")
                    }
                    OutlinedButton(
                        onClick = { confirm = "delete" }, modifier = Modifier.weight(1f).testTag("delete"),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Tokens.colors.danger),
                    ) { Icon(Icons.Rounded.DeleteOutline, null); Spacer(Modifier.width(6.dp)); Text("Delete") }
                }
            }
            Spacer(Modifier.height(24.dp))
        }
    }

    confirm?.let { what ->
        AlertDialog(
            onDismissRequest = { confirm = null },
            title = { Text(if (what == "archive") "Archive task?" else "Delete task?") },
            text = {
                Text(
                    if (what == "archive") "It stops appearing in new periods. History is kept and you can restore it from Settings → Archived tasks."
                    else "It stops appearing in new periods and is removed from your lists. Your history and statistics are kept.",
                )
            },
            confirmButton = {
                TextButton(onClick = { confirm = null; if (what == "archive") vm.archive() else vm.delete() }, modifier = Modifier.testTag("confirm")) {
                    Text(if (what == "archive") "Archive" else "Delete", color = if (what == "delete") Tokens.colors.danger else Tokens.colors.accent)
                }
            },
            dismissButton = { TextButton(onClick = { confirm = null }) { Text("Cancel") } },
            containerColor = Tokens.colors.surface,
        )
    }

    if (showDate) {
        val period = vm.period
        val toUtc = { d: LocalDate -> d.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli() }
        val state = rememberDatePickerState(
            initialSelectedDateMillis = toUtc(s.reminderDate),
            selectableDates = object : SelectableDates {
                override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                    val d = Instant.ofEpochMilli(utcTimeMillis).atZone(ZoneOffset.UTC).toLocalDate()
                    return d in period && !d.isBefore(LocalDate.now())
                }
            },
        )
        DatePickerDialog(
            onDismissRequest = { showDate = false },
            confirmButton = {
                TextButton(onClick = {
                    state.selectedDateMillis?.let { ms -> vm.edit { it.copy(reminderDate = Instant.ofEpochMilli(ms).atZone(ZoneOffset.UTC).toLocalDate()) } }
                    showDate = false
                }) { Text("OK") }
            },
            dismissButton = { TextButton(onClick = { showDate = false }) { Text("Cancel") } },
        ) { DatePicker(state) }
    }

    if (showTime) {
        val state = rememberTimePickerState(s.reminderTime.hour, s.reminderTime.minute, is24Hour = false)
        AlertDialog(
            onDismissRequest = { showTime = false },
            title = { Text("Reminder time") },
            text = { TimePicker(state) },
            confirmButton = {
                TextButton(onClick = { vm.edit { it.copy(reminderTime = LocalTime.of(state.hour, state.minute)) }; showTime = false }, modifier = Modifier.testTag("time-ok")) { Text("OK") }
            },
            dismissButton = { TextButton(onClick = { showTime = false }) { Text("Cancel") } },
            containerColor = Tokens.colors.surface,
        )
    }
}

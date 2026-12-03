package com.rithik.productivity.ui.tasks

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.DragIndicator
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rithik.productivity.core.model.PeriodType
import com.rithik.productivity.core.model.Priority
import com.rithik.productivity.core.model.TaskItem
import com.rithik.productivity.core.model.TrackingType
import com.rithik.productivity.ui.components.AppCard
import com.rithik.productivity.ui.components.Dot
import com.rithik.productivity.ui.components.EmptyState
import com.rithik.productivity.ui.components.Format
import com.rithik.productivity.ui.components.LinearBar
import com.rithik.productivity.ui.components.ProgressRing
import com.rithik.productivity.ui.components.StatPill
import com.rithik.productivity.ui.components.Tag
import com.rithik.productivity.ui.theme.Tokens
import com.rithik.productivity.ui.theme.priorityColor

@Composable
fun PeriodScreen(
    vm: PeriodViewModel,
    snackbar: SnackbarHostState,
    onAdd: () -> Unit,
    onOpen: (TaskItem) -> Unit,
    contentPadding: PaddingValues,
) {
    val state by vm.state.collectAsStateWithLifecycle()
    var amountFor by remember { mutableStateOf<TaskItem?>(null) }

    LaunchedEffect(vm) {
        vm.events.collect { e ->
            when (e) {
                is UiEvent.Message -> {
                    snackbar.currentSnackbarData?.dismiss()
                    val r = snackbar.showSnackbar(e.text, e.undoLabel, withDismissAction = false, duration = SnackbarDuration.Short)
                    if (r == SnackbarResult.ActionPerformed) e.undo?.let(vm::runUndo)
                }
            }
        }
    }

    // Local copy of the order so drag-and-drop feels instant; resets whenever the database emits.
    var ordered by remember(state.tasks) { mutableStateOf(state.tasks) }
    val listState = rememberLazyListState()
    val reorder = remember(listState) { ReorderState(listState) }
    reorder.onMove = { fromKey, toKey ->
        val from = ordered.indexOfFirst { it.recordId == fromKey }
        val to = ordered.indexOfFirst { it.recordId == toKey }
        if (from >= 0 && to >= 0) ordered = ordered.toMutableList().apply { add(to, removeAt(from)) }
    }
    reorder.onEnd = { if (ordered.map { it.recordId } != state.tasks.map { it.recordId }) vm.reorder(ordered.map { it.definitionId }) }

    LazyColumn(
        state = listState,
        modifier = Modifier.fillMaxSize().testTag("task-list-${vm.type.name.lowercase()}"),
        contentPadding = PaddingValues(
            start = 16.dp, end = 16.dp,
            top = contentPadding.calculateTopPadding() + 4.dp,
            bottom = contentPadding.calculateBottomPadding() + 96.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        item(key = "header") { PeriodHeader(state) }
        item(key = "progress") { ProgressCard(state) }
        if (!state.loading && ordered.isEmpty()) {
            item(key = "empty") {
                EmptyState(
                    title = "No tasks added yet.",
                    message = when (vm.type) {
                        PeriodType.DAILY -> "Start by adding something you want to accomplish today."
                        PeriodType.WEEKLY -> "Add something you want to achieve this week."
                        PeriodType.MONTHLY -> "Add an objective you want to reach this month."
                    },
                    actionLabel = "Add Task",
                    onAction = onAdd,
                )
            }
        } else if (ordered.isNotEmpty()) {
            item(key = "list-title") {
                Text(
                    "${ordered.size} ${if (ordered.size == 1) "task" else "tasks"} · hold ⠿ to reorder",
                    style = MaterialTheme.typography.labelMedium, color = Tokens.colors.textSecondary,
                    modifier = Modifier.padding(start = 4.dp, top = 6.dp),
                )
            }
        }
        items(ordered, key = { it.recordId }) { item ->
            val dragging = reorder.draggingKey == item.recordId
            Box(
                Modifier
                    .then(if (dragging) Modifier.zIndex(1f).graphicsLayer { translationY = reorder.dragOffset; scaleX = 1.02f; scaleY = 1.02f } else Modifier.animateItem())
            ) {
                TaskCard(
                    item = item,
                    onToggle = { vm.toggle(item) },
                    onStep = { vm.step(item, it) },
                    onValueClick = { amountFor = item },
                    onOpen = { onOpen(item) },
                    dragHandle = Modifier.reorderHandle(reorder, item.recordId),
                    lifted = dragging,
                )
            }
        }
    }

    amountFor?.let { item ->
        ProgressAmountDialog(item, onDismiss = { amountFor = null }, onAdd = { vm.addAmount(item, it); amountFor = null }, onSet = { vm.setTotal(item, it); amountFor = null })
    }
}

// ------------------------------------------------------------------------------------------ header

@Composable
private fun PeriodHeader(s: PeriodUiState) {
    val k = s.key
    Column(Modifier.fillMaxWidth().padding(start = 4.dp, top = 4.dp, bottom = 4.dp)) {
        when (k.type) {
            PeriodType.DAILY -> {
                Text(Format.greeting(s.hour), style = MaterialTheme.typography.labelLarge, color = Tokens.colors.accent)
                Text(Format.weekday(k.start), style = MaterialTheme.typography.displaySmall, color = Tokens.colors.textPrimary, modifier = Modifier.testTag("header-title"))
                Text(Format.fullDate(k.start), style = MaterialTheme.typography.bodyLarge, color = Tokens.colors.textSecondary)
            }
            PeriodType.WEEKLY -> {
                Text("Week ${Format.weekNumber(k)}", style = MaterialTheme.typography.labelLarge, color = Tokens.colors.accent)
                Text("This Week", style = MaterialTheme.typography.displaySmall, color = Tokens.colors.textPrimary, modifier = Modifier.testTag("header-title"))
                Text(Format.weekRange(k), style = MaterialTheme.typography.bodyLarge, color = Tokens.colors.textSecondary)
            }
            PeriodType.MONTHLY -> {
                Text("Monthly objectives", style = MaterialTheme.typography.labelLarge, color = Tokens.colors.accent)
                Text(Format.month(k.start), style = MaterialTheme.typography.displaySmall, color = Tokens.colors.textPrimary, modifier = Modifier.testTag("header-title"))
                val left = java.time.temporal.ChronoUnit.DAYS.between(java.time.LocalDate.now(), k.end) + 1
                Text("$left ${if (left == 1L) "day" else "days"} left", style = MaterialTheme.typography.bodyLarge, color = Tokens.colors.textSecondary)
            }
        }
    }
}

@Composable
private fun ProgressCard(s: PeriodUiState) {
    val sum = s.summary
    val title = when (s.key.type) { PeriodType.DAILY -> "Today's Progress"; PeriodType.WEEKLY -> "Weekly Progress"; PeriodType.MONTHLY -> "Monthly Progress" }
    AppCard(Modifier.fillMaxWidth().testTag("progress-card")) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            ProgressRing(fraction = sum.completionPercent?.let { (it / 100).toFloat() }) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(Format.pct(sum.completionPercent), style = MaterialTheme.typography.headlineSmall, color = Tokens.colors.textPrimary, modifier = Modifier.testTag("progress-percent"))
                    Text(if (sum.isEmpty) "no tasks" else "done", style = MaterialTheme.typography.labelSmall, color = Tokens.colors.textSecondary)
                }
            }
            Spacer(Modifier.width(18.dp))
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium, color = Tokens.colors.textPrimary)
                Text(
                    if (sum.isEmpty) "Nothing planned yet" else "${sum.completed} / ${sum.total} completed",
                    style = MaterialTheme.typography.bodyMedium, color = Tokens.colors.textSecondary,
                    modifier = Modifier.testTag("progress-count"),
                )
                Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                    StatPill("Total", "${sum.total}")
                    StatPill("Done", "${sum.completed}", color = Tokens.colors.success)
                    StatPill("Left", "${sum.remaining}", color = if (sum.remaining > 0) Tokens.colors.warning else Tokens.colors.textPrimary)
                }
            }
        }
        // Checkbox and numerical progress are shown separately when both exist (combining could mislead).
        if (sum.checkboxTotal > 0 && sum.numericalTotal > 0 || s.streak != null && s.streak.current + s.streak.best > 0) {
            Spacer(Modifier.height(14.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                if (sum.checkboxTotal > 0 && sum.numericalTotal > 0) {
                    Tag("Checklist ${sum.checkboxCompleted}/${sum.checkboxTotal}", Tokens.colors.accent)
                    Tag("Targets ${Format.pct(sum.numericalAchievement)}", Tokens.colors.success)
                }
                s.streak?.takeIf { it.current + it.best > 0 }?.let {
                    Tag("${it.current}-day streak", Tokens.colors.warning, icon = Icons.Rounded.LocalFireDepartment)
                }
            }
        } else if (sum.numericalTotal > 0) {
            Spacer(Modifier.height(14.dp))
            Tag("Target achievement ${Format.pct(sum.numericalAchievement)}", Tokens.colors.success)
        }
    }
}

// ------------------------------------------------------------------------------------------ task card

@Composable
fun TaskCard(
    item: TaskItem,
    onToggle: () -> Unit,
    onStep: (Int) -> Unit,
    onValueClick: () -> Unit,
    onOpen: () -> Unit,
    dragHandle: Modifier?,
    lifted: Boolean = false,
    readOnly: Boolean = false,
) {
    val c = Tokens.colors
    val border by animateColorAsState(if (lifted) c.accent else c.divider.copy(alpha = 0.7f), label = "border")
    Column(
        Modifier
            .fillMaxWidth()
            .clip(Tokens.cardShape)
            .background(if (lifted) c.surface else c.card)
            .border(1.dp, border, Tokens.cardShape)
            .clickable(onClick = onOpen)
            .testTag("task-${item.title}")
            .padding(start = 14.dp, end = 6.dp, top = 12.dp, bottom = 12.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            when (item.trackingType) {
                TrackingType.CHECKBOX -> CheckCircle(item.isCompleted, enabled = !readOnly, onClick = onToggle, label = item.title)
                TrackingType.NUMERICAL -> ProgressRing(item.fraction.toFloat(), size = 34.dp, stroke = 4.dp) {
                    if (item.isCompleted) Icon(Icons.Rounded.Check, null, Modifier.size(16.dp), tint = c.success)
                }
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (item.priority != Priority.NONE) { Dot(priorityColor(item.priority)); Spacer(Modifier.width(6.dp)) }
                    Text(
                        item.title, style = MaterialTheme.typography.titleMedium,
                        color = if (item.isCompleted && item.trackingType == TrackingType.CHECKBOX) c.textSecondary else c.textPrimary,
                        textDecoration = if (item.isCompleted && item.trackingType == TrackingType.CHECKBOX) TextDecoration.LineThrough else null,
                        maxLines = 2, overflow = TextOverflow.Ellipsis,
                    )
                }
                val meta = buildList {
                    if (item.trackingType == TrackingType.NUMERICAL && item.target != null) add("${Format.num(item.progress)} / ${Format.withUnit(item.target!!, item.unit)}")
                    if (item.priority != Priority.NONE) add(item.priority.name.lowercase().replaceFirstChar { it.uppercase() })
                }
                if (meta.isNotEmpty() || item.reminderAt != null) {
                    Spacer(Modifier.height(2.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(meta.joinToString("  ·  "), style = MaterialTheme.typography.bodySmall, color = c.textSecondary,
                            modifier = Modifier.clickable(enabled = item.trackingType == TrackingType.NUMERICAL && !readOnly, onClick = onValueClick).testTag("value-${item.title}"))
                        item.reminderAt?.let {
                            if (meta.isNotEmpty()) Spacer(Modifier.width(8.dp))
                            Icon(Icons.Rounded.NotificationsActive, "Reminder", Modifier.size(13.dp), tint = c.accent)
                            Spacer(Modifier.width(3.dp))
                            Text(Format.time(it.toLocalTime()), style = MaterialTheme.typography.bodySmall, color = c.accent)
                        }
                    }
                }
            }
            if (item.trackingType == TrackingType.NUMERICAL && !readOnly) {
                StepButton(Icons.Rounded.Remove, "Decrease ${item.title}", enabled = item.progress > 0) { onStep(-1) }
                Spacer(Modifier.width(4.dp))
                StepButton(Icons.Rounded.Add, "Increase ${item.title}", enabled = true) { onStep(1) }
            }
            if (dragHandle != null) {
                Icon(Icons.Rounded.DragIndicator, "Reorder ${item.title}", tint = c.textSecondary,
                    modifier = dragHandle.padding(horizontal = 6.dp, vertical = 8.dp).size(22.dp))
            } else Spacer(Modifier.width(8.dp))
        }
        if (item.trackingType == TrackingType.NUMERICAL) {
            Spacer(Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(end = 8.dp)) {
                LinearBar(item.fraction.toFloat(), Modifier.weight(1f))
                Spacer(Modifier.width(10.dp))
                Text(Format.pct(com.rithik.productivity.core.model.ProgressMath.fraction(item.progress, item.target) * 100), style = MaterialTheme.typography.labelMedium, color = c.textSecondary)
            }
        }
    }
}

@Composable
private fun StepButton(icon: androidx.compose.ui.graphics.vector.ImageVector, desc: String, enabled: Boolean, onClick: () -> Unit) {
    FilledTonalIconButton(
        onClick = onClick, enabled = enabled, modifier = Modifier.size(34.dp).semantics { contentDescription = desc },
        colors = IconButtonDefaults.filledTonalIconButtonColors(containerColor = Tokens.colors.surface, contentColor = Tokens.colors.textPrimary),
    ) { Icon(icon, null, Modifier.size(18.dp)) }
}

@Composable
fun CheckCircle(checked: Boolean, enabled: Boolean, onClick: () -> Unit, label: String) {
    val c = Tokens.colors
    val fill by animateColorAsState(if (checked) c.success else androidx.compose.ui.graphics.Color.Transparent, label = "fill")
    val scale by animateFloatAsState(if (checked) 1f else 0.6f, label = "check")
    Box(
        Modifier
            .size(30.dp)
            .clip(CircleShape)
            .background(fill)
            .border(2.dp, if (checked) c.success else c.textSecondary.copy(alpha = 0.6f), CircleShape)
            .clickable(enabled = enabled, onClick = onClick)
            .semantics { contentDescription = "Complete $label"; stateDescription = if (checked) "Completed" else "Not completed" }
            .testTag("check-$label"),
        contentAlignment = Alignment.Center,
    ) {
        if (checked) Icon(Icons.Rounded.Check, null, Modifier.size(18.dp).graphicsLayer { scaleX = scale; scaleY = scale }, tint = androidx.compose.ui.graphics.Color.White)
    }
}

// ------------------------------------------------------------------------------------------ dialogs

@Composable
fun ProgressAmountDialog(item: TaskItem, onDismiss: () -> Unit, onAdd: (Double) -> Unit, onSet: (Double) -> Unit) {
    var text by remember { mutableStateOf("") }
    val value = text.replace(',', '.').toDoubleOrNull()
    val valid = value != null && value.isFinite() && value >= 0
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(item.title) },
        text = {
            Column {
                Text("Current: ${Format.num(item.progress)} / ${Format.withUnit(item.target ?: 0.0, item.unit)}", color = Tokens.colors.textSecondary)
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(
                    value = text, onValueChange = { text = it.take(12) }, singleLine = true,
                    label = { Text("Amount${item.unit?.let { " ($it)" } ?: ""}") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.fillMaxWidth().testTag("amount-field"),
                )
                Text("“Add” records a new entry. “Set total” replaces today's total with this value.", style = MaterialTheme.typography.bodySmall, color = Tokens.colors.textSecondary, modifier = Modifier.padding(top = 8.dp))
            }
        },
        confirmButton = { TextButton(onClick = { value?.let(onAdd) }, enabled = valid && value!! > 0, modifier = Modifier.testTag("amount-add")) { Text("Add") } },
        dismissButton = {
            Row {
                TextButton(onClick = { value?.let(onSet) }, enabled = valid, modifier = Modifier.testTag("amount-set")) { Text("Set total") }
                TextButton(onClick = onDismiss) { Text("Cancel") }
            }
        },
        containerColor = Tokens.colors.surface,
        shape = RoundedCornerShape(24.dp),
    )
}

// ------------------------------------------------------------------------------------------ drag & drop

class ReorderState(private val listState: LazyListState) {
    var draggingKey by mutableStateOf<String?>(null)
        private set
    var dragOffset by mutableFloatStateOf(0f)
        private set
    var onMove: (String, String) -> Unit = { _, _ -> }
    var onEnd: () -> Unit = {}

    fun start(key: String) { draggingKey = key; dragOffset = 0f }

    fun drag(dy: Float) {
        val key = draggingKey ?: return
        dragOffset += dy
        val items = listState.layoutInfo.visibleItemsInfo
        val cur = items.firstOrNull { it.key == key } ?: return
        val center = cur.offset + dragOffset + cur.size / 2f
        val target = items.firstOrNull {
            it.key != key && it.key is String && (it.key as String).contains('@') &&
                center > it.offset && center < it.offset + it.size
        } ?: return
        onMove(key, target.key as String)
        dragOffset += (cur.offset - target.offset).toFloat()
    }

    fun end() {
        if (draggingKey != null) onEnd()
        draggingKey = null; dragOffset = 0f
    }
}

@Composable
private fun Modifier.reorderHandle(state: ReorderState, key: String): Modifier {
    val haptics = LocalHapticFeedback.current
    val current by rememberUpdatedState(state)
    return this.pointerInput(key) {
        detectDragGestures(
            onDragStart = { haptics.performHapticFeedback(HapticFeedbackType.LongPress); current.start(key) },
            onDrag = { change, amount -> change.consume(); current.drag(amount.y) },
            onDragEnd = { current.end() },
            onDragCancel = { current.end() },
        )
    }
}

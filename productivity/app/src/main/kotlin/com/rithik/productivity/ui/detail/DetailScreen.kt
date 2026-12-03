package com.rithik.productivity.ui.detail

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import com.rithik.productivity.AppContainer
import com.rithik.productivity.core.model.PeriodType
import com.rithik.productivity.core.model.Priority
import com.rithik.productivity.core.model.ProgressEntry
import com.rithik.productivity.core.model.ProgressMath
import com.rithik.productivity.core.model.TaskItem
import com.rithik.productivity.core.model.TrackingType
import com.rithik.productivity.core.period.PeriodCalculator
import com.rithik.productivity.ui.components.AppCard
import com.rithik.productivity.ui.components.Format
import com.rithik.productivity.ui.components.ProgressRing
import com.rithik.productivity.ui.components.SectionTitle
import com.rithik.productivity.ui.components.Tag
import com.rithik.productivity.ui.tasks.ProgressAmountDialog
import com.rithik.productivity.ui.tasks.stepFor
import com.rithik.productivity.ui.theme.Tokens
import com.rithik.productivity.ui.theme.priorityColor
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDateTime

data class DetailState(
    val loading: Boolean = true,
    val item: TaskItem? = null,
    val entries: List<ProgressEntry> = emptyList(),
    val periodType: PeriodType = PeriodType.DAILY,
    val editable: Boolean = false,
)

class DetailViewModel(private val recordId: String, private val c: AppContainer) : ViewModel() {
    private val repo = c.repository
    private val busy = java.util.concurrent.atomic.AtomicBoolean(false)
    private val _messages = Channel<String>(Channel.BUFFERED)
    val messages = _messages.receiveAsFlow()

    val state: StateFlow<DetailState> = combine(repo.observeRecord(recordId), repo.observeProgressEntries(recordId), c.now) { item, entries, now ->
        if (item == null) DetailState(loading = false)
        else {
            val type = PeriodType.valueOf(item.periodId.substringBefore(':'))
            val current = PeriodCalculator.current(type, now, c.time.zone()).id == item.periodId
            DetailState(false, item, entries, type, current)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DetailState())

    private fun guarded(block: suspend () -> Unit) {
        if (!busy.compareAndSet(false, true)) return
        viewModelScope.launch {
            try { block() } catch (e: Exception) { _messages.send(e.message ?: "Something went wrong") } finally { busy.set(false) }
        }
    }

    fun toggle() = guarded { state.value.item?.let { repo.setCompleted(it.recordId, !it.isCompleted) } }
    fun step(sign: Int) = guarded { state.value.item?.let { repo.addProgress(it.recordId, sign * stepFor(it.target)) } }
    fun add(v: Double) = guarded { repo.addProgress(recordId, v) }
    fun setTotal(v: Double) = guarded { repo.setProgressTotal(recordId, v) }
    fun deleteEntry(id: String) = guarded { repo.deleteProgressEntry(id) }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(vm: DetailViewModel, onBack: () -> Unit, onEdit: (TaskItem, PeriodType) -> Unit) {
    val s by vm.state.collectAsStateWithLifecycle()
    var dialog by remember { mutableStateOf(false) }
    val snackbar = remember { SnackbarHostState() }
    LaunchedEffect(vm) { vm.messages.collect { snackbar.showSnackbar(it) } }

    Scaffold(
        containerColor = Tokens.colors.background,
        snackbarHost = { SnackbarHost(snackbar) },
        topBar = {
            TopAppBar(
                title = { Text("Task details") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Back") } },
                actions = {
                    val item = s.item
                    if (item != null && s.editable) IconButton(onClick = { onEdit(item, s.periodType) }, modifier = Modifier.testTag("edit")) { Icon(Icons.Rounded.Edit, "Edit task") }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Tokens.colors.background),
            )
        },
    ) { pad ->
        val item = s.item
        if (item == null) {
            if (!s.loading) Text("This task no longer exists.", Modifier.padding(pad).padding(24.dp), color = Tokens.colors.textSecondary)
            return@Scaffold
        }
        LazyColumn(
            Modifier.fillMaxSize().padding(pad),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Column {
                    Text(
                        "${s.periodType.name.lowercase().replaceFirstChar { it.uppercase() }} · ${Format.periodLabel(PeriodCalculator.periodFor(s.periodType, item.periodStart))}",
                        style = MaterialTheme.typography.labelLarge, color = Tokens.colors.accent,
                    )
                    Text(item.title, style = MaterialTheme.typography.headlineMedium, modifier = Modifier.testTag("detail-title"))
                    item.description?.let { Text(it, style = MaterialTheme.typography.bodyLarge, color = Tokens.colors.textSecondary, modifier = Modifier.padding(top = 6.dp)) }
                    Row(Modifier.padding(top = 10.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        if (item.priority != Priority.NONE) Tag("${item.priority.name.lowercase().replaceFirstChar { it.uppercase() }} priority", priorityColor(item.priority))
                        item.reminderAt?.let { Tag(Format.dateTime(it), Tokens.colors.accent, icon = Icons.Rounded.NotificationsActive) }
                        if (!s.editable) Tag("Read-only history", Tokens.colors.textSecondary, icon = Icons.Rounded.Lock)
                    }
                }
            }
            item {
                AppCard(Modifier.fillMaxWidth()) {
                    if (item.trackingType == TrackingType.CHECKBOX) CheckboxBody(item, s.editable, vm::toggle)
                    else NumericBody(item, s.editable, onStep = vm::step, onCustom = { dialog = true })
                }
            }
            if (item.trackingType == TrackingType.NUMERICAL) {
                item { SectionTitle("Progress entries") }
                if (s.entries.isEmpty()) item { Text("No progress recorded yet.", color = Tokens.colors.textSecondary) }
                items(s.entries, key = { it.id }) { e -> EntryRow(e, item.unit, s.editable) { vm.deleteEntry(e.id) } }
            }
        }
    }
    if (dialog && s.item != null) {
        ProgressAmountDialog(s.item!!, onDismiss = { dialog = false }, onAdd = { vm.add(it); dialog = false }, onSet = { vm.setTotal(it); dialog = false })
    }
}

@Composable
private fun CheckboxBody(item: TaskItem, editable: Boolean, onToggle: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        ProgressRing(if (item.isCompleted) 1f else 0f, size = 72.dp, stroke = 8.dp) {
            if (item.isCompleted) Icon(Icons.Rounded.Check, null, tint = Tokens.colors.success, modifier = Modifier.size(30.dp))
        }
        Spacer(Modifier.width(16.dp))
        Column {
            Text(if (item.isCompleted) "Completed" else "Not completed yet", style = MaterialTheme.typography.titleMedium)
            item.completedAt?.let {
                Text("at ${Format.dateTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(it), java.time.ZoneId.systemDefault()))}", color = Tokens.colors.textSecondary, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
    if (editable) {
        Spacer(Modifier.height(16.dp))
        if (item.isCompleted) OutlinedButton(onClick = onToggle, Modifier.fillMaxWidth().testTag("toggle"), shape = RoundedCornerShape(14.dp)) {
            Icon(Icons.Rounded.Close, null); Spacer(Modifier.width(6.dp)); Text("Undo completion")
        } else Button(onClick = onToggle, Modifier.fillMaxWidth().testTag("toggle"), shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = Tokens.colors.success)) {
            Icon(Icons.Rounded.Check, null); Spacer(Modifier.width(6.dp)); Text("Mark as complete")
        }
    }
}

@Composable
private fun NumericBody(item: TaskItem, editable: Boolean, onStep: (Int) -> Unit, onCustom: () -> Unit) {
    val target = item.target ?: 0.0
    Row(verticalAlignment = Alignment.CenterVertically) {
        ProgressRing(item.fraction.toFloat(), size = 120.dp, stroke = 12.dp) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(Format.num(item.progress), style = MaterialTheme.typography.headlineMedium, modifier = Modifier.testTag("detail-progress"))
                Text("of ${Format.num(target)}", style = MaterialTheme.typography.labelMedium, color = Tokens.colors.textSecondary)
            }
        }
        Spacer(Modifier.width(18.dp))
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text("Target: ${Format.withUnit(target, item.unit)}", style = MaterialTheme.typography.titleSmall)
            Text("Remaining: ${Format.withUnit(item.remaining ?: 0.0, item.unit)}", style = MaterialTheme.typography.bodyMedium, color = Tokens.colors.textSecondary)
            Text("Completion: ${Format.pctPrecise(ProgressMath.percent(item.progress, item.target))}", style = MaterialTheme.typography.bodyMedium, color = Tokens.colors.textSecondary, modifier = Modifier.testTag("detail-percent"))
            if (item.isCompleted) Tag("Target reached", Tokens.colors.success, icon = Icons.Rounded.Check)
        }
    }
    if (editable) {
        Spacer(Modifier.height(16.dp))
        HorizontalDivider(color = Tokens.colors.divider)
        Spacer(Modifier.height(12.dp))
        val step = Format.num(stepFor(item.target))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { onStep(-1) }, enabled = item.progress > 0, modifier = Modifier.weight(1f).testTag("minus"), shape = RoundedCornerShape(14.dp)) {
                Icon(Icons.Rounded.Remove, null); Text(step)
            }
            OutlinedButton(onClick = { onStep(1) }, modifier = Modifier.weight(1f).testTag("plus"), shape = RoundedCornerShape(14.dp)) {
                Icon(Icons.Rounded.Add, null); Text(step)
            }
            Button(onClick = onCustom, modifier = Modifier.weight(1.3f).testTag("custom"), shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = Tokens.colors.accent)) {
                Text("Enter value")
            }
        }
    }
}

@Composable
private fun EntryRow(e: ProgressEntry, unit: String?, editable: Boolean, onDelete: () -> Unit) {
    AppCard(Modifier.fillMaxWidth(), contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text((if (e.amount >= 0) "+" else "−") + Format.withUnit(kotlin.math.abs(e.amount), unit), style = MaterialTheme.typography.titleSmall,
                    color = if (e.amount >= 0) Tokens.colors.success else Tokens.colors.warning)
                Text(
                    Format.dateTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(e.recordedAt), java.time.ZoneId.systemDefault())) + (e.note?.let { " · $it" } ?: ""),
                    style = MaterialTheme.typography.bodySmall, color = Tokens.colors.textSecondary,
                )
            }
            if (editable) IconButton(onClick = onDelete) { Icon(Icons.Rounded.Close, "Remove entry", tint = Tokens.colors.textSecondary) }
        }
    }
}

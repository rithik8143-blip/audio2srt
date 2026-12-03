package com.rithik.productivity.ui.editor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rithik.productivity.AppContainer
import com.rithik.productivity.core.model.PeriodType
import com.rithik.productivity.core.model.Priority
import com.rithik.productivity.core.model.TaskDraft
import com.rithik.productivity.core.model.TrackingType
import com.rithik.productivity.core.period.PeriodCalculator
import com.rithik.productivity.core.period.PeriodKey
import com.rithik.productivity.ui.components.Format
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

val PRESET_UNITS = listOf("minutes", "hours", "sessions", "pages", "repetitions")

data class EditorState(
    val loading: Boolean = true,
    val isEdit: Boolean = false,
    val title: String = "",
    val description: String = "",
    val tracking: TrackingType = TrackingType.CHECKBOX,
    val targetText: String = "",
    val unit: String = "minutes",
    val customUnit: Boolean = false,
    val priority: Priority = Priority.NONE,
    val reminderOn: Boolean = false,
    val reminderDate: LocalDate = LocalDate.now(),
    val reminderTime: LocalTime = LocalTime.of(9, 0),
    val reminderRepeats: Boolean = false,
    val errors: List<String> = emptyList(),
    val saving: Boolean = false,
    val done: Boolean = false,
    val archived: Boolean = false,
    val originalReminder: LocalDateTime? = null,
) {
    val reminderAt: LocalDateTime get() = reminderDate.atTime(reminderTime)
}

class EditorViewModel(
    private val type: PeriodType,
    private val definitionId: String?,
    private val c: AppContainer,
) : ViewModel() {
    private val repo = c.repository
    val period: PeriodKey get() = PeriodCalculator.current(type, c.time.now(), c.time.zone())

    private val _state = MutableStateFlow(EditorState())
    val state: StateFlow<EditorState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val now = LocalDateTime.ofInstant(c.time.now(), c.time.zone())
            val defaultTime = now.toLocalTime().plusHours(1).withMinute(0).withSecond(0).withNano(0)
            if (definitionId == null) {
                _state.value = EditorState(loading = false, reminderDate = now.toLocalDate(), reminderTime = defaultTime)
                return@launch
            }
            val d = repo.getDefinition(definitionId)
            val item = repo.currentItemFor(definitionId)
            if (d == null) { _state.value = EditorState(loading = false, errors = listOf("Task not found")); return@launch }
            val unit = d.unit ?: "minutes"
            _state.value = EditorState(
                loading = false, isEdit = true, title = d.title, description = d.description.orEmpty(),
                tracking = d.trackingType, targetText = d.targetValue?.let(Format::num).orEmpty(),
                unit = unit, customUnit = unit !in PRESET_UNITS, priority = d.priority,
                reminderOn = item?.reminderAt != null,
                reminderDate = item?.reminderAt?.toLocalDate() ?: now.toLocalDate(),
                reminderTime = item?.reminderAt?.toLocalTime() ?: defaultTime,
                reminderRepeats = d.reminderOffsetMinutes != null,
                archived = d.isArchived,
                originalReminder = item?.reminderAt,
            )
        }
    }

    fun edit(f: (EditorState) -> EditorState) = _state.update { f(it).copy(errors = emptyList()) }

    private fun draft(s: EditorState): TaskDraft = TaskDraft(
        title = s.title,
        description = s.description.ifBlank { null },
        trackingType = s.tracking,
        target = if (s.tracking == TrackingType.NUMERICAL) s.targetText.replace(',', '.').toDoubleOrNull() else null,
        unit = if (s.tracking == TrackingType.NUMERICAL) s.unit.trim().ifBlank { null } else null,
        priority = s.priority,
        reminderAt = if (s.reminderOn) s.reminderAt else null,
        reminderRepeats = s.reminderOn && s.reminderRepeats,
    )

    fun save() {
        val s = _state.value
        if (s.saving) return
        val d = draft(s)
        val errors = d.validate().toMutableList()
        if (s.tracking == TrackingType.NUMERICAL && d.unit != null && d.unit!!.length > 24) errors += "Unit is too long"
        if (s.reminderOn) {
            val at = s.reminderAt.atZone(c.time.zone()).toInstant()
            val unchanged = s.originalReminder == s.reminderAt
            if (!unchanged && !at.isAfter(c.time.now())) errors += "Reminder time must be in the future"
            if (!unchanged && s.reminderDate !in period) errors += "Reminder must fall within ${Format.periodNoun(type)}"
        }
        if (errors.isNotEmpty()) { _state.update { it.copy(errors = errors) }; return }
        _state.update { it.copy(saving = true) }
        viewModelScope.launch {
            try {
                if (definitionId == null) repo.createTask(type, d) else repo.updateTask(definitionId, d)
                _state.update { it.copy(saving = false, done = true) }
            } catch (e: Exception) {
                _state.update { it.copy(saving = false, errors = listOf(e.message ?: "Could not save")) }
            }
        }
    }

    fun archive() = viewModelScope.launch {
        definitionId?.let { repo.archiveTask(it) }
        _state.update { it.copy(done = true) }
    }

    fun delete() = viewModelScope.launch {
        definitionId?.let { repo.deleteTask(it) }
        _state.update { it.copy(done = true) }
    }
}

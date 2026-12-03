package com.rithik.productivity.ui.history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.ChevronLeft
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Today
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.rithik.productivity.core.model.PeriodType
import com.rithik.productivity.core.model.TaskItem
import com.rithik.productivity.ui.components.AppCard
import com.rithik.productivity.ui.components.BarChart
import com.rithik.productivity.ui.components.CompletionCalendar
import com.rithik.productivity.ui.components.Dot
import com.rithik.productivity.ui.components.Format
import com.rithik.productivity.ui.components.LineChart
import com.rithik.productivity.ui.components.ProgressRing
import com.rithik.productivity.ui.components.SectionTitle
import com.rithik.productivity.ui.components.StatPill
import com.rithik.productivity.ui.components.Tag
import com.rithik.productivity.ui.tasks.TaskCard
import com.rithik.productivity.ui.theme.Tokens

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(vm: HistoryViewModel, onBack: () -> Unit, onOpen: (TaskItem) -> Unit) {
    val s by vm.state.collectAsStateWithLifecycle()
    val title = when (vm.type) { PeriodType.DAILY -> "Daily history"; PeriodType.WEEKLY -> "Weekly history"; PeriodType.MONTHLY -> "Monthly history" }
    Scaffold(
        containerColor = Tokens.colors.background,
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Back") } },
                actions = { if (!s.isCurrent) IconButton(onClick = vm::goToCurrent) { Icon(Icons.Rounded.Today, "Go to current period") } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Tokens.colors.background),
            )
        },
    ) { pad ->
        LazyColumn(
            Modifier.fillMaxSize().padding(pad).testTag("history"),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                AppCard(Modifier.fillMaxWidth(), contentPadding = PaddingValues(horizontal = 6.dp, vertical = 6.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = vm::previous, modifier = Modifier.testTag("prev")) { Icon(Icons.Rounded.ChevronLeft, "Previous period") }
                        Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(Format.periodLabel(s.key), style = MaterialTheme.typography.titleMedium, textAlign = TextAlign.Center, modifier = Modifier.testTag("history-label"))
                            Text(if (s.isCurrent) "Current period" else "Past period · read-only", style = MaterialTheme.typography.labelSmall, color = Tokens.colors.textSecondary)
                        }
                        IconButton(onClick = vm::next, enabled = s.canGoNext, modifier = Modifier.testTag("next")) { Icon(Icons.Rounded.ChevronRight, "Next period") }
                    }
                }
            }

            s.calendarMonth?.let { month ->
                item {
                    AppCard(Modifier.fillMaxWidth()) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = { vm.showMonth(month.minusMonths(1)) }) { Icon(Icons.Rounded.ChevronLeft, "Previous month") }
                            Text(Format.month(month.atDay(1)), style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f), textAlign = TextAlign.Center)
                            IconButton(onClick = { vm.showMonth(month.plusMonths(1)) }, enabled = month.atDay(1).isBefore(s.current.start.withDayOfMonth(1))) {
                                Icon(Icons.Rounded.ChevronRight, "Next month")
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        CompletionCalendar(month, s.calendar, s.key.start, s.current.start, onSelect = vm::select)
                        Spacer(Modifier.height(10.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Legend(Tokens.colors.success, "All done"); Legend(Tokens.colors.accent, "Partly"); Legend(Tokens.colors.danger.copy(alpha = 0.5f), "None done")
                        }
                    }
                }
            }

            item {
                AppCard(Modifier.fillMaxWidth().testTag("history-summary")) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        ProgressRing(s.summary.completionPercent?.let { (it / 100).toFloat() }, size = 84.dp, stroke = 9.dp) {
                            Text(Format.pct(s.summary.completionPercent), style = MaterialTheme.typography.titleMedium)
                        }
                        Spacer(Modifier.width(16.dp))
                        if (s.summary.isEmpty) Text("No tasks were recorded for this period.", color = Tokens.colors.textSecondary, modifier = Modifier.weight(1f))
                        else Row(Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                            StatPill("Tasks", "${s.summary.total}")
                            StatPill("Done", "${s.summary.completed}", color = Tokens.colors.success)
                            StatPill("Open", "${s.summary.remaining}", color = if (s.summary.remaining > 0) Tokens.colors.warning else Tokens.colors.textPrimary)
                        }
                    }
                    if (s.summary.numericalTotal > 0 || s.summary.checkboxTotal > 0) {
                        Spacer(Modifier.height(10.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            if (s.summary.checkboxTotal > 0) Tag("Checklist ${Format.pct(s.summary.checkboxRate)}", Tokens.colors.accent)
                            if (s.summary.numericalTotal > 0) Tag("Targets ${Format.pct(s.summary.numericalAchievement)}", Tokens.colors.success)
                        }
                    }
                    s.comparison?.let { Text(it, style = MaterialTheme.typography.bodySmall, color = Tokens.colors.textSecondary, modifier = Modifier.padding(top = 10.dp)) }
                }
            }

            val done = s.tasks.filter { it.isCompleted }
            val open = s.tasks.filterNot { it.isCompleted }
            if (done.isNotEmpty()) {
                item { SectionTitle("Completed (${done.size})") }
                items(done, key = { "d" + it.recordId }) { t -> TaskCard(t, {}, {}, {}, { onOpen(t) }, dragHandle = null, readOnly = true) }
            }
            if (open.isNotEmpty()) {
                item { SectionTitle("Unfinished (${open.size})") }
                items(open, key = { "o" + it.recordId }) { t -> TaskCard(t, {}, {}, {}, { onOpen(t) }, dragHandle = null, readOnly = true) }
            }

            item { SectionTitle("Insights") }
            items(s.charts, key = { it.title }) { ch ->
                AppCard(Modifier.fillMaxWidth()) {
                    Text(ch.title, style = MaterialTheme.typography.titleMedium)
                    Text(ch.subtitle, style = MaterialTheme.typography.bodySmall, color = Tokens.colors.textSecondary)
                    Spacer(Modifier.height(14.dp))
                    if (ch.values.all { it == null }) Text("Not enough history yet.", color = Tokens.colors.textSecondary, style = MaterialTheme.typography.bodyMedium)
                    else when (ch.kind) {
                        ChartKind.BAR -> BarChart(ch.values, ch.labels, highlightIndex = ch.highlight)
                        ChartKind.LINE -> LineChart(ch.values, ch.labels)
                    }
                }
            }
        }
    }
}

@Composable
private fun Legend(color: androidx.compose.ui.graphics.Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Dot(color, 10.dp); Spacer(Modifier.width(4.dp))
        Text(label, style = MaterialTheme.typography.labelSmall, color = Tokens.colors.textSecondary)
    }
}

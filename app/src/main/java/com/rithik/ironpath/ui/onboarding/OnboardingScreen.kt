package com.rithik.ironpath.ui.onboarding

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.rithik.ironpath.domain.catalog.ExerciseCatalog
import com.rithik.ironpath.domain.model.*
import com.rithik.ironpath.ui.components.*
import com.rithik.ironpath.ui.navigation.ipViewModel
import com.rithik.ironpath.ui.theme.Ip
import java.time.DayOfWeek
import java.time.format.TextStyle
import java.util.Locale

private val stepTitles = listOf("About you", "Your goal", "Experience", "Schedule & equipment", "Health & preferences", "Your level")

@Composable
fun OnboardingScreen(onDone: () -> Unit) {
    val vm = ipViewModel { OnboardingViewModel(it) }
    val s by vm.state.collectAsState()
    val c = Ip.colors
    Column(Modifier.fillMaxSize().statusBarsPadding().imePadding()) {
        Column(Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
            Text("IRONPATH", style = MaterialTheme.typography.labelLarge, color = c.accent)
            Spacer(Modifier.height(4.dp))
            Text(stepTitles[s.step], style = MaterialTheme.typography.headlineLarge, color = c.text)
            Spacer(Modifier.height(10.dp))
            ProgressLine((s.step + 1) / stepTitles.size.toFloat())
            Text("Step ${s.step + 1} of ${stepTitles.size}", style = MaterialTheme.typography.bodySmall, color = c.textMuted, modifier = Modifier.padding(top = 6.dp))
        }
        Column(
            Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            when (s.step) {
                0 -> StepAbout(s, vm)
                1 -> StepGoal(s, vm)
                2 -> StepExperience(s, vm)
                3 -> StepSchedule(s, vm)
                4 -> StepHealth(s, vm)
                else -> StepLevel(s, vm)
            }
            s.error?.let { InfoBanner(it, warning = true) }
            Spacer(Modifier.height(8.dp))
        }
        Row(Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            if (s.step > 0) BigButton("Back", vm::back, Modifier.weight(1f), secondary = true)
            if (s.step < OnboardingState.LAST_STEP) BigButton("Continue", vm::next, Modifier.weight(2f).testTag("onboarding_next"))
            else BigButton(if (s.saving) "Building…" else "Create my program", { vm.finish(onDone) }, Modifier.weight(2f).testTag("onboarding_finish"), enabled = !s.saving)
        }
    }
}

@Composable
private fun NumberField(label: String, value: String, onChange: (String) -> Unit, modifier: Modifier = Modifier, suffix: String? = null, tag: String? = null) {
    OutlinedTextField(
        value = value, onValueChange = { v -> onChange(v.filter { it.isDigit() || it == '.' }.take(6)) },
        label = { Text(label) }, singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        suffix = suffix?.let { { Text(it) } },
        modifier = modifier.then(if (tag != null) Modifier.testTag(tag) else Modifier)
    )
}

@Composable
private fun Question(title: String, hint: String? = null, content: @Composable () -> Unit) {
    Column {
        Text(title, style = MaterialTheme.typography.titleMedium, color = Ip.colors.text)
        if (hint != null) Text(hint, style = MaterialTheme.typography.bodySmall, color = Ip.colors.textMuted)
        Spacer(Modifier.height(8.dp))
        content()
    }
}

@Composable
private fun Scale(value: Int, onChange: (Int) -> Unit, low: String, high: String) {
    Column {
        ChoiceChips((1..5).toList(), value, { it.toString() }, onChange)
        Row(Modifier.fillMaxWidth().padding(top = 4.dp)) {
            Text("1 = $low", style = MaterialTheme.typography.bodySmall, color = Ip.colors.textMuted, modifier = Modifier.weight(1f))
            Text("5 = $high", style = MaterialTheme.typography.bodySmall, color = Ip.colors.textMuted)
        }
    }
}

@Composable
private fun StepAbout(s: OnboardingState, vm: OnboardingViewModel) {
    OutlinedTextField(s.name, { v -> vm.edit { copy(name = v.take(30)) } }, label = { Text("Name (optional)") }, singleLine = true, modifier = Modifier.fillMaxWidth())
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        NumberField("Age", s.age, { v -> vm.edit { copy(age = v) } }, Modifier.weight(1f), tag = "field_age")
        NumberField("Height", s.heightCm, { v -> vm.edit { copy(heightCm = v) } }, Modifier.weight(1f), "cm", tag = "field_height")
    }
    NumberField("Current weight", s.weightKg, { v -> vm.edit { copy(weightKg = v) } }, Modifier.fillMaxWidth(), "kg", tag = "field_weight")
    Question("Sex", "Used only for energy needs and conservative starting-weight estimates.") {
        ChoiceChips(Sex.entries, s.sex, { it.label }, { v -> vm.edit { copy(sex = v) } })
    }
}

@Composable
private fun StepGoal(s: OnboardingState, vm: OnboardingViewModel) {
    Question("Primary training objective") {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Objective.entries.forEach { o ->
                IpCard(onClick = { vm.edit { copy(objective = o) } }, highlighted = s.objective == o, modifier = Modifier.fillMaxWidth()) {
                    Text(o.label, style = MaterialTheme.typography.titleMedium)
                    Text(
                        if (o == Objective.HYPERTROPHY) "Build muscle: moderate loads, 6–15 reps, more weekly sets."
                        else "Get stronger: heavier main lifts in the 3–6 rep range, hypertrophy work supports them.",
                        style = MaterialTheme.typography.bodySmall, color = Ip.colors.textMuted
                    )
                }
            }
        }
    }
    Question("Body-weight goal", "Shapes your nutrition targets – not your training.") {
        ChoiceChips(WeightGoal.entries, s.weightGoal, { it.label }, { v -> vm.edit { copy(weightGoal = v) } })
    }
    Question("Activity outside the gym") {
        ChoiceChips(ActivityLevel.entries, s.activity, { it.label }, { v -> vm.edit { copy(activity = v) } })
    }
}

private val experienceOptions = listOf(0 to "New / under 3 months", 6 to "3–9 months", 15 to "9–24 months", 30 to "2–3 years", 48 to "3+ years")

@Composable
private fun StepExperience(s: OnboardingState, vm: OnboardingViewModel) {
    Question("How long have you trained with weights?") {
        ChoiceChips(experienceOptions.map { it.first }, s.experienceMonths, { m -> experienceOptions.first { it.first == m }.second }, { v -> vm.edit { copy(experienceMonths = v) } })
    }
    Question("How consistent has your training been?") { Scale(s.consistency, { v -> vm.edit { copy(consistency = v) } }, "rarely", "3+ times a week for a year") }
    Question("How confident are you with squat, hinge, press and pull technique?") { Scale(s.technique, { v -> vm.edit { copy(technique = v) } }, "unsure", "very confident") }
    OutlinedTextField(s.history, { v -> vm.edit { copy(history = v.take(300)) } }, label = { Text("Training history (optional)") }, modifier = Modifier.fillMaxWidth(), minLines = 2)
    Question("Strength baseline (optional)", "A recent set you completed with good form, e.g. 60 kg × 5. Improves starting-weight estimates.") {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            BaselineLift.entries.forEach { lift ->
                val v = s.baseline[lift] ?: ("" to "")
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(lift.label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1.2f))
                    NumberField("kg", v.first, { w -> vm.edit { copy(baseline = baseline + (lift to (w to v.second))) } }, Modifier.weight(1f))
                    NumberField("reps", v.second, { r -> vm.edit { copy(baseline = baseline + (lift to (v.first to r))) } }, Modifier.weight(0.8f))
                }
            }
        }
    }
}

@Composable
private fun StepSchedule(s: OnboardingState, vm: OnboardingViewModel) {
    Question("Training days", "IRONPATH programs use 5 days. Default: Monday–Friday with the weekend for recovery.") {
        MultiChips(DayOfWeek.entries, s.days, { it.getDisplayName(TextStyle.SHORT, Locale.getDefault()) }, { d ->
            vm.edit { copy(days = if (d in days) days - d else days + d) }
        })
    }
    Question("Session length", "Workouts are fitted to this time. Main lifts are never cut to save time.") {
        ChoiceChips(listOf(45, 60, 75, 90), s.sessionMinutes, { "$it min" }, { v -> vm.edit { copy(sessionMinutes = v) } })
    }
    Question("Available equipment") {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            AssistChip(onClick = { vm.edit { copy(equipment = Equipment.FULL_GYM) } }, label = { Text("Full gym") })
            AssistChip(onClick = { vm.edit { copy(equipment = setOf(Equipment.DUMBBELL, Equipment.BENCH, Equipment.BODYWEIGHT, Equipment.BAND, Equipment.PULL_UP_BAR)) } }, label = { Text("Home dumbbells") })
        }
        Spacer(Modifier.height(6.dp))
        MultiChips(Equipment.entries.filter { it != Equipment.BODYWEIGHT }, s.equipment, { it.label }, { e ->
            vm.edit { copy(equipment = if (e in equipment) equipment - e else equipment + e) }
        })
    }
}

private val avoidable = listOf("barbell_back_squat", "conventional_deadlift", "dip", "pull_up", "barbell_row", "overhead_press", "hip_thrust", "nordic_curl", "ab_wheel_rollout", "good_morning")

@Composable
private fun StepHealth(s: OnboardingState, vm: OnboardingViewModel) {
    Question("Injuries or physical limitations", "IRONPATH will prefer exercises that load these areas less. It does not diagnose or treat injuries.") {
        MultiChips(Joint.entries, s.limitations, { it.label }, { j -> vm.edit { copy(limitations = if (j in limitations) limitations - j else limitations + j) } })
    }
    OutlinedTextField(s.limitationNotes, { v -> vm.edit { copy(limitationNotes = v.take(200)) } }, label = { Text("Notes (optional)") }, modifier = Modifier.fillMaxWidth())
    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text("I have a medical condition", style = MaterialTheme.typography.titleMedium)
            Text("e.g. heart, diabetes, kidney, pregnancy. You'll be advised to confirm training and nutrition with a professional.", style = MaterialTheme.typography.bodySmall, color = Ip.colors.textMuted)
        }
        Switch(s.medical, { v -> vm.edit { copy(medical = v) } })
    }
    Question("Dietary preference") {
        ChoiceChips(DietPreference.entries, s.diet, { it.label.substringBefore(" (") }, { v -> vm.edit { copy(diet = v) } })
    }
    Question("Exercise preferences", "Tap exercises you don't want – IRONPATH will use an equivalent instead.") {
        MultiChips(avoidable, s.avoid, { ExerciseCatalog[it].name }, { id -> vm.edit { copy(avoid = if (id in avoid) avoid - id else avoid + id) } })
    }
    if (s.medical || s.limitations.isNotEmpty()) {
        InfoBanner("Please get clearance from a doctor or physiotherapist before starting a new training program with a medical condition or injury.", warning = true)
    }
}

@Composable
private fun StepLevel(s: OnboardingState, vm: OnboardingViewModel) {
    val rec = s.recommendation ?: return
    IpCard(highlighted = true, modifier = Modifier.fillMaxWidth()) {
        Text("RECOMMENDED", style = MaterialTheme.typography.labelMedium, color = Ip.colors.accent)
        Text(rec.level.label, style = MaterialTheme.typography.headlineLarge)
        Spacer(Modifier.height(6.dp))
        Text(rec.summary, style = MaterialTheme.typography.bodyMedium, color = Ip.colors.textMuted)
        Spacer(Modifier.height(10.dp))
        rec.criteria.forEach { cr ->
            Row(Modifier.padding(vertical = 2.dp)) {
                Text(if (cr.met) "✓" else "–", color = if (cr.met) Ip.colors.success else Ip.colors.textMuted, modifier = Modifier.width(22.dp))
                Column { Text(cr.name, style = MaterialTheme.typography.titleSmall); Text(cr.detail, style = MaterialTheme.typography.bodySmall, color = Ip.colors.textMuted) }
            }
        }
    }
    Question("Choose your starting level", "You can review the recommendation and pick another level. A reassessment is available any time later.") {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            TrainingLevel.entries.forEach { l ->
                IpCard(onClick = { vm.edit { copy(chosenLevel = l) } }, highlighted = s.chosenLevel == l, modifier = Modifier.fillMaxWidth()) {
                    Text(l.label + if (l == rec.level) "  •  recommended" else "", style = MaterialTheme.typography.titleMedium)
                    Text(
                        when (l) {
                            TrainingLevel.BEGINNER -> "Foundation: technique-first fundamentals, machines and dumbbells, 2–3 reps in reserve."
                            TrainingLevel.INTERMEDIATE -> "Development: barbell compounds, unilateral work, RIR-based 5-week mesocycles with deloads."
                            TrainingLevel.ADVANCED -> "Performance: periodized hypertrophy and strength blocks, top sets with back-off sets."
                        },
                        style = MaterialTheme.typography.bodySmall, color = Ip.colors.textMuted
                    )
                }
            }
        }
    }
    if (s.chosenLevel != null && s.chosenLevel.order > rec.level.order) {
        InfoBanner("You chose a higher level than recommended. Watch your technique and recovery; you can switch levels any time in your profile.", warning = true)
    }
}

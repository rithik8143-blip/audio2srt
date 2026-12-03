package com.rithik.ironpath.ui.workout

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.rithik.ironpath.data.db.ExerciseStatus
import com.rithik.ironpath.data.db.SessionStatus
import com.rithik.ironpath.data.db.WorkoutSetEntity
import com.rithik.ironpath.data.db.enumOr
import com.rithik.ironpath.domain.model.LoadType
import com.rithik.ironpath.domain.program.SlotRole
import com.rithik.ironpath.domain.program.Technique
import com.rithik.ironpath.domain.progression.ProgressionAction
import com.rithik.ironpath.ui.components.*
import com.rithik.ironpath.ui.exercises.TechniqueContent
import com.rithik.ironpath.ui.illustration.ExerciseFigure
import com.rithik.ironpath.ui.illustration.IllustrationMode
import com.rithik.ironpath.ui.navigation.ipViewModel
import com.rithik.ironpath.ui.theme.Ip

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkoutScreen(sessionId: Long, close: () -> Unit, finished: () -> Unit, openExercise: (String) -> Unit) {
    val vm = ipViewModel(key = "workout_$sessionId") { WorkoutViewModel(it, sessionId) }
    val s by vm.state.collectAsState()
    val c = Ip.colors
    val context = LocalContext.current
    var showFinish by remember { mutableStateOf(false) }
    var showTechnique by remember { mutableStateOf(false) }
    var showSwap by remember { mutableStateOf(false) }

    // Vibrate once when a rest period ends while the screen is open.
    var wasResting by remember { mutableStateOf(false) }
    LaunchedEffect(s.resting) {
        if (wasResting && !s.resting && s.session?.restEndsAtMs != null) vibrate(context)
        wasResting = s.resting
    }
    if (s.isClosed) { LaunchedEffect(Unit) { finished() }; return }
    if (s.loading || s.session == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = c.accent) }
        return
    }
    val session = s.session!!
    val block = s.current

    Column(Modifier.fillMaxSize().statusBarsPadding()) {
        // Header
        Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = close) { Icon(Icons.Filled.ArrowBack, "Leave workout screen (progress is saved)") }
            Column(Modifier.weight(1f)) {
                Text(session.dayName.uppercase(), style = MaterialTheme.typography.titleLarge, maxLines = 1)
                Text("${fmtDuration(vm.elapsedSeconds(s))} · ${s.completedWorking}/${s.totalWorking} sets" + if (session.isDeload) " · deload" else "",
                    style = MaterialTheme.typography.bodySmall, color = c.textMuted)
            }
            if (s.paused) FilledTonalButton(onClick = vm::resume, modifier = Modifier.testTag("resume")) { Icon(Icons.Filled.PlayArrow, null); Text(" RESUME") }
            else IconButton(onClick = vm::pause, modifier = Modifier.testTag("pause")) { Icon(Icons.Filled.Pause, "Pause workout") }
            TextButton(onClick = { showFinish = true }, modifier = Modifier.testTag("finish_workout")) { Text("FINISH", color = c.accent, fontWeight = FontWeight.Bold) }
        }
        ProgressLine(if (s.totalWorking == 0) 0f else s.completedWorking / s.totalWorking.toFloat(), Modifier.padding(horizontal = 16.dp), height = 4.dp)
        // Exercise selector
        Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 12.dp, vertical = 10.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            s.blocks.forEach { b ->
                val selected = b.entity.position == block?.entity?.position
                val st = b.status
                val bg = when { selected -> c.accent; st == ExerciseStatus.DONE -> c.accentSoft; st == ExerciseStatus.SKIPPED -> c.surfaceRaised; else -> c.surface }
                Column(
                    Modifier.clip(RoundedCornerShape(12.dp)).background(bg).border(1.dp, c.outline, RoundedCornerShape(12.dp))
                        .clickable { vm.select(b.entity.position) }.padding(horizontal = 12.dp, vertical = 8.dp).widthIn(min = 44.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("${b.entity.position + 1}", style = MaterialTheme.typography.titleMedium, color = if (selected) c.onAccent else c.text)
                    Text(when (st) { ExerciseStatus.DONE -> "✓"; ExerciseStatus.SKIPPED -> "skip"; else -> "${b.doneSets}/${b.working.size}" },
                        style = MaterialTheme.typography.labelSmall, color = if (selected) c.onAccent else c.textMuted)
                }
            }
        }
        if (s.paused) InfoBanner("Workout paused. The timer is stopped and everything is saved – resume when you're ready.", Modifier.padding(horizontal = 16.dp))

        if (block == null) {
            EmptyState("No exercises", "This session has no exercises left.")
        } else {
            LazyColumn(Modifier.weight(1f), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                item(key = "head_${block.entity.id}") { ExerciseHeader(block, onTechnique = { showTechnique = true }) }
                if (block.warmups.isNotEmpty()) {
                    item { SectionLabel("Warm-up sets") }
                    items(block.warmups.size, key = { "w" + block.warmups[it].id }) { i ->
                        SetCard(block, block.warmups[i], "Warm-up ${i + 1}", vm, s.paused)
                    }
                }
                item { SectionLabel("Working sets") }
                items(block.working.size, key = { "s" + block.working[it].id }) { i ->
                    val label = when {
                        enumOr(block.entity.technique, Technique.STRAIGHT) == Technique.TOP_SET_BACKOFF -> if (i == 0) "Top set" else "Back-off ${i}"
                        else -> "Set ${i + 1}"
                    }
                    SetCard(block, block.working[i], label, vm, s.paused)
                }
                item {
                    TextButton(onClick = { vm.addSet(block) }, enabled = !s.paused) { Icon(Icons.Filled.Add, null); Text(" Add set") }
                }
                item { ExerciseFooter(block, vm, onSwap = { showSwap = true }) }
            }
        }
        // Rest timer bar
        if (s.resting) RestBar(s.restRemainingSec, session.restTotalSeconds, vm)
        else if (block != null && !s.paused) {
            Row(Modifier.fillMaxWidth().background(c.surface).padding(12.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                BigButton("Start rest", { vm.startRest(block.entity.restSeconds) }, Modifier.weight(1f).testTag("start_rest"), secondary = true, height = 52.dp, icon = Icons.Filled.Timer)
                BigButton("View technique", { showTechnique = true }, Modifier.weight(1f), secondary = true, height = 52.dp, icon = Icons.Filled.MenuBook)
            }
        }
    }

    if (showTechnique && block != null) {
        ModalBottomSheet(onDismissRequest = { showTechnique = false }, containerColor = c.surface) {
            Column(Modifier.verticalScroll(rememberScrollState()).padding(16.dp)) {
                TechniqueContent(block.exercise)
                TextButton(onClick = { showTechnique = false; openExercise(block.exercise.id) }) { Text("Open full exercise page") }
                Spacer(Modifier.height(24.dp))
            }
        }
    }
    if (showSwap && block != null) {
        SwapDialog(block, vm, onDismiss = { showSwap = false })
    }
    if (showFinish) {
        val incomplete = s.totalWorking - s.completedWorking
        val skipped = s.blocks.count { it.status == ExerciseStatus.SKIPPED }
        AlertDialog(
            onDismissRequest = { showFinish = false },
            title = { Text(if (incomplete == 0 && skipped == 0) "Finish workout?" else "End workout early?") },
            text = {
                Text(
                    if (incomplete == 0 && skipped == 0) "All prescribed sets are complete. Great work."
                    else "$incomplete set(s) not completed${if (skipped > 0) " and $skipped exercise(s) skipped" else ""}. The workout will be saved as INCOMPLETE – it will not count as a completed workout."
                )
            },
            confirmButton = { TextButton(onClick = { showFinish = false; vm.finish { } }, modifier = Modifier.testTag("confirm_finish")) { Text(if (incomplete == 0 && skipped == 0) "Finish" else "Save as incomplete") } },
            dismissButton = {
                Row {
                    if (s.completedWorking == 0) TextButton(onClick = { showFinish = false; vm.discard(close) }) { Text("Discard", color = c.danger) }
                    TextButton(onClick = { showFinish = false }) { Text("Keep training") }
                }
            }
        )
    }
}

@Composable
private fun ExerciseHeader(block: ExerciseBlock, onTechnique: () -> Unit) {
    val c = Ip.colors
    val e = block.entity
    val ex = block.exercise
    IpCard(Modifier.fillMaxWidth()) {
        Row {
            Column(Modifier.weight(1f)) {
                Text(enumOr(e.role, SlotRole.ACCESSORY).label.uppercase(), style = MaterialTheme.typography.labelSmall, color = c.accent)
                Text(ex.name.uppercase(), style = MaterialTheme.typography.headlineMedium, modifier = Modifier.testTag("exercise_name"))
                Spacer(Modifier.height(4.dp))
                Text("Target: ${ex.primaryMuscle.label}" + if (ex.secondaryMuscles.isNotEmpty()) " · also ${ex.secondaryMuscles.joinToString { it.label.lowercase() }}" else "",
                    style = MaterialTheme.typography.bodySmall, color = c.textMuted)
            }
            ExerciseFigure(ex.illustration.template, IllustrationMode.MOVEMENT, Modifier.size(104.dp).clickable(onClick = onTechnique), "Movement diagram for ${ex.name}")
        }
        Spacer(Modifier.height(10.dp))
        val unit = if (ex.timed) "sec" else "reps"
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Metric("Sets", "${e.targetSets}")
            Metric(if (ex.timed) "Seconds" else "Reps", "${e.repsMin}–${e.repsMax}")
            Metric("Rest", "${e.restSeconds}s")
            Metric("RIR", "${e.targetRir}")
        }
        if (block.status == ExerciseStatus.SKIPPED) InfoBanner("Skipped – tap 'Undo skip' below to do it after all.", Modifier.padding(top = 8.dp))
        Spacer(Modifier.height(10.dp))
        val action = enumOr(e.recommendationAction, ProgressionAction.START)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Pill(action.label, filled = action == ProgressionAction.INCREASE_LOAD)
            Spacer(Modifier.width(8.dp))
            Text(
                if (e.recommendedWeightKg != null && ex.loadType != LoadType.BODYWEIGHT && ex.loadType != LoadType.BAND) "Weight: ${fmtKg(e.recommendedWeightKg)} ${ex.loadType.unitHint}" else "Tempo ${e.tempo}",
                style = MaterialTheme.typography.titleSmall
            )
        }
        Text(e.recommendationText, style = MaterialTheme.typography.bodySmall, color = c.textMuted, modifier = Modifier.padding(top = 4.dp))
        e.note?.let { Text(it, style = MaterialTheme.typography.bodySmall, color = c.steel, modifier = Modifier.padding(top = 4.dp)) }
        block.previous?.let { p ->
            val sets = p.completedSets.joinToString("  ") { s -> (if (s.weightKg > 0) "${fmtKg(s.weightKg)}×" else "") + "${s.reps}" + (s.rir?.let { r -> " @$r" } ?: "") }
            Text("Last time: ${sets.ifBlank { "no completed sets" }} $unit", style = MaterialTheme.typography.bodySmall, color = c.text, modifier = Modifier.padding(top = 6.dp))
        }
    }
}

@Composable
private fun Metric(label: String, value: String) {
    Column {
        Text(label.uppercase(), style = MaterialTheme.typography.labelSmall, color = Ip.colors.textMuted)
        Text(value, style = MaterialTheme.typography.titleLarge)
    }
}

@Composable
private fun SetCard(block: ExerciseBlock, set: WorkoutSetEntity, label: String, vm: WorkoutViewModel, paused: Boolean) {
    val c = Ip.colors
    val ex = block.exercise
    val showWeight = ex.loadType != LoadType.BODYWEIGHT && ex.loadType != LoadType.BAND
    val prevReps = block.previous?.completedSets?.getOrNull(set.setIndex)?.reps
    var weight by remember(set.id, set.completed) { mutableStateOf(set.weightKg ?: set.targetWeightKg ?: 0.0) }
    var reps by remember(set.id, set.completed) { mutableIntStateOf(set.reps ?: if (set.isWarmup) 5 else (prevReps ?: block.entity.repsMin)) }
    var rir by remember(set.id, set.completed) { mutableStateOf(set.rir ?: block.entity.targetRir) }
    var editWeight by remember { mutableStateOf(false) }
    val step = if (ex.timed) 5 else 1

    IpCard(Modifier.fillMaxWidth().testTag("set_${set.id}"), highlighted = !set.completed && !set.isWarmup && block.working.firstOrNull { !it.completed }?.id == set.id, padding = 14.dp) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(label.uppercase(), style = MaterialTheme.typography.labelLarge, color = if (set.completed) c.accent else c.text, modifier = Modifier.weight(1f))
            val target = buildString {
                if (showWeight && set.targetWeightKg != null) append("${fmtKg(set.targetWeightKg)} kg × ")
                append(if (set.isWarmup) "${set.reps ?: 5}" else "${block.entity.repsMin}–${block.entity.repsMax}")
                if (ex.timed) append(" s")
            }
            Text("Target $target", style = MaterialTheme.typography.bodySmall, color = c.textMuted)
        }
        if (set.completed) {
            Spacer(Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.CheckCircle, null, tint = c.accent)
                Text(
                    "  " + (if (showWeight) "${fmtKg(set.weightKg)} kg × " else "") + "${set.reps ?: 0}${if (ex.timed) " s" else " reps"}" + (set.rir?.let { "  ·  $it RIR" } ?: ""),
                    style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f)
                )
                TextButton(onClick = { vm.undo(set) }) { Text("Edit") }
            }
        } else {
            Spacer(Modifier.height(8.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                if (showWeight) Stepper(
                    "kg", fmtKg(weight),
                    onMinus = { weight = (weight - block.incrementKg).coerceAtLeast(0.0); vm.edit(set, weight, reps, rir) },
                    onPlus = { weight += block.incrementKg; vm.edit(set, weight, reps, rir) },
                    onValueClick = { editWeight = true }
                )
                Stepper(if (ex.timed) "sec" else "reps", "$reps",
                    onMinus = { reps = (reps - step).coerceAtLeast(0); vm.edit(set, if (showWeight) weight else null, reps, rir) },
                    onPlus = { reps += step; vm.edit(set, if (showWeight) weight else null, reps, rir) })
            }
            if (!set.isWarmup) {
                Spacer(Modifier.height(8.dp))
                Text("Reps in reserve (how many more you could have done)", style = MaterialTheme.typography.bodySmall, color = c.textMuted)
                ChoiceChips(listOf(0, 1, 2, 3, 4), rir, { if (it == 4) "4+" else "$it" }, { rir = it; vm.edit(set, if (showWeight) weight else null, reps, it) })
            }
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                BigButton("Complete set", { vm.complete(set, if (showWeight) weight else null, reps, if (set.isWarmup) null else rir) },
                    Modifier.weight(1f).testTag("complete_set"), enabled = !paused && reps > 0, icon = Icons.Filled.Check, height = 56.dp)
                if (!set.isWarmup && block.working.size > 1) IconButton(onClick = { vm.removeSet(set) }) { Icon(Icons.Filled.Delete, "Remove this set", tint = c.textMuted) }
            }
        }
    }
    if (editWeight) {
        NumberEntryDialog("Weight (${ex.loadType.unitHint})", fmtKg(weight), onDismiss = { editWeight = false }) { v ->
            weight = v; vm.edit(set, v, reps, rir); editWeight = false
        }
    }
}

@Composable
private fun ExerciseFooter(block: ExerciseBlock, vm: WorkoutViewModel, onSwap: () -> Unit) {
    val c = Ip.colors
    IpCard(Modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("All reps were controlled", style = MaterialTheme.typography.titleSmall)
                Text("Your own judgement – IRONPATH cannot check your posture.", style = MaterialTheme.typography.bodySmall, color = c.textMuted)
            }
            Switch(block.entity.controlled, { vm.flags(block, it, block.entity.painReported) })
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("I felt pain (not normal effort)", style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
            Switch(block.entity.painReported, { vm.flags(block, block.entity.controlled, it) }, modifier = Modifier.testTag("pain_switch"))
        }
        if (block.entity.painReported) InfoBanner("Stop this exercise. Choose a pain-free alternative or skip it, and get the pain assessed by a qualified professional if it persists.", warning = true)
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = onSwap, modifier = Modifier.weight(1f).heightIn(min = 48.dp)) { Icon(Icons.Filled.SwapHoriz, null); Text(" Swap") }
            if (block.status == ExerciseStatus.SKIPPED)
                OutlinedButton(onClick = { vm.unskip(block) }, modifier = Modifier.weight(1f).heightIn(min = 48.dp)) { Text("Undo skip") }
            else
                OutlinedButton(onClick = { vm.skip(block) }, modifier = Modifier.weight(1f).heightIn(min = 48.dp).testTag("skip_exercise")) { Icon(Icons.Filled.SkipNext, null); Text(" Skip exercise") }
        }
    }
}

@Composable
private fun RestBar(remaining: Long, total: Int, vm: WorkoutViewModel) {
    val c = Ip.colors
    Column(Modifier.fillMaxWidth().background(c.surfaceRaised).padding(horizontal = 16.dp, vertical = 12.dp).testTag("rest_bar")) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("REST", style = MaterialTheme.typography.labelMedium, color = c.accent)
                Text(fmtDuration(remaining), style = MaterialTheme.typography.displayMedium, modifier = Modifier.testTag("rest_time"))
            }
            OutlinedButton(onClick = { vm.adjustRest(-15) }, modifier = Modifier.heightIn(min = 48.dp)) { Text("−15") }
            Spacer(Modifier.width(6.dp))
            OutlinedButton(onClick = { vm.adjustRest(15) }, modifier = Modifier.heightIn(min = 48.dp)) { Text("+15") }
            Spacer(Modifier.width(6.dp))
            Button(onClick = vm::skipRest, modifier = Modifier.heightIn(min = 48.dp).testTag("skip_rest"), colors = ButtonDefaults.buttonColors(containerColor = c.accent, contentColor = c.onAccent)) { Text("SKIP") }
        }
        ProgressLine(if (total <= 0) 0f else remaining / total.toFloat(), height = 6.dp)
    }
}

@Composable
private fun SwapDialog(block: ExerciseBlock, vm: WorkoutViewModel, onDismiss: () -> Unit) {
    val options = remember(block.exercise.id) { vm.substitutionOptions(block) }
    var permanent by remember { mutableStateOf(false) }
    var unavailable by remember { mutableStateOf(true) }
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
        title = { Text("Swap ${block.exercise.name}") },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState())) {
                Text("Alternatives keep the same movement pattern and training goal.", style = MaterialTheme.typography.bodySmall, color = Ip.colors.textMuted)
                Row(verticalAlignment = Alignment.CenterVertically) { Checkbox(unavailable, { unavailable = it }); Text("Equipment not available at my gym") }
                Row(verticalAlignment = Alignment.CenterVertically) { Checkbox(permanent, { permanent = it }); Text("Use the swap in future weeks too") }
                if (options.isEmpty()) Text("No equivalent exercise fits your equipment and level. You can skip it instead.")
                options.forEach { o ->
                    ListItem(
                        headlineContent = { Text(o.exercise.name) },
                        supportingContent = { Text(o.reason, style = MaterialTheme.typography.bodySmall) },
                        modifier = Modifier.clickable { vm.substitute(block, o.exercise.id, permanent, unavailable); onDismiss() }
                    )
                }
            }
        }
    )
}

@Composable
fun NumberEntryDialog(title: String, initial: String, onDismiss: () -> Unit, onConfirm: (Double) -> Unit) {
    var text by remember { mutableStateOf(initial) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            OutlinedTextField(text, { v -> text = v.filter { it.isDigit() || it == '.' }.take(6) }, singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), textStyle = MaterialTheme.typography.headlineMedium.copy(textAlign = TextAlign.Center))
        },
        confirmButton = { TextButton(onClick = { text.toDoubleOrNull()?.let(onConfirm) }) { Text("OK") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@Suppress("DEPRECATION")
private fun vibrate(context: Context) {
    val v: Vibrator? = if (Build.VERSION.SDK_INT >= 31) context.getSystemService(VibratorManager::class.java)?.defaultVibrator
    else context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
    v?.vibrate(VibrationEffect.createWaveform(longArrayOf(0, 250, 120, 250), -1))
}

@Suppress("unused")
private val closedStatuses = setOf(SessionStatus.COMPLETED.name, SessionStatus.INCOMPLETE.name)

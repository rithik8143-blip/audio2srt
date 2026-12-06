package com.rithik.englishmastery.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Info
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rithik.englishmastery.core.engine.Correction
import com.rithik.englishmastery.core.engine.CorrectionEngine
import com.rithik.englishmastery.core.engine.EvidenceSource
import com.rithik.englishmastery.core.engine.SelfRating
import com.rithik.englishmastery.core.engine.Verdict
import com.rithik.englishmastery.core.model.Exercise
import com.rithik.englishmastery.core.model.ExerciseType
import com.rithik.englishmastery.data.LearningRepository
import com.rithik.englishmastery.data.RevisionTask
import com.rithik.englishmastery.ui.appContainer
import com.rithik.englishmastery.ui.appViewModel
import com.rithik.englishmastery.ui.components.*
import com.rithik.englishmastery.ui.theme.Palette
import kotlinx.coroutines.launch

enum class RunMode { PRACTICE, TEST }

data class RunConfig(
    val mode: RunMode,
    /** Store attempts, evidence, mistakes and revision updates. */
    val record: Boolean,
    val source: EvidenceSource,
    val lessonId: String? = null,
    /** Examinations: open tasks are scored by the checker (no self-rating). */
    val examScoring: Boolean = false,
)

data class ItemResult(val exercise: Exercise, val answer: String, val correction: Correction, val score: Double)

class RunnerViewModel(private val repo: LearningRepository) : ViewModel() {
    var items by mutableStateOf<List<RevisionTask>>(emptyList()); private set
    var loading by mutableStateOf(true); private set
    var index by mutableIntStateOf(0); private set
    var answer by mutableStateOf(""); private set
    var correction by mutableStateOf<Correction?>(null); private set
    var score by mutableStateOf<Double?>(null); private set
    var finished by mutableStateOf(false); private set
    val results = mutableStateListOf<ItemResult>()
    private var started = false
    lateinit var config: RunConfig

    val current: RevisionTask? get() = items.getOrNull(index)

    fun start(config: RunConfig, loader: suspend () -> List<RevisionTask>) {
        if (started) return
        started = true
        this.config = config
        viewModelScope.launch {
            items = runCatching { loader() }.getOrDefault(emptyList())
            loading = false
            if (items.isEmpty()) finished = true
        }
    }

    fun submit(text: String) {
        val task = current ?: return
        answer = text
        val c = CorrectionEngine.check(task.exercise, text)
        correction = c
        if (!c.needsSelfRating) finalize(c.score)
        else if (config.examScoring) finalize(CorrectionEngine.examScore(task.exercise, c))
    }

    fun selfRate(r: SelfRating) {
        val c = correction ?: return
        finalize(CorrectionEngine.applySelfRating(c, r))
    }

    private fun finalize(s: Double) {
        val task = current ?: return
        val c = correction ?: return
        score = s
        results += ItemResult(task.exercise, answer, c, s)
        if (config.record) {
            val a = answer
            viewModelScope.launch { repo.recordResult(task.exercise, a, c, s, config.source, config.lessonId, task.key) }
        }
        if (config.mode == RunMode.TEST && (!c.needsSelfRating || config.examScoring)) next()
    }

    fun next() {
        if (index < items.size - 1) {
            index++
            answer = ""; correction = null; score = null
        } else finished = true
    }

    val averageScore: Double get() = if (results.isEmpty()) 0.0 else results.map { it.score }.average()
}

/**
 * Generic exercise runner used by lessons, revision, mistake practice, assessments and placement.
 * In PRACTICE mode every answer gets a full correction. In TEST mode closed answers are scored
 * silently; open answers still show the model answer so the learner can rate themselves.
 */
@Composable
fun ExerciseRunner(
    key: String,
    title: String,
    config: RunConfig,
    onBack: () -> Unit,
    onPractice: (String) -> Unit,
    loader: suspend () -> List<RevisionTask>,
    finishedContent: @Composable (RunnerViewModel) -> Unit,
) {
    val vm = appViewModel(key) { RunnerViewModel(it.repository) }
    LaunchedEffect(key) { vm.start(config, loader) }

    if (vm.loading) {
        Screen(title, onBack) { SkeletonCard("Preparing exercises…") }
        return
    }
    if (vm.finished) {
        Screen(title, onBack) { finishedContent(vm) }
        return
    }
    val task = vm.current ?: return
    val ex = task.exercise
    Screen(title, onBack) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Meter((vm.index.toFloat() + if (vm.score != null) 1f else 0f) / vm.items.size.coerceAtLeast(1), Modifier.weight(1f), height = 10.dp)
            Spacer(Modifier.width(12.dp))
            Text("${vm.index + 1} / ${vm.items.size}", style = MaterialTheme.typography.labelLarge, color = Palette.TextMuted)
            Spacer(Modifier.width(10.dp))
            LevelPill(ex.level)
        }
        ExerciseView(ex, vm.index, vm.correction == null) { vm.submit(it) }
        val c = vm.correction
        if (c != null) ReportProblem(ex, vm.answer)
        if (c != null) {
            if (vm.config.mode == RunMode.PRACTICE || c.needsSelfRating) {
                CorrectionView(c, ex, showFindings = vm.config.mode == RunMode.PRACTICE, onPractice = onPractice)
            }
            if (vm.score == null && c.needsSelfRating) {
                SelfRatingPanel { vm.selfRate(it) }
            } else if (vm.score != null && (vm.config.mode == RunMode.PRACTICE || c.needsSelfRating)) {
                PrimaryButton(if (vm.index < vm.items.size - 1) "Continue" else "Finish") { vm.next() }
            }
        }
    }
}

/** A small "Report a problem" link under an answered exercise. Reports stay on the phone until exported. */
@Composable
fun ReportProblem(ex: Exercise, learnerAnswer: String) {
    val reports = appContainer().problemReports
    val scope = rememberCoroutineScope()
    var open by remember(ex.id) { mutableStateOf(false) }
    var sent by remember(ex.id) { mutableStateOf(false) }
    var reason by remember(ex.id) { mutableStateOf(com.rithik.englishmastery.data.ProblemReports.reasons.first()) }
    var note by remember(ex.id) { mutableStateOf("") }
    if (sent) { Muted("Thanks — problem saved. Export your reports from Settings."); return }
    TextButton(onClick = { open = true }) { Text("Report a problem with this exercise", color = Palette.TextMuted) }
    if (open) {
        AlertDialog(
            onDismissRequest = { open = false },
            title = { Text("What's wrong?") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    com.rithik.englishmastery.data.ProblemReports.reasons.forEach { r ->
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().clickable { reason = r }) {
                            RadioButton(selected = reason == r, onClick = { reason = r })
                            Text(r, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                    OutlinedTextField(note, { note = it }, label = { Text("Note (optional)") }, modifier = Modifier.fillMaxWidth())
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    open = false; sent = true
                    scope.launch { reports.add(ex, reason, note, learnerAnswer) }
                }) { Text("Save report") }
            },
            dismissButton = { TextButton(onClick = { open = false }) { Text("Cancel") } },
        )
    }
}

@Composable
fun SelfRatingPanel(onRate: (SelfRating) -> Unit) {
    Panel(spacing = 10.dp) {
        Text("Compare your answer with the model answer. How close was it?", style = MaterialTheme.typography.titleSmall)
        SelfRating.entries.forEach { r -> SecondaryButton(r.label) { onRate(r) } }
    }
}

// ------------------------------------------------------------------------------------------------
// Input views

@Composable
fun ExerciseView(ex: Exercise, index: Int, enabled: Boolean, onSubmit: (String) -> Unit) {
    val data = appContainer().repository.data
    val passage = remember(ex.id) { data.passageFor(ex.id) }
    if (passage != null) {
        var open by remember(passage.id) { mutableStateOf(true) }
        Panel(onClick = { open = !open }) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(passage.title, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                Muted(if (open) "Hide text" else "Show text")
            }
            if (open) Text(passage.text, style = MaterialTheme.typography.bodyMedium)
        }
    }
    Column(Modifier.fillMaxWidth().padding(top = 4.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(ex.instruction, style = MaterialTheme.typography.labelLarge, color = Palette.Green)
        ex.audio?.let { AudioPanel(ex.id, it, answered = !enabled) }
        if (ex.prompt.isNotBlank()) Text(ex.prompt, style = MaterialTheme.typography.titleLarge.copy(lineHeight = 30.sp))
    }

    key(ex.id, index) {
        when (ex.type) {
            ExerciseType.MULTIPLE_CHOICE -> ChoiceInput(ex, enabled, onSubmit)
            ExerciseType.ARRANGE_WORDS -> ArrangeInput(ex, enabled, onSubmit)
            ExerciseType.ORDER_IDEAS -> OrderInput(ex, enabled, onSubmit)
            ExerciseType.FILL_BLANK -> TextInput(ex, enabled, singleLine = true, onSubmit = onSubmit)
            ExerciseType.DICTATION -> TextInput(ex, enabled, singleLine = false, onSubmit = onSubmit)
            else -> TextInput(ex, enabled, singleLine = false, onSubmit = onSubmit)
        }
    }
}

/** Play / Slow buttons for listening exercises. The text is shown only after the answer is checked. */
@Composable
fun AudioPanel(id: String, text: String, answered: Boolean) {
    val speaker = appContainer().speaker
    LaunchedEffect(id) { speaker.speak(text) }
    DisposableEffect(id) { onDispose { speaker.stop() } }
    Panel(padding = 12.dp) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            PrimaryButton(if (speaker.speaking) "Playing…" else "▶ Play", Modifier.weight(1f)) { speaker.speak(text) }
            SecondaryButton("Slow", Modifier.weight(1f)) { speaker.speak(text, com.rithik.englishmastery.audio.Speaker.SLOW) }
        }
        when (speaker.state) {
            com.rithik.englishmastery.audio.Speaker.State.NO_ENGLISH_VOICE,
            com.rithik.englishmastery.audio.Speaker.State.UNAVAILABLE -> {
                Note("Your phone has no English voice for offline speech yet. Open the settings below, choose your speech engine (for example Speech Services by Google), download an English voice, then come back and tap Play.")
                SecondaryButton("Open voice settings") { speaker.openVoiceSettings() }
            }
            com.rithik.englishmastery.audio.Speaker.State.STARTING -> Muted("Starting the voice…")
            else -> Muted(if (answered) "Listen again and compare with the text." else "Listen as many times as you like. The text appears after you check.")
        }
        if (answered) {
            SectionTitle("What the speaker said")
            Text(text, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
private fun ChoiceInput(ex: Exercise, enabled: Boolean, onSubmit: (String) -> Unit) {
    var selected by remember { mutableStateOf<String?>(null) }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        ex.options.forEachIndexed { i, o ->
            val isSel = o == selected
            val bg by animateColorAsState(if (isSel) Palette.GreenDeep else Palette.Surface, tween(200), label = "opt")
            val edge by animateColorAsState(if (isSel) Palette.Green else Palette.Border, tween(200), label = "optEdge")
            val source = remember { MutableInteractionSource() }
            Row(
                Modifier.fillMaxWidth().pressScale(source).clip(RoundedCornerShape(16.dp)).background(bg)
                    .border(if (isSel) 1.5.dp else 1.dp, edge, RoundedCornerShape(16.dp))
                    .clickable(interactionSource = source, indication = ripple(color = Palette.Green), enabled = enabled) { selected = o }
                    .heightIn(min = 56.dp).padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    Modifier.size(30.dp).clip(RoundedCornerShape(10.dp)).background(if (isSel) Palette.Green else Palette.SurfaceHighest),
                    contentAlignment = Alignment.Center,
                ) { Text(('A' + i).toString(), style = MaterialTheme.typography.labelLarge, color = if (isSel) Palette.Charcoal else Palette.TextMuted) }
                Spacer(Modifier.width(14.dp))
                Text(o, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
            }
        }
    }
    if (enabled) PrimaryButton("Check", enabled = selected != null) { selected?.let(onSubmit) }
}

@Composable
private fun TextInput(ex: Exercise, enabled: Boolean, singleLine: Boolean, onSubmit: (String) -> Unit) {
    var text by remember { mutableStateOf("") }
    var showHint by remember { mutableStateOf(false) }
    if (ex.requirements.isNotEmpty()) {
        Panel(padding = 12.dp) {
            SectionTitle("What the checker looks for")
            BulletList(ex.requirements.map { it.label })
        }
    }
    OutlinedTextField(
        value = text, onValueChange = { text = it }, enabled = enabled,
        modifier = Modifier.fillMaxWidth(),
        minLines = if (singleLine) 1 else if (ex.type == ExerciseType.PARAGRAPH) 6 else 3,
        singleLine = singleLine,
        placeholder = { Text(if (singleLine) "Type the missing word(s)" else if (ex.type == ExerciseType.DICTATION) "Type what you hear" else "Type your answer") },
        shape = RoundedCornerShape(16.dp),
        textStyle = MaterialTheme.typography.bodyLarge,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Palette.Green, unfocusedBorderColor = Palette.BorderStrong,
            focusedContainerColor = Palette.Surface, unfocusedContainerColor = Palette.Surface,
            disabledContainerColor = Palette.Surface, disabledBorderColor = Palette.Border, disabledTextColor = Palette.TextMuted,
            cursorColor = Palette.Green, focusedPlaceholderColor = Palette.TextFaint, unfocusedPlaceholderColor = Palette.TextFaint,
        ),
    )
    if (ex.type.openEnded || ex.type == ExerciseType.PARAGRAPH) {
        Muted("${text.trim().split(Regex("\\s+")).count { it.isNotBlank() }} words")
    }
    if (enabled) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (ex.hint != null) SecondaryButton(if (showHint) "Hide hint" else "Hint", Modifier.weight(1f)) { showHint = !showHint }
            PrimaryButton("Check", Modifier.weight(2f), enabled = text.isNotBlank()) { onSubmit(text) }
        }
        if (showHint && ex.hint != null) Note(ex.hint!!)
    }
}

@Composable
private fun ArrangeInput(ex: Exercise, enabled: Boolean, onSubmit: (String) -> Unit) {
    val chosen = remember { mutableStateListOf<Int>() }
    val ending = ex.answers.firstOrNull()?.trim()?.lastOrNull()?.takeIf { it in ".?!" }?.toString() ?: "."
    Box(
        Modifier.fillMaxWidth().heightIn(min = 76.dp).clip(RoundedCornerShape(18.dp)).background(Palette.Surface)
            .border(1.dp, if (chosen.isEmpty()) Palette.Border else Palette.Green.copy(alpha = 0.45f), RoundedCornerShape(18.dp)).padding(16.dp),
        contentAlignment = Alignment.CenterStart,
    ) {
        Text(
            if (chosen.isEmpty()) "Tap the words in order" else chosen.joinToString(" ") { ex.pieces[it] } + ending,
            style = MaterialTheme.typography.titleMedium,
            color = if (chosen.isEmpty()) Palette.TextFaint else Palette.Text,
        )
    }
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        ex.pieces.forEachIndexed { i, p ->
            val used = i in chosen
            Chip(p, selected = used, enabled = enabled) { if (used) chosen.remove(i) else chosen.add(i) }
        }
    }
    if (enabled) Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        SecondaryButton("Reset", Modifier.weight(1f)) { chosen.clear() }
        PrimaryButton("Check", Modifier.weight(2f), enabled = chosen.size == ex.pieces.size) {
            onSubmit(chosen.joinToString(" ") { ex.pieces[it] } + ending)
        }
    }
}

@Composable
private fun OrderInput(ex: Exercise, enabled: Boolean, onSubmit: (String) -> Unit) {
    val chosen = remember { mutableStateListOf<Int>() }
    Muted("Tap the ideas in the order they should come. Tap again to remove.")
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        ex.pieces.forEachIndexed { i, p ->
            val pos = chosen.indexOf(i)
            Surface(
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable(enabled = enabled) {
                    if (pos >= 0) chosen.remove(i) else chosen.add(i)
                },
                shape = RoundedCornerShape(12.dp),
                color = if (pos >= 0) Palette.GreenDeep else Palette.Surface,
                border = BorderStroke(1.dp, if (pos >= 0) Palette.Green else Palette.Border),
            ) {
                Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(28.dp).clip(RoundedCornerShape(50)).background(if (pos >= 0) Palette.Green else Palette.SurfaceHighest), contentAlignment = Alignment.Center) {
                        Text(if (pos >= 0) "${pos + 1}" else "", color = Palette.Charcoal, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.width(12.dp))
                    Text(p, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
    if (enabled) Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        SecondaryButton("Reset", Modifier.weight(1f)) { chosen.clear() }
        PrimaryButton("Check", Modifier.weight(2f), enabled = chosen.size == ex.pieces.size) {
            onSubmit(chosen.joinToString("\n") { ex.pieces[it] })
        }
    }
}

@Composable
fun Chip(text: String, selected: Boolean, enabled: Boolean = true, onClick: () -> Unit) {
    Surface(
        modifier = Modifier.clip(RoundedCornerShape(12.dp)).clickable(enabled = enabled, onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        color = if (selected) Palette.Charcoal else Palette.SurfaceHigh,
        border = BorderStroke(1.dp, if (selected) Palette.Border else Palette.BorderStrong),
    ) {
        Text(text, Modifier.padding(horizontal = 16.dp, vertical = 11.dp), style = MaterialTheme.typography.bodyLarge, color = if (selected) Palette.TextFaint else Palette.Text)
    }
}

/** A selectable chip that highlights when chosen (filters, ratings). */
@Composable
fun ToggleChip(text: String, selected: Boolean, enabled: Boolean = true, onClick: () -> Unit) {
    Surface(
        modifier = Modifier.clip(RoundedCornerShape(50)).clickable(enabled = enabled, onClick = onClick),
        shape = RoundedCornerShape(50),
        color = if (selected) Palette.GreenDeep else Palette.SurfaceHigh,
        border = BorderStroke(1.dp, if (selected) Palette.Green else Palette.Border),
    ) {
        Text(text, Modifier.padding(horizontal = 16.dp, vertical = 9.dp), style = MaterialTheme.typography.labelLarge, color = if (selected) Palette.GreenSoft else Palette.Text)
    }
}

// ------------------------------------------------------------------------------------------------
// Correction display: original, corrected, individual mistakes, why, rule, examples, tip, practice

fun verdictColor(v: Verdict): Color = when (v) {
    Verdict.CORRECT, Verdict.CORRECT_WITH_NOTES, Verdict.NO_ISSUES_FOUND -> Palette.Green
    Verdict.CANNOT_ASSESS -> Palette.Amber
    Verdict.NEEDS_WORK, Verdict.INCORRECT -> Palette.Rose
}

@Composable
fun CorrectionView(c: Correction, ex: Exercise, showFindings: Boolean = true, onPractice: (String) -> Unit) {
    val data = appContainer().repository.data
    val appear = remember(c) { MutableTransitionState(false).apply { targetState = true } }
    AnimatedVisibility(appear, enter = fadeIn(tween(220)) + expandVertically(tween(260)) + scaleIn(tween(260), initialScale = 0.96f)) {
        val vc = verdictColor(c.verdict)
        val good = c.verdict.countsAsCorrect
        Row(
            Modifier.fillMaxWidth().clip(RoundedCornerShape(20.dp))
                .background(Brush.linearGradient(listOf(vc.copy(alpha = 0.20f), vc.copy(alpha = 0.06f))))
                .border(1.dp, vc.copy(alpha = 0.35f), RoundedCornerShape(20.dp)).padding(16.dp),
            verticalAlignment = Alignment.Top,
        ) {
            Box(Modifier.size(36.dp).clip(CircleShape).background(vc), contentAlignment = Alignment.Center) {
                Icon(
                    if (good) Icons.Rounded.Check else if (c.verdict == Verdict.CANNOT_ASSESS) Icons.Rounded.Info else Icons.Rounded.Close,
                    contentDescription = null, tint = Palette.Charcoal, modifier = Modifier.size(20.dp),
                )
            }
            Spacer(Modifier.width(14.dp))
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(c.verdict.title, style = MaterialTheme.typography.titleMedium, color = vc)
                Text(c.message, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }

    if (c.original.isNotBlank() && ex.type != ExerciseType.MULTIPLE_CHOICE) {
        Panel {
            SectionTitle("Original")
            Text(c.original, style = MaterialTheme.typography.bodyLarge)
            if (c.corrected != null && c.corrected != c.original && !c.verdict.countsAsCorrect) {
                SectionTitle("Corrected")
                Text(c.corrected!!, style = MaterialTheme.typography.bodyLarge, color = Palette.GreenSoft)
            }
        }
    }

    if (showFindings && c.errors.isNotEmpty()) {
        SectionTitle("Individual mistakes")
        c.errors.forEachIndexed { i, f ->
            val rule = data.rule(f.ruleId)
            Panel {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(24.dp).clip(CircleShape).background(Palette.Rose.copy(alpha = 0.16f)), contentAlignment = Alignment.Center) {
                        Text("${i + 1}", style = MaterialTheme.typography.labelMedium, color = Palette.Rose)
                    }
                    Spacer(Modifier.width(10.dp))
                    Text(f.category.title, style = MaterialTheme.typography.titleSmall, color = Palette.Rose)
                }
                DiffLine(f.wrong, f.right)
                SectionTitle("Why it is incorrect"); Text(f.why, style = MaterialTheme.typography.bodyMedium)
                if (rule != null) {
                    SectionTitle("Rule: ${rule.title}"); Text(rule.rule, style = MaterialTheme.typography.bodyMedium)
                    SectionTitle("More correct examples"); BulletList(rule.correct.take(3))
                    SectionTitle("Learning tip")
                    Row(
                        Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(Palette.Amber.copy(alpha = 0.08f)).padding(12.dp),
                    ) { Text(rule.tip, style = MaterialTheme.typography.bodyMedium, color = Palette.Amber) }
                    if (data.exercisesForRule(rule.id).any { !it.openEnded && it.id != ex.id }) {
                        SmallTextButton("Additional practice: ${rule.title} →") { onPractice(rule.id) }
                    }
                }
            }
        }
    }

    if (c.notes.isNotEmpty()) {
        Panel {
            SectionTitle("Small notes")
            c.notes.forEach { n -> Text("• ${n.why}", style = MaterialTheme.typography.bodyMedium, color = Palette.TextMuted) }
        }
    }

    if (c.requirementChecks.isNotEmpty()) {
        Panel {
            SectionTitle("Task checks")
            c.requirementChecks.forEach { r ->
                Row(verticalAlignment = Alignment.Top) {
                    Text(if (r.met) "✓" else "✗", color = if (r.met) Palette.Green else Palette.Rose, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text(r.requirement.label, style = MaterialTheme.typography.bodyMedium)
                        r.detail?.let { Text(it, style = MaterialTheme.typography.bodySmall, color = Palette.TextMuted) }
                    }
                }
            }
        }
    }

    val modelAnswer = c.reference ?: ex.reference
    if (modelAnswer != null && (c.needsSelfRating || !c.verdict.countsAsCorrect) && ex.type != ExerciseType.MULTIPLE_CHOICE) {
        Panel {
            SectionTitle(if (ex.openEnded) "Model answer" else "Expected answer")
            Text(modelAnswer, style = MaterialTheme.typography.bodyLarge, color = Palette.GreenSoft)
            if (ex.openEnded) Note("Your answer can be different and still be good. Compare structure, accuracy and clarity.")
        }
    }
    if (ex.type == ExerciseType.MULTIPLE_CHOICE && !c.verdict.countsAsCorrect) {
        Panel { SectionTitle("Correct answer"); Text(ex.answers.first(), color = Palette.GreenSoft) }
    }
    c.explanation?.takeIf { showFindings && it.isNotBlank() && c.errors.none { e -> e.why == it } }?.let {
        Panel { SectionTitle("Explanation"); Text(it, style = MaterialTheme.typography.bodyMedium) }
    }
}

/** Summary shown when a practice run ends. */
@Composable
fun RunSummary(vm: RunnerViewModel, onDone: () -> Unit, extra: @Composable ColumnScope.() -> Unit = {}) {
    val correct = vm.results.count { it.correction.verdict.countsAsCorrect }
    val pct = (vm.averageScore * 100).toInt()
    Celebrate(enabled = vm.results.isNotEmpty() && pct >= 70) {
    Column(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp))
            .background(if (pct >= 80) Palette.GoldGradient else Palette.HeroGradient)
            .border(1.dp, (if (pct >= 80) Palette.Amber else Palette.Green).copy(alpha = 0.3f), RoundedCornerShape(28.dp))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        ProgressRing(vm.averageScore.toFloat(), size = 120.dp, stroke = 10.dp, color = if (pct >= 80) Palette.Amber else Palette.Green) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("$pct%", style = MaterialTheme.typography.headlineMedium)
                Text("score", style = MaterialTheme.typography.bodySmall, color = Palette.TextMuted)
            }
        }
        Text("Session complete", style = MaterialTheme.typography.headlineSmall)
        Text(
            when { vm.results.isEmpty() -> "Nothing to review this time."; pct >= 90 -> "Outstanding work."; pct >= 70 -> "Strong session — keep going."; else -> "Every mistake is now a revision item." },
            style = MaterialTheme.typography.bodyMedium, color = Palette.TextMuted,
        )
        Text("${(vm.averageScore * 100).toInt()}% average · $correct of ${vm.results.size} correct or acceptable", style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center)
        Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(Palette.Charcoal.copy(alpha = 0.35f)).padding(vertical = 12.dp)) {
            MetricStrip(listOf("$correct" to "correct", "${vm.results.size - correct}" to "to review", "${vm.results.flatMap { it.correction.errors }.size}" to "saved"))
        }
        Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) { extra() }
    }
    }
    val mistakes = vm.results.flatMap { it.correction.errors }
    if (mistakes.isNotEmpty()) {
        SectionTitle("Saved to your Mistake Library")
        Panel(spacing = 6.dp) { mistakes.groupBy { it.category }.forEach { (cat, list) -> KeyValue(cat.title, "${list.size}") } }
        Note("Each mistake is scheduled for revision. Items you repeat come back sooner.")
    }
    if (vm.results.isEmpty()) Muted("There was nothing to practise here right now.")
    PrimaryButton("Done", onClick = onDone)
}

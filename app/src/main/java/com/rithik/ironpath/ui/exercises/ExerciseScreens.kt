package com.rithik.ironpath.ui.exercises

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rithik.ironpath.AppContainer
import com.rithik.ironpath.data.db.*
import com.rithik.ironpath.data.repo.ExerciseDetail
import com.rithik.ironpath.domain.catalog.ExerciseCatalog
import com.rithik.ironpath.domain.model.*
import com.rithik.ironpath.domain.progression.ExercisePerformance
import com.rithik.ironpath.domain.progression.PrType
import com.rithik.ironpath.ui.components.*
import com.rithik.ironpath.ui.illustration.*
import com.rithik.ironpath.ui.navigation.ipViewModel
import com.rithik.ironpath.ui.theme.Ip
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlin.math.abs

/* ------------------------------------------------------------------ library */

class LibraryViewModel(private val c: AppContainer) : ViewModel() {
    val query = MutableStateFlow("")
    val muscle = MutableStateFlow<Muscle?>(null)
    val equipment = MutableStateFlow<Equipment?>(null)
    val difficulty = MutableStateFlow<Difficulty?>(null)

    init { viewModelScope.launch { c.seed() } }

    val items: StateFlow<List<ExerciseEntity>> = combine(c.exercises.all, query, muscle, equipment, difficulty) { all, q, m, e, d ->
        all.filter { x ->
            (q.isBlank() || x.name.contains(q.trim(), ignoreCase = true)) &&
                (m == null || x.primaryMuscle == m.name || m.name in Csv.strings(x.secondaryCsv)) &&
                (e == null || e.name in Csv.strings(x.equipmentCsv)) &&
                (d == null || x.difficulty == d.name)
        }.sortedWith(compareBy({ m != null && it.primaryMuscle != m.name }, { it.name }))
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val total: StateFlow<Int> = c.exercises.all.map { it.size }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)
}

@Composable
fun ExerciseLibraryScreen(open: (String) -> Unit) {
    val vm = ipViewModel { LibraryViewModel(it) }
    val items by vm.items.collectAsState()
    val total by vm.total.collectAsState()
    val q by vm.query.collectAsState()
    val m by vm.muscle.collectAsState()
    val e by vm.equipment.collectAsState()
    val d by vm.difficulty.collectAsState()
    val c = Ip.colors
    Column(Modifier.fillMaxSize().statusBarsPadding()) {
        Column(Modifier.padding(horizontal = 16.dp, vertical = 10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("EXERCISES", style = MaterialTheme.typography.headlineLarge)
            Text("$total exercises with technique, mistakes, safety and illustrations – all offline.", style = MaterialTheme.typography.bodySmall, color = c.textMuted)
            OutlinedTextField(q, { vm.query.value = it }, leadingIcon = { Icon(Icons.Filled.Search, null) }, placeholder = { Text("Search exercises") },
                singleLine = true, modifier = Modifier.fillMaxWidth().testTag("exercise_search"))
            ChoiceChips(listOf<Muscle?>(null) + Muscle.entries, m, { it?.label ?: "All muscles" }, { vm.muscle.value = it })
            ChoiceChips(listOf<Equipment?>(null) + Equipment.entries, e, { it?.label ?: "Any equipment" }, { vm.equipment.value = it })
            ChoiceChips(listOf<Difficulty?>(null) + Difficulty.entries, d, { it?.label ?: "All levels" }, { vm.difficulty.value = it })
        }
        LazyColumn(contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp), verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.testTag("exercise_list")) {
            if (items.isEmpty()) item { EmptyState("No exercises match", "Try a different search or clear a filter.") }
            items(items, key = { it.id }) { x ->
                val ex = ExerciseCatalog.find(x.id)
                IpCard(onClick = { open(x.id) }, modifier = Modifier.fillMaxWidth(), padding = 10.dp) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (ex != null) ExerciseFigure(ex.illustration.template, IllustrationMode.FINISH, Modifier.size(64.dp), "${x.name} illustration")
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(x.name, style = MaterialTheme.typography.titleMedium)
                            Text("${enumOr(x.primaryMuscle, Muscle.CHEST).label} · ${enumOr(x.pattern, MovementPattern.SQUAT).label}", style = MaterialTheme.typography.bodySmall, color = c.textMuted)
                        }
                        Pill(enumOr(x.difficulty, Difficulty.BEGINNER).label)
                    }
                }
            }
        }
    }
}

/* ------------------------------------------------------------------ detail */

data class DetailState(
    val detail: ExerciseDetail? = null,
    val history: List<ExercisePerformance> = emptyList(),
    val records: List<PersonalRecordEntity> = emptyList(),
    val unavailable: Boolean = false,
    val increment: Double? = null
)

class DetailViewModel(private val c: AppContainer, private val id: String) : ViewModel() {
    private val loaded = MutableStateFlow(DetailState())
    val state: StateFlow<DetailState> = combine(loaded, c.profiles.profileEntity, c.exercises.observeRule(id)) { s, p, rule ->
        s.copy(unavailable = p?.let { id in Csv.strings(it.unavailableExercisesCsv) } == true, increment = rule?.incrementKg)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DetailState())

    init {
        viewModelScope.launch {
            c.seed()
            loaded.value = DetailState(c.exercises.detail(id), c.workouts.performanceHistory(id, 6), c.db.workoutDao().records(id))
        }
    }

    fun setUnavailable(v: Boolean) = viewModelScope.launch {
        val e = c.profiles.entity() ?: return@launch
        val ids = Csv.strings(e.unavailableExercisesCsv).toSet().let { if (v) it + id else it - id }
        c.db.profileDao().upsert(e.copy(unavailableExercisesCsv = Csv.ofStrings(ids), updatedAtMs = c.time.now()))
    }

    fun setIncrement(v: Double?) = viewModelScope.launch { c.exercises.setIncrement(id, v) }
}

@Composable
fun ExerciseDetailScreen(id: String, back: () -> Unit, open: (String) -> Unit) {
    val vm = ipViewModel(key = "ex_$id") { DetailViewModel(it, id) }
    val s by vm.state.collectAsState()
    val c = Ip.colors
    val ex = ExerciseCatalog.find(id)
    Column(Modifier.fillMaxSize().statusBarsPadding()) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(4.dp)) {
            IconButton(onClick = back) { Icon(Icons.Filled.ArrowBack, "Back") }
            Text(ex?.name ?: "Exercise", style = MaterialTheme.typography.titleLarge, maxLines = 1)
        }
        val d = s.detail
        if (ex == null || d == null) { EmptyState("Loading…", ""); return@Column }
        Column(Modifier.verticalScroll(rememberScrollState()).padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            IllustrationPanel(ex, d.illustrations[IllustrationKind.CORRECT_VS_INCORRECT])
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Pill(ex.difficulty.label); Pill(ex.pattern.label); Pill(if (ex.kind == ExerciseKind.COMPOUND) "Compound" else "Isolation")
            }
            KeyValue("Primary muscle", ex.primaryMuscle.label)
            if (ex.secondaryMuscles.isNotEmpty()) KeyValue("Secondary", ex.secondaryMuscles.joinToString { it.label })
            KeyValue("Equipment", ex.equipment.joinToString { it.label })
            KeyValue("Recommended", "${ex.recommendedSets.first}–${ex.recommendedSets.last} sets × ${ex.recommendedReps.first}–${ex.recommendedReps.last} ${if (ex.timed) "sec" else "reps"}" + if (ex.unilateral) " per side" else "")
            KeyValue("Rest", "${ex.restSeconds} s")
            TechniqueText(d.instructions)
            Variations("Easier variations", d.instructions[InstructionType.EASIER].orEmpty(), open)
            Variations("Harder variations", d.instructions[InstructionType.HARDER].orEmpty(), open)
            Variations("Alternative exercises", d.instructions[InstructionType.ALTERNATIVE].orEmpty(), open)

            SectionLabel("Your gym")
            IpCard(Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("Not available at my gym", style = MaterialTheme.typography.titleSmall)
                        Text("Future programs will use an equivalent exercise.", style = MaterialTheme.typography.bodySmall, color = c.textMuted)
                    }
                    Switch(s.unavailable, vm::setUnavailable, modifier = Modifier.testTag("unavailable_switch"))
                }
                if (ex.loadType.isExternallyLoaded) {
                    Spacer(Modifier.height(8.dp))
                    Text("Smallest weight jump you can make", style = MaterialTheme.typography.titleSmall)
                    ChoiceChips(listOf<Double?>(null, 1.0, 1.25, 2.0, 2.5, 5.0), s.increment, { it?.let { v -> "${fmtKg(v)} kg" } ?: "Default ${fmtKg(ex.loadType.defaultIncrementKg)} kg" }, vm::setIncrement)
                }
            }

            SectionLabel("Your history")
            if (s.history.isEmpty()) Text("No logged sessions yet.", color = c.textMuted, style = MaterialTheme.typography.bodyMedium)
            s.history.forEach { h ->
                Text("${java.time.LocalDate.ofEpochDay(h.epochDay)}: " + h.completedSets.joinToString("  ") { (if (it.weightKg > 0) "${fmtKg(it.weightKg)}×" else "") + it.reps },
                    style = MaterialTheme.typography.bodyMedium)
            }
            val best = s.records.groupBy { it.type }.mapValues { (_, v) -> v.maxBy { it.value } }
            if (best.isNotEmpty()) {
                SectionLabel("Personal records")
                best.forEach { (t, r) -> KeyValue(enumOr(t, PrType.HEAVIEST_WEIGHT).label, if (t == PrType.MOST_REPS.name) "${r.reps} reps" else "${fmtKg(r.value)} (${fmtKg(r.weightKg)}×${r.reps})") }
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun TechniqueText(ins: Map<InstructionType, List<String>>) {
    val c = Ip.colors
    SectionLabel("Starting position")
    Text(ins[InstructionType.START]?.firstOrNull().orEmpty(), style = MaterialTheme.typography.bodyMedium)
    SectionLabel("Execution")
    BulletList(ins[InstructionType.STEP].orEmpty(), numbered = true)
    SectionLabel("Breathing")
    Text(ins[InstructionType.BREATHING]?.firstOrNull().orEmpty(), style = MaterialTheme.typography.bodyMedium)
    SectionLabel("Range of motion")
    Text(ins[InstructionType.RANGE_OF_MOTION]?.firstOrNull().orEmpty(), style = MaterialTheme.typography.bodyMedium)
    SectionLabel("Correct posture")
    BulletList(ins[InstructionType.POSTURE].orEmpty())
    SectionLabel("Common mistakes")
    BulletList(ins[InstructionType.MISTAKE].orEmpty(), color = c.text)
    SectionLabel("Safety")
    BulletList(ins[InstructionType.SAFETY].orEmpty(), color = c.warning)
}

@Composable
private fun Variations(title: String, refs: List<String>, open: (String) -> Unit) {
    if (refs.isEmpty()) return
    SectionLabel(title)
    MultiChips(refs, emptySet(), { ExerciseCatalog.find(it)?.name ?: it }, { r -> if (ExerciseCatalog.find(r) != null) open(r) })
}

/** Compact technique view used inside the workout screen. */
@Composable
fun TechniqueContent(ex: Exercise) {
    val c = Ip.colors
    Text(ex.name, style = MaterialTheme.typography.headlineSmall)
    Spacer(Modifier.height(8.dp))
    IllustrationPanel(ex, null)
    SectionLabel("Setup"); Text(ex.startingPosition, style = MaterialTheme.typography.bodyMedium)
    SectionLabel("Execution"); BulletList(ex.execution, numbered = true)
    SectionLabel("Breathing"); Text(ex.breathing, style = MaterialTheme.typography.bodyMedium)
    SectionLabel("Common mistakes"); BulletList(ex.commonMistakes)
    SectionLabel("Safety"); BulletList(ex.safety, color = c.warning)
}

private val tabs = listOf("Start", "Finish", "Movement", "Muscles", "Right vs wrong")

/** Reusable illustration component: any exercise with a pose template gets all five views without new UI code. */
@Composable
fun IllustrationPanel(ex: Exercise, faultRow: ExerciseIllustrationEntity?) {
    var tab by remember(ex.id) { mutableIntStateOf(2) }
    val c = Ip.colors
    val t = ex.illustration.template
    val spec = PoseLibrary.spec(t)
    IpCard(Modifier.fillMaxWidth(), padding = 10.dp) {
        ScrollableTabRow(selectedTabIndex = tab, edgePadding = 0.dp, containerColor = c.surface, contentColor = c.text) {
            tabs.forEachIndexed { i, label -> Tab(selected = tab == i, onClick = { tab = i }, text = { Text(label) }, modifier = Modifier.testTag("ill_tab_$i")) }
        }
        Spacer(Modifier.height(8.dp))
        val box = Modifier.fillMaxWidth().aspectRatio(1.15f)
        when (tab) {
            0 -> ExerciseFigure(t, IllustrationMode.START, box, "Starting position of ${ex.name}")
            1 -> ExerciseFigure(t, IllustrationMode.FINISH, box, "Finishing position of ${ex.name}")
            2 -> ExerciseFigure(t, IllustrationMode.MOVEMENT, box, "Animated movement of ${ex.name}")
            3 -> MuscleMap(ex.primaryMuscle, ex.secondaryMuscles, box)
            else -> {
                val caption = PoseLibrary.faultCaption(t)
                if (caption == null) {
                    IllustrationPlaceholder(faultRow?.caption ?: "Correct-vs-incorrect drawing not available yet for this exercise. See Common mistakes below.", box)
                } else {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                            ExerciseFigure(t, correctModeFor(spec!!), Modifier.fillMaxWidth().aspectRatio(0.9f), "Correct technique")
                            Text("✓ CORRECT", style = MaterialTheme.typography.labelMedium, color = c.success)
                        }
                        Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                            ExerciseFigure(t, IllustrationMode.FAULT, Modifier.fillMaxWidth().aspectRatio(0.9f), "Incorrect technique: $caption")
                            Text("✗ AVOID", style = MaterialTheme.typography.labelMedium, color = c.danger)
                        }
                    }
                    Text(caption, style = MaterialTheme.typography.bodyMedium, color = c.text, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth().padding(top = 6.dp))
                }
            }
        }
        val legend = buildList {
            spec?.viewLabel?.let { add(it) }
            if (tab <= 2) spec?.guides?.forEach { add("- - ${it.label}") }
            if (tab == 0 && spec?.track != null && spec.isStatic.not()) add("→ direction of movement")
            if (tab == 1) add("Faint outline: starting position")
            if (tab == 3) add("Bright: primary muscle (${ex.primaryMuscle.label}) · faded: secondary muscles · left: front, right: back")
            if (spec?.isStatic == true && tab <= 2) add("Hold this position for the target time")
        }
        legend.forEach { Text(it, style = MaterialTheme.typography.bodySmall, color = c.textMuted) }
        if (spec == null) Text("No drawing exists for this exercise yet – the panels show placeholders.", style = MaterialTheme.typography.bodySmall, color = c.warning)
    }
}

/** The correct reference for a fault drawing is whichever end position it was derived from. */
private fun correctModeFor(spec: PoseSpec): IllustrationMode {
    val f = spec.fault?.pose ?: return IllustrationMode.FINISH
    fun dist(p: Pose) = abs(p.hipX - f.hipX) + abs(p.hipY - f.hipY) + abs(p.trunk - f.trunk) / 90f + abs(p.th - f.th) / 90f
    return if (dist(spec.start) < dist(spec.finish)) IllustrationMode.START else IllustrationMode.FINISH
}

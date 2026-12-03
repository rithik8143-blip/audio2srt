package com.rithik.ironpath.ui.nutrition

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChevronLeft
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rithik.ironpath.AppContainer
import com.rithik.ironpath.data.db.MealType
import com.rithik.ironpath.data.db.NutritionEntryEntity
import com.rithik.ironpath.data.db.enumOr
import com.rithik.ironpath.data.repo.DayNutrition
import com.rithik.ironpath.domain.model.DietPreference
import com.rithik.ironpath.domain.model.UserProfile
import com.rithik.ironpath.domain.nutrition.*
import com.rithik.ironpath.ui.components.*
import com.rithik.ironpath.ui.navigation.ipViewModel
import com.rithik.ironpath.ui.progress.BarChart
import com.rithik.ironpath.ui.theme.Ip
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import kotlin.math.roundToInt

@OptIn(ExperimentalCoroutinesApi::class)
class NutritionViewModel(private val c: AppContainer) : ViewModel() {
    val date = MutableStateFlow(c.time.today())
    val profile: StateFlow<UserProfile?> = c.profiles.profile.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)
    val foods: StateFlow<List<Food>> = c.nutrition.foods.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val day: StateFlow<DayNutrition> = date.flatMapLatest { c.nutrition.day(it.toEpochDay()) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DayNutrition(emptyList()))
    val week: StateFlow<List<NutritionEntryEntity>> = date.flatMapLatest { d -> c.nutrition.range(d.minusDays(6).toEpochDay(), d.toEpochDay()) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init { viewModelScope.launch { c.nutrition.seedIfNeeded() } }

    fun shift(days: Long) { date.value = date.value.plusDays(days).let { if (it.isAfter(c.time.today())) c.time.today() else it } }
    fun log(meal: MealType, food: Food, grams: Double, label: String) = viewModelScope.launch { c.nutrition.log(date.value.toEpochDay(), meal, food, grams, label) }
    fun delete(id: Long) = viewModelScope.launch { c.nutrition.delete(id) }
    fun addCustom(food: Food) = viewModelScope.launch { c.nutrition.addCustomFood(food) }
}

private val dateFmt = DateTimeFormatter.ofPattern("EEE d MMM")

@Composable
fun NutritionScreen() {
    val vm = ipViewModel { NutritionViewModel(it) }
    val profile by vm.profile.collectAsState()
    val day by vm.day.collectAsState()
    val week by vm.week.collectAsState()
    val date by vm.date.collectAsState()
    val foods by vm.foods.collectAsState()
    val c = Ip.colors
    var addMeal by remember { mutableStateOf<MealType?>(null) }
    var showWhy by remember { mutableStateOf(false) }
    val p = profile
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).statusBarsPadding().padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("NUTRITION", style = MaterialTheme.typography.headlineLarge)
        if (p == null) { EmptyState("No profile", "Finish onboarding first."); return@Column }
        val t = remember(p) { NutritionCalculator.targets(p) }
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { vm.shift(-1) }) { Icon(Icons.Filled.ChevronLeft, "Previous day") }
            Text(if (date == LocalDate.now()) "Today" else date.format(dateFmt), style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
            IconButton(onClick = { vm.shift(1) }) { Icon(Icons.Filled.ChevronRight, "Next day") }
        }
        IpCard(Modifier.fillMaxWidth(), highlighted = true) {
            Row(verticalAlignment = Alignment.Bottom) {
                Text("${day.kcal.roundToInt()}", style = MaterialTheme.typography.displayMedium, modifier = Modifier.testTag("kcal_eaten"))
                Text(" / ${t.calories} kcal", style = MaterialTheme.typography.titleMedium, color = c.textMuted, modifier = Modifier.padding(bottom = 8.dp))
            }
            ProgressLine((day.kcal / t.calories).toFloat())
            Spacer(Modifier.height(10.dp))
            Macro("Protein", day.protein, t.proteinG)
            Macro("Carbohydrates", day.carbs, t.carbsG)
            Macro("Fat", day.fat, t.fatG)
            Text("Water target: about ${"%.1f".format(t.waterMl / 1000.0)} L", style = MaterialTheme.typography.bodySmall, color = c.textMuted, modifier = Modifier.padding(top = 6.dp))
            TextButton(onClick = { showWhy = !showWhy }) { Text(if (showWhy) "Hide how targets are calculated" else "How are these calculated?") }
            if (showWhy) BulletList(t.explanation)
        }
        t.warnings.forEach { InfoBanner(it, warning = it != t.warnings.first()) }

        MealType.entries.forEach { meal ->
            val entries = day.entries.filter { enumOr(it.meal, MealType.SNACKS) == meal }
            SectionLabel("${meal.label} · ${entries.sumOf { it.kcal }.roundToInt()} kcal", trailing = {
                TextButton(onClick = { addMeal = meal }, modifier = Modifier.testTag("add_${meal.name}")) { Icon(Icons.Filled.Add, null); Text(" Add") }
            })
            entries.forEach { e ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(e.foodName, style = MaterialTheme.typography.titleSmall)
                        Text("${e.quantityLabel} · ${e.kcal.roundToInt()} kcal · P ${e.proteinG.roundToInt()} g · C ${e.carbsG.roundToInt()} g · F ${e.fatG.roundToInt()} g", style = MaterialTheme.typography.bodySmall, color = c.textMuted)
                    }
                    IconButton(onClick = { vm.delete(e.id) }) { Icon(Icons.Filled.Delete, "Delete ${e.foodName}", tint = c.textMuted) }
                }
            }
        }

        SectionLabel("Last 7 days")
        val days = (6 downTo 0).map { date.minusDays(it.toLong()) }
        val byDay = week.groupBy { it.epochDay }
        BarChart(days.map { d -> d.format(DateTimeFormatter.ofPattern("EEE")).take(2) to byDay[d.toEpochDay()].orEmpty().sumOf { it.kcal } }, Modifier.fillMaxWidth().height(140.dp), target = t.calories.toDouble())
        val logged = days.filter { byDay[it.toEpochDay()] != null }
        if (logged.isNotEmpty()) {
            KeyValue("Days logged", "${logged.size} / 7")
            KeyValue("Average calories (logged days)", "${logged.map { byDay[it.toEpochDay()]!!.sumOf { e -> e.kcal } }.average().roundToInt()} kcal")
            KeyValue("Average protein (logged days)", "${logged.map { byDay[it.toEpochDay()]!!.sumOf { e -> e.proteinG } }.average().roundToInt()} g")
        }
        Text(FoodDatabase.SOURCE_NOTE, style = MaterialTheme.typography.bodySmall, color = c.textMuted)
        Text("IRONPATH does not recommend supplements. A food-first diet covers the needs of most people who train.", style = MaterialTheme.typography.bodySmall, color = c.textMuted)
        Spacer(Modifier.height(16.dp))
    }
    val meal = addMeal
    if (meal != null && p != null) AddFoodDialog(meal, foods, p.diet, onDismiss = { addMeal = null }, onAdd = { f, g, l -> vm.log(meal, f, g, l); addMeal = null }, onCustom = vm::addCustom)
}

@Composable
private fun Macro(name: String, eaten: Double, target: Int) {
    val c = Ip.colors
    Column(Modifier.padding(vertical = 4.dp)) {
        Row { Text(name, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f)); Text("${eaten.roundToInt()} / $target g", style = MaterialTheme.typography.bodySmall, color = c.textMuted) }
        ProgressLine((eaten / target).toFloat(), height = 6.dp, color = if (name == "Protein") c.accent else c.steel)
    }
}

@Composable
private fun AddFoodDialog(meal: MealType, foods: List<Food>, diet: DietPreference, onDismiss: () -> Unit, onAdd: (Food, Double, String) -> Unit, onCustom: (Food) -> Unit) {
    var query by remember { mutableStateOf("") }
    var allDiets by remember { mutableStateOf(false) }
    var picked by remember { mutableStateOf<Food?>(null) }
    var custom by remember { mutableStateOf(false) }
    val results = remember(query, allDiets, foods) { FoodDatabase.search(query, if (allDiets) null else diet, foods).take(40) }
    val f = picked
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (f == null) "Add to ${meal.label}" else f.name) },
        text = {
            when {
                custom -> CustomFoodForm(onSave = { food -> onCustom(food); picked = food; custom = false })
                f == null -> Column {
                    OutlinedTextField(query, { query = it }, placeholder = { Text("Search: roti, dal, paneer…") }, singleLine = true, modifier = Modifier.fillMaxWidth().testTag("food_search"))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(allDiets, { allDiets = it }); Text("Show foods outside my diet (${diet.label.substringBefore(" (")})", style = MaterialTheme.typography.bodySmall)
                    }
                    LazyColumn(Modifier.heightIn(max = 320.dp)) {
                        items(results, key = { it.id }) { food ->
                            ListItem(
                                headlineContent = { Text(food.name) },
                                supportingContent = { Text("${food.kcal.roundToInt()} kcal · P ${fmtKg(food.protein)} g per 100 g" + if (food.isCustom) " · custom" else "") },
                                modifier = Modifier.clickable { picked = food }.testTag("food_${food.id}")
                            )
                        }
                        item { TextButton(onClick = { custom = true }) { Text("+ Create a custom food") } }
                    }
                }
                else -> QuantityPicker(f, onAdd)
            }
        },
        confirmButton = {},
        dismissButton = { TextButton(onClick = { if (picked != null) picked = null else if (custom) custom = false else onDismiss() }) { Text(if (picked != null || custom) "Back" else "Close") } }
    )
}

@Composable
private fun QuantityPicker(f: Food, onAdd: (Food, Double, String) -> Unit) {
    var serving by remember(f.id) { mutableStateOf(f.servings.firstOrNull()) }
    var count by remember(f.id) { mutableDoubleStateOf(1.0) }
    var gramsText by remember(f.id) { mutableStateOf("100") }
    val grams = serving?.let { it.grams * count } ?: (gramsText.toDoubleOrNull() ?: 0.0)
    val label = serving?.let { "${fmtKg(count)} × ${it.label}" } ?: "${fmtKg(grams)} g"
    val m = NutritionCalculator.macrosFor(f, grams)
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        ChoiceChips(f.servings + listOf<Serving?>(null), serving, { it?.let { s -> "${s.label} (${fmtKg(s.grams)} g)" } ?: "Grams" }, { serving = it })
        if (serving != null) Stepper("servings", fmtKg(count), onMinus = { count = (count - 0.5).coerceAtLeast(0.5) }, onPlus = { count += 0.5 })
        else OutlinedTextField(gramsText, { v -> gramsText = v.filter { it.isDigit() || it == '.' }.take(5) }, label = { Text("Grams") }, singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal))
        Text("${m.calories.roundToInt()} kcal · P ${m.proteinG.roundToInt()} g · C ${m.carbsG.roundToInt()} g · F ${m.fatG.roundToInt()} g (estimate)", style = MaterialTheme.typography.titleSmall)
        BigButton("Add", { if (grams > 0) onAdd(f, grams, label) }, Modifier.fillMaxWidth().testTag("add_food_confirm"), height = 52.dp)
    }
}

@Composable
private fun CustomFoodForm(onSave: (Food) -> Unit) {
    var name by remember { mutableStateOf("") }
    val v = remember { mutableStateListOf("", "", "", "") }
    var tag by remember { mutableStateOf(FoodTag.VEGETARIAN) }
    val labels = listOf("kcal per 100 g", "Protein g / 100 g", "Carbs g / 100 g", "Fat g / 100 g")
    Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        OutlinedTextField(name, { name = it.take(40) }, label = { Text("Food name") }, singleLine = true)
        labels.forEachIndexed { i, l ->
            OutlinedTextField(v[i], { x -> v[i] = x.filter { it.isDigit() || it == '.' }.take(5) }, label = { Text(l) }, singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal))
        }
        ChoiceChips(FoodTag.entries, tag, { it.name.lowercase().replace('_', '-') }, { tag = it })
        val nums = v.map { it.toDoubleOrNull() }
        BigButton("Save food", {
            if (name.isNotBlank() && nums.all { it != null }) onSave(
                Food("custom_" + name.lowercase().filter { it.isLetterOrDigit() } + "_" + System.currentTimeMillis() % 100000, name.trim(), FoodCategory.SNACKS, tag,
                    nums[0]!!, nums[1]!!, nums[2]!!, nums[3]!!, listOf(Serving("100 g", 100.0)), isCustom = true)
            )
        }, Modifier.fillMaxWidth(), enabled = name.isNotBlank() && nums.all { it != null }, height = 52.dp)
    }
}

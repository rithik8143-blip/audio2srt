package com.rithik.ironpath.ui.profile

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rithik.ironpath.AppContainer
import com.rithik.ironpath.BuildConfig
import com.rithik.ironpath.data.prefs.Settings
import com.rithik.ironpath.data.prefs.ThemeMode
import com.rithik.ironpath.domain.model.*
import com.rithik.ironpath.ui.components.*
import com.rithik.ironpath.ui.navigation.ipViewModel
import com.rithik.ironpath.ui.theme.Ip
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalDate

class ProfileViewModel(private val c: AppContainer) : ViewModel() {
    val profile: StateFlow<UserProfile?> = c.profiles.profile.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)
    val settings: StateFlow<Settings> = c.settings.settings.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), Settings())
    val message = MutableStateFlow<String?>(null)

    fun save(p: UserProfile) = viewModelScope.launch {
        val regenerated = c.profiles.update(p)
        message.value = if (regenerated) "Saved. Your program was rebuilt for the new settings – workout history is kept." else "Saved."
    }
    fun theme(m: ThemeMode) = viewModelScope.launch { c.settings.setTheme(m) }
    fun keepScreenOn(v: Boolean) = viewModelScope.launch { c.settings.setKeepScreenOn(v) }

    fun export(write: suspend (String) -> Unit) = viewModelScope.launch {
        try { write(c.backup.export()); message.value = "Backup saved." } catch (e: Exception) { message.value = "Backup failed: ${e.message}" }
    }

    fun restore(read: suspend () -> String, done: () -> Unit) = viewModelScope.launch {
        try {
            val r = c.backup.restore(read())
            message.value = "Restored ${r.sessions} workouts, ${r.sets} sets, ${r.nutritionEntries} meals and ${r.recoveryEntries} check-ins."
            done()
        } catch (e: Exception) { message.value = "Restore failed – nothing was changed. ${e.message ?: ""}" }
    }
}

@Composable
fun ProfileScreen(back: () -> Unit, openReassess: () -> Unit, restarted: () -> Unit) {
    val vm = ipViewModel { ProfileViewModel(it) }
    val p by vm.profile.collectAsState()
    val settings by vm.settings.collectAsState()
    val msg by vm.message.collectAsState()
    val c = Ip.colors
    val context = LocalContext.current
    var confirmRestore by remember { mutableStateOf<android.net.Uri?>(null) }

    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        if (uri != null) vm.export { text -> withContext(Dispatchers.IO) { context.contentResolver.openOutputStream(uri)?.use { it.write(text.toByteArray()) } } }
    }
    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri -> confirmRestore = uri }

    Column(Modifier.fillMaxSize().statusBarsPadding()) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(4.dp)) {
            IconButton(onClick = back) { Icon(Icons.Filled.ArrowBack, "Back") }
            Text("Profile & settings", style = MaterialTheme.typography.titleLarge)
        }
        val profile = p
        Column(Modifier.verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            msg?.let { InfoBanner(it) }
            if (profile != null) ProfileEditor(profile, vm::save)
            BigButton("Request level reassessment", openReassess, Modifier.fillMaxWidth(), secondary = true)

            SectionLabel("Appearance & workout")
            ChoiceChips(ThemeMode.entries, settings.themeMode, { it.label }, vm::theme)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Keep screen on during workouts", modifier = Modifier.weight(1f))
                Switch(settings.keepScreenOn, vm::keepScreenOn)
            }

            SectionLabel("Your data")
            Text("Everything is stored only on this phone and works offline. No account is needed. Export a backup file to keep your records safe or move them to a new phone.", style = MaterialTheme.typography.bodySmall, color = c.textMuted)
            BigButton("Export backup", { exportLauncher.launch("ironpath-backup-${LocalDate.now()}.json") }, Modifier.fillMaxWidth(), secondary = true)
            BigButton("Restore from backup", { importLauncher.launch(arrayOf("application/json", "text/plain", "*/*")) }, Modifier.fillMaxWidth(), secondary = true)

            SectionLabel("About")
            Text("IRONPATH ${BuildConfig.VERSION_NAME}", style = MaterialTheme.typography.titleSmall)
            Text("IRONPATH gives general training and nutrition guidance. It is not medical advice and cannot assess your posture or diagnose injuries. Consult a qualified professional if you have a medical condition, are pregnant, or feel pain.", style = MaterialTheme.typography.bodySmall, color = c.textMuted)
            Spacer(Modifier.height(24.dp))
        }
    }
    val uri = confirmRestore
    if (uri != null) AlertDialog(
        onDismissRequest = { confirmRestore = null },
        title = { Text("Replace all data?") },
        text = { Text("Restoring replaces your current profile, program and history with the backup. This cannot be undone – export a backup first if unsure.") },
        confirmButton = {
            TextButton(onClick = {
                confirmRestore = null
                vm.restore({ withContext(Dispatchers.IO) { context.contentResolver.openInputStream(uri)?.use { it.readBytes().decodeToString() } ?: error("Could not read file") } }, restarted)
            }) { Text("Restore", color = c.danger) }
        },
        dismissButton = { TextButton(onClick = { confirmRestore = null }) { Text("Cancel") } }
    )
}

@Composable
private fun ProfileEditor(p: UserProfile, save: (UserProfile) -> Unit) {
    var weight by remember(p) { mutableStateOf(p.weightKg.toString()) }
    var height by remember(p) { mutableStateOf(p.heightCm.toString()) }
    var age by remember(p) { mutableStateOf(p.age.toString()) }
    var objective by remember(p) { mutableStateOf(p.objective) }
    var goal by remember(p) { mutableStateOf(p.weightGoal) }
    var activity by remember(p) { mutableStateOf(p.activity) }
    var minutes by remember(p) { mutableIntStateOf(p.sessionMinutes) }
    var equipment by remember(p) { mutableStateOf(p.equipment) }
    var limits by remember(p) { mutableStateOf(p.limitations) }
    var diet by remember(p) { mutableStateOf(p.diet) }
    var medical by remember(p) { mutableStateOf(p.hasMedicalConditions) }
    var unavailable by remember(p) { mutableStateOf(p.unavailableExerciseIds) }
    SectionLabel("Body")
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        listOf(Triple("Age", age) { v: String -> age = v }, Triple("Height cm", height) { v: String -> height = v }, Triple("Weight kg", weight) { v: String -> weight = v })
            .forEach { (l, v, set) ->
                OutlinedTextField(v, { x -> set(x.filter { it.isDigit() || it == '.' }.take(6)) }, label = { Text(l) }, singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal), modifier = Modifier.weight(1f))
            }
    }
    SectionLabel("Goals")
    ChoiceChips(Objective.entries, objective, { it.label }, { objective = it })
    ChoiceChips(WeightGoal.entries, goal, { it.label }, { goal = it })
    ChoiceChips(ActivityLevel.entries, activity, { it.label }, { activity = it })
    SectionLabel("Training")
    ChoiceChips(listOf(45, 60, 75, 90), minutes, { "$it min" }, { minutes = it })
    MultiChips(Equipment.entries.filter { it != Equipment.BODYWEIGHT }, equipment, { it.label }, { e -> equipment = if (e in equipment) equipment - e else equipment + e })
    if (unavailable.isNotEmpty()) {
        Text("Marked unavailable at your gym (tap to make available again):", style = MaterialTheme.typography.bodySmall, color = Ip.colors.textMuted)
        MultiChips(unavailable.toList(), unavailable, { com.rithik.ironpath.domain.catalog.ExerciseCatalog.find(it)?.name ?: it }, { id -> unavailable = unavailable - id })
    }
    SectionLabel("Health & diet")
    MultiChips(Joint.entries, limits, { it.label }, { j -> limits = if (j in limits) limits - j else limits + j })
    Row(verticalAlignment = Alignment.CenterVertically) { Text("Medical condition", modifier = Modifier.weight(1f)); Switch(medical, { medical = it }) }
    ChoiceChips(DietPreference.entries, diet, { it.label.substringBefore(" (") }, { diet = it })
    val valid = age.toIntOrNull()?.let { it in 13..100 } == true && height.toDoubleOrNull()?.let { it in 120.0..230.0 } == true && weight.toDoubleOrNull()?.let { it in 30.0..250.0 } == true
    BigButton("Save profile", {
        save(p.copy(age = age.toInt(), heightCm = height.toDouble(), weightKg = weight.toDouble(), objective = objective, weightGoal = goal,
            activity = activity, sessionMinutes = minutes, equipment = equipment + Equipment.BODYWEIGHT, limitations = limits, diet = diet,
            hasMedicalConditions = medical, unavailableExerciseIds = unavailable))
    }, Modifier.fillMaxWidth(), enabled = valid)
    Text("Changing level, goal, equipment, session length or limitations rebuilds your program from this week. History is never deleted.", style = MaterialTheme.typography.bodySmall, color = Ip.colors.textMuted)
}

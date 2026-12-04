package com.rithik.academy.ui

import android.Manifest
import android.app.TimePickerDialog
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.rithik.academy.ai.AiException
import com.rithik.academy.ai.AiOrchestrator
import com.rithik.academy.ai.DefaultModels
import com.rithik.academy.ai.Pricing
import com.rithik.academy.ai.ProviderId
import com.rithik.academy.ai.Tier
import com.rithik.academy.backup.BackupFormat
import com.rithik.academy.data.ThemeMode
import com.rithik.academy.reminders.Reminders
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun SettingsScreen(nav: NavHostController) {
    val app = app()
    val s by app.prefs.flow.collectAsState()
    val keysVersion by app.secrets.changes.collectAsState()
    val spent by remember { app.db.usage().spentSinceFlow(AiOrchestrator.monthStart()) }.collectAsState(0.0)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val uri = LocalUriHandler.current
    val keyInput = remember { mutableStateMapOf<ProviderId, String>() }
    val check = remember { mutableStateMapOf<ProviderId, String>() }
    val models = remember { mutableStateMapOf<ProviderId, List<String>>() }
    var pickModel by remember { mutableStateOf<Pair<ProviderId, Tier>?>(null) }
    var backupMsg by remember { mutableStateOf<String?>(null) }
    var restoreCheck by remember { mutableStateOf<BackupFormat.Check.Ok?>(null) }

    val notifPerm = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        app.prefs.update { it.copy(reminderEnabled = granted) }
        Reminders.schedule(context)
    }
    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { u ->
        if (u != null) scope.launch {
            backupMsg = runCatching { app.backup.export(u, app.versionName) }
                .fold({ c -> "Backup saved and verified: ${c.values.sum()} records. API keys are not included." }, { "Backup failed: ${it.message}" })
        }
    }
    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { u ->
        if (u != null) scope.launch {
            when (val c = app.backup.inspect(u)) {
                is BackupFormat.Check.Ok -> restoreCheck = c
                is BackupFormat.Check.Bad -> backupMsg = c.reason
            }
        }
    }

    ScrollPage("Settings", nav) {
        SectionTitle("Appearance")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ThemeMode.values().forEach { m ->
                FilterChip(s.theme == m, { app.prefs.update { it.copy(theme = m) } }, { Text(m.name.lowercase().replaceFirstChar { it.uppercase() }) })
            }
        }

        SectionTitle("AI providers")
        Muted("Bring your own API key. Keys are encrypted with Android Keystore, never backed up, and only sent to that provider. Requests go straight from this phone to the provider.")
        ProviderId.values().forEach { p ->
            val has = remember(keysVersion) { app.secrets.has(p) }
            InfoCard(Modifier.padding(top = 10.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(p.label, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                    if (has) Chip("Key saved")
                }
                if (p == ProviderId.GEMINI) Muted("Free tier available. Supports web research with sources.")
                if (p == ProviderId.ANTHROPIC) Muted("Paid. Supports web research with sources.")
                if (p == ProviderId.OPENAI) Muted("Paid. Web research not wired up yet for OpenAI.")
                TextButton(onClick = { runCatching { uri.openUri(p.keyUrl) } }) { Text("Get a key") }
                OutlinedTextField(keyInput[p] ?: "", { keyInput[p] = it }, Modifier.fillMaxWidth(), singleLine = true,
                    placeholder = { Text(if (has) "Paste a new key to replace" else "Paste API key") },
                    visualTransformation = PasswordVisualTransformation())
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 6.dp)) {
                    Button(enabled = !keyInput[p].isNullOrBlank(), onClick = { app.secrets.set(p, keyInput[p]); keyInput[p] = ""; check.remove(p) }) { Text("Save") }
                    OutlinedButton(enabled = has, onClick = {
                        check[p] = "Checking…"
                        scope.launch {
                            check[p] = try {
                                val list = withContext(Dispatchers.IO) { app.ai.providers.getValue(p).listModels(app.secrets.get(p) ?: "") }
                                models[p] = list
                                "Working. ${list.size} models available."
                            } catch (e: AiException) { e.message ?: "Failed" } catch (e: Exception) { "Failed: ${e.message}" }
                        }
                    }) { Text("Check") }
                    if (has) TextButton(onClick = { app.secrets.set(p, null); check.remove(p) }) { Text("Remove") }
                }
                check[p]?.let { Muted(it, Modifier.padding(top = 4.dp)) }
                if (has) {
                    Spacer(Modifier.height(8.dp))
                    Text("Models (tap to change)", style = MaterialTheme.typography.labelLarge)
                    Tier.values().forEach { t ->
                        val m = s.modelFor(p, t) ?: DefaultModels.of(p, t)
                        Row(Modifier.fillMaxWidth().clickable { pickModel = p to t }.padding(vertical = 6.dp)) {
                            Text(t.label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                            Text(m + if (s.modelFor(p, t) == null) " (default)" else "", style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.secondary)
                        }
                    }
                }
            }
        }
        SectionTitle("Routing")
        Muted("Simple tasks use the fast tier, lessons and teaching the standard tier, analysis and simulations the reasoning tier, research a web-capable provider. Your preferred provider is tried first; if it's down, the next one with a key is used.")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 6.dp)) {
            ProviderId.values().forEach { p -> FilterChip(s.preferredProvider == p, { app.prefs.update { it.copy(preferredProvider = p) } }, { Text(p.label.substringAfterLast(' ')) }) }
        }

        SectionTitle("Monthly AI budget")
        var budget by remember(s.monthlyBudgetInr) { mutableStateOf(s.monthlyBudgetInr.toString()) }
        var rate by remember(s.inrPerUsd) { mutableStateOf(s.inrPerUsd.toString()) }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(budget, { budget = it.filter(Char::isDigit) }, Modifier.weight(1f), label = { Text("Budget ₹ / month") },
                singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            OutlinedTextField(rate, { rate = it }, Modifier.weight(1f), label = { Text("₹ per US$") }, singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal))
        }
        TextButton(onClick = {
            app.prefs.update { it.copy(monthlyBudgetInr = budget.toIntOrNull() ?: it.monthlyBudgetInr, inrPerUsd = rate.toDoubleOrNull() ?: it.inrPerUsd) }
        }) { Text("Save budget") }
        Stat("Spent this month (estimate)", inr(spent))
        Progress((spent / s.monthlyBudgetInr.coerceAtLeast(1)).toFloat())
        Muted("When a request would go over budget, the app stops and asks you first. It never raises the budget by itself. This is a client-side estimate — also set a spending cap in your provider's console, because only the provider's bill is exact.",
            Modifier.padding(top = 6.dp))
        TextButton(onClick = { nav.navigate("usage") }) { Text("Usage details") }

        SectionTitle("Daily reminder")
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Remind me to study", style = MaterialTheme.typography.bodyLarge)
                Muted("One gentle notification a day. No streaks.")
            }
            Switch(s.reminderEnabled, { on ->
                if (on && Build.VERSION.SDK_INT >= 33) notifPerm.launch(Manifest.permission.POST_NOTIFICATIONS)
                else { app.prefs.update { it.copy(reminderEnabled = on) }; Reminders.schedule(context) }
            })
        }
        TextButton(enabled = s.reminderEnabled, onClick = {
            TimePickerDialog(context, { _, h, m -> app.prefs.update { it.copy(reminderHour = h, reminderMinute = m) }; Reminders.schedule(context) },
                s.reminderHour, s.reminderMinute, false).show()
        }) { Text("Time: %02d:%02d".format(s.reminderHour, s.reminderMinute)) }

        SectionTitle("Backup & restore")
        Muted("Manual only — nothing is uploaded. A backup file holds your lessons, progress, notes, memory, conversations, projects and settings (not API keys). Keep it somewhere safe, e.g. your Drive.")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 6.dp)) {
            Button(onClick = { exportLauncher.launch("academy-backup-${com.rithik.academy.mentor.LearnService.today()}.json") }) { Text("Create backup") }
            OutlinedButton(onClick = { importLauncher.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) }) { Text("Restore…") }
        }

        SectionTitle("Memory & privacy")
        TextButton(onClick = { nav.navigate("memory") }) { Text("View, edit, export or delete learning memory") }
        Muted("No account, no analytics, no automatic sync. The only network traffic is AI requests you trigger; each answer shows which provider and model produced it.")

        SectionTitle("About")
        Muted("Personal AI Business Academy ${app.versionName}. Built from your master prompt; the full spec and architecture live in the GitHub repo under academy/.")
    }

    pickModel?.let { (p, t) ->
        var text by remember(p, t) { mutableStateOf(s.modelFor(p, t) ?: "") }
        val list = models[p].orEmpty()
        AlertDialog(
            onDismissRequest = { pickModel = null },
            title = { Text("${p.label} · ${t.label}") },
            text = {
                Column {
                    OutlinedTextField(text, { text = it }, singleLine = true, label = { Text("Model id") },
                        placeholder = { Text(DefaultModels.of(p, t)) })
                    val price = Pricing.of(text.ifBlank { DefaultModels.of(p, t) })
                    Muted("Estimate used for budgeting: $${price.inUsd} in / $${price.outUsd} out per million tokens.", Modifier.padding(top = 4.dp))
                    if (list.isEmpty()) Muted("Tap “Check” on the provider to load the models your key can use.", Modifier.padding(top = 6.dp))
                    else Column(Modifier.heightIn(max = 260.dp).verticalScroll(rememberScrollState()).padding(top = 6.dp)) {
                        list.forEach { m ->
                            Text(m, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.fillMaxWidth().clickable { text = m }.padding(vertical = 6.dp))
                            HorizontalDivider()
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    app.prefs.update { it.copy(modelOverrides = it.modelOverrides + ("${p.name}:${t.name}" to text.trim())) }
                    pickModel = null
                }) { Text(if (text.isBlank()) "Use default" else "Save") }
            },
            dismissButton = { TextButton(onClick = { pickModel = null }) { Text("Cancel") } },
        )
    }
    backupMsg?.let { msg ->
        AlertDialog(onDismissRequest = { backupMsg = null }, title = { Text("Backup") }, text = { Text(msg) },
            confirmButton = { TextButton(onClick = { backupMsg = null }) { Text("OK") } })
    }
    restoreCheck?.let { ok ->
        AlertDialog(
            onDismissRequest = { restoreCheck = null },
            title = { Text("Restore this backup?") },
            text = {
                Text("Created ${dateTime(ok.createdAt)} (app ${ok.appVersion}). Checksum verified.\n\n" +
                    ok.counts.filter { it.value > 0 }.entries.joinToString("\n") { "${it.key}: ${it.value}" } +
                    "\n\nThis REPLACES everything currently in the app. Create a backup of the current data first if you might need it.")
            },
            confirmButton = {
                TextButton(onClick = {
                    restoreCheck = null
                    scope.launch {
                        backupMsg = runCatching { app.backup.restore(ok) }.fold({ "Restore complete." }, { "Restore failed, nothing was changed: ${it.message}" })
                        Reminders.schedule(context)
                    }
                }) { Text("Replace my data") }
            },
            dismissButton = { TextButton(onClick = { restoreCheck = null }) { Text("Cancel") } },
        )
    }
}

@Composable
fun UsageScreen(nav: NavHostController) {
    val app = app()
    val usage by app.db.usage().all().collectAsState(emptyList())
    val s by app.prefs.flow.collectAsState()
    val since = remember { AiOrchestrator.monthStart() }
    val month = usage.filter { it.createdAt >= since }
    ScrollPage("AI usage", nav) {
        Muted("Costs are estimates from token counts × list prices × your ₹/US$ rate. Your provider's billing page is the real number.")
        SectionTitle("This month")
        Stat("Requests", "${month.size}")
        Stat("Estimated spend", "${inr(month.sumOf { it.costInr })} of ${inr(s.monthlyBudgetInr.toDouble())}")
        Stat("Remaining (estimate)", inr((s.monthlyBudgetInr - month.sumOf { it.costInr }).coerceAtLeast(0.0)))
        if (month.sumOf { it.costInr } >= s.monthlyBudgetInr * 0.8) Text("You're above 80% of your budget.", color = MaterialTheme.colorScheme.error)
        SectionTitle("By model")
        month.groupBy { "${it.provider} · ${it.model}" }.forEach { (k, list) ->
            Stat(k, "${list.size} req · ${inr(list.sumOf { it.costInr })}")
        }
        SectionTitle("By task")
        month.groupBy { it.taskType }.forEach { (k, list) -> Stat(k.lowercase().replace('_', ' '), "${list.size} · ${inr(list.sumOf { it.costInr })}") }
        SectionTitle("Recent requests")
        usage.take(40).forEach { u ->
            Text("${dateTime(u.createdAt)} · ${u.model} · ${u.inputTokens}+${u.outputTokens} tok · ${inr(u.costInr)}",
                style = MaterialTheme.typography.bodySmall)
        }
    }
}

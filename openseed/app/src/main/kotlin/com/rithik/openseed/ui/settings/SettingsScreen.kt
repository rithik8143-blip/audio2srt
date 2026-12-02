package com.rithik.openseed.ui.settings

import android.Manifest
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.rithik.openseed.BuildConfig
import com.rithik.openseed.OpenSeedApp
import com.rithik.openseed.data.AppSettings
import com.rithik.openseed.data.StorageMode
import com.rithik.openseed.data.ThemeMode
import com.rithik.openseed.engine.TorrentEngine
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen() {
    val ctx = LocalContext.current
    val c = (ctx.applicationContext as OpenSeedApp).container
    val s by c.settings.settings.collectAsState(initial = AppSettings())
    val scope = rememberCoroutineScope()
    fun update(engine: Boolean = false, f: (AppSettings) -> AppSettings) = scope.launch {
        c.settings.update(f)
        if (engine) c.downloads.applySettings()
    }

    // Re-check storage permission when returning from the system settings page.
    var hasPublic by remember { mutableStateOf(c.downloads.hasPublicStorageAccess()) }
    var savePath by remember { mutableStateOf("") }
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    LaunchedEffect(s.storage) {
        lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            hasPublic = c.downloads.hasPublicStorageAccess()
            savePath = c.downloads.saveDir().absolutePath
        }
    }
    val legacyPerm = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { hasPublic = it }
    fun requestPublic() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            runCatching {
                ctx.startActivity(Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION, Uri.parse("package:${ctx.packageName}")))
            }.onFailure { ctx.startActivity(Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION)) }
        } else legacyPerm.launch(Manifest.permission.WRITE_EXTERNAL_STORAGE)
    }

    LazyColumn(Modifier.fillMaxSize().statusBarsPadding(), contentPadding = PaddingValues(16.dp, 12.dp, 16.dp, 32.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item { Text("Settings", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold) }

        item {
            Group("Appearance") {
                Text("Theme", style = MaterialTheme.typography.bodyMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ThemeMode.entries.forEach { m -> FilterChip(s.theme == m, { update { it.copy(theme = m) } }, label = { Text(m.label) }) }
                }
                Toggle("Dynamic colors (Material You)", "Use your wallpaper colors on Android 12+", s.dynamicColor) { v -> update { it.copy(dynamicColor = v) } }
            }
        }

        item {
            Group("Storage location") {
                StorageMode.entries.forEach { m ->
                    FilterChip(s.storage == m, { update { it.copy(storage = m) }; if (m == StorageMode.PUBLIC && !hasPublic) requestPublic() }, label = { Text(m.label) })
                }
                if (s.storage == StorageMode.PUBLIC && !hasPublic) {
                    Text("Permission needed to write to the Downloads folder. Until granted, app storage is used.", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.error)
                    TextButton(onClick = { requestPublic() }) { Text("Grant access") }
                }
                Text("Saving to: $savePath", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("App storage is removed if you uninstall OpenSeed. Use the Downloads folder to keep files.", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }

        item {
            Group("Downloads") {
                var active by remember(s.maxActive) { mutableIntStateOf(s.maxActive) }
                Text("Simultaneous downloads: $active", style = MaterialTheme.typography.bodyMedium)
                Slider(active.toFloat(), { active = it.toInt() }, valueRange = 1f..8f, steps = 6, onValueChangeFinished = { update(engine = true) { it.copy(maxActive = active) } })
                LimitRow("Download speed limit", s.downloadLimitKb) { v -> update(engine = true) { it.copy(downloadLimitKb = v) } }
                LimitRow("Upload speed limit", s.uploadLimitKb) { v -> update(engine = true) { it.copy(uploadLimitKb = v) } }
                Toggle("Wi-Fi only", "Pause transfers on mobile data", s.wifiOnly) { v -> update { it.copy(wifiOnly = v) } }
                Toggle("Keep sharing after download", "Seed completed torrents (uses battery and data)", s.seedAfterDownload) { v -> update(engine = true) { it.copy(seedAfterDownload = v) } }
                Toggle("Notify when complete", null, s.notifyComplete) { v -> update { it.copy(notifyComplete = v) } }
            }
        }

        item {
            Group("Sources") {
                Text("Only publishers that distribute their content legally are searched. Turn sources off to skip them.", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                c.search.sources().forEach { src ->
                    val on = src.id !in s.disabledSources
                    ListItem(
                        headlineContent = { Text(src.name) },
                        supportingContent = { Text(src.legalBasis + "\n" + src.homepage, style = MaterialTheme.typography.labelSmall) },
                        trailingContent = {
                            Switch(on, { v -> update { it.copy(disabledSources = if (v) it.disabledSources - src.id else it.disabledSources + src.id) } })
                        },
                        colors = ListItemDefaults.colors(containerColor = Color.Transparent),
                    )
                }
            }
        }

        item {
            Group("Privacy & data") {
                Text("No account, no analytics, no tracking. Search history stays on this device.", style = MaterialTheme.typography.labelSmall)
                TextButton(onClick = { scope.launch { c.search.clearHistory() } }) { Text("Clear search history") }
                TextButton(onClick = { scope.launch { c.downloads.clearHistory() } }) { Text("Clear removed-download history") }
            }
        }

        item {
            Group("About") {
                Text("OpenSeed ${BuildConfig.VERSION_NAME}", style = MaterialTheme.typography.bodyMedium)
                Text("BitTorrent engine: libtorrent ${runCatching { TorrentEngine.version() }.getOrDefault("?")} (libtorrent4j)", style = MaterialTheme.typography.labelSmall)
                Text("Searches only legal, openly-licensed sources. Respect each item's license shown on its page.", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun Group(title: String, content: @Composable () -> Unit) {
    Surface(shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.surfaceContainerLow, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            content()
        }
    }
}

@Composable
private fun Toggle(title: String, subtitle: String?, value: Boolean, onChange: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyMedium)
            subtitle?.let { Text(it, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant) }
        }
        Switch(value, onChange)
    }
}

private val limits = listOf(0, 256, 512, 1024, 2048, 5120)

@Composable
private fun LimitRow(title: String, valueKb: Int, onChange: (Int) -> Unit) {
    Text(title, style = MaterialTheme.typography.bodyMedium)
    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        limits.forEach { kb ->
            FilterChip(valueKb == kb, { onChange(kb) }, label = { Text(if (kb == 0) "∞" else if (kb >= 1024) "${kb / 1024}M" else "${kb}K") })
        }
    }
}

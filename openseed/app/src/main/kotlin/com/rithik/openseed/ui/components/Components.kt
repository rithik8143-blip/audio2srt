package com.rithik.openseed.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.automirrored.rounded.Help
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.Movie
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Tv
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material.icons.rounded.Wifi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import coil.compose.SubcomposeAsyncImage
import com.rithik.openseed.AppContainer
import com.rithik.openseed.OpenSeedApp
import com.rithik.openseed.core.model.Availability
import com.rithik.openseed.core.model.Category
import com.rithik.openseed.core.model.TorrentResult
import com.rithik.openseed.ui.theme.categoryColors
import java.util.Locale

// ---------------------------------------------------------------- formatting

fun formatBytes(bytes: Long?): String {
    if (bytes == null || bytes < 0) return "—"
    if (bytes < 1024) return "$bytes B"
    val units = arrayOf("KB", "MB", "GB", "TB")
    var v = bytes / 1024.0
    var i = 0
    while (v >= 1024 && i < units.lastIndex) { v /= 1024; i++ }
    return if (v >= 100) String.format(Locale.US, "%.0f %s", v, units[i]) else String.format(Locale.US, "%.1f %s", v, units[i])
}

fun formatSpeed(bps: Long): String = if (bps <= 0) "0 KB/s" else formatBytes(bps) + "/s"

fun formatEta(seconds: Long?): String {
    if (seconds == null || seconds <= 0) return "∞"
    val h = seconds / 3600
    val m = (seconds % 3600) / 60
    val s = seconds % 60
    return when {
        h > 48 -> "${h / 24}d"
        h > 0 -> "${h}h ${m}m"
        m > 0 -> "${m}m ${s}s"
        else -> "${s}s"
    }
}

fun categoryIcon(c: Category): ImageVector = when (c) {
    Category.BOOKS -> Icons.AutoMirrored.Rounded.MenuBook
    Category.AUDIOBOOKS -> Icons.Rounded.Headphones
    Category.MOVIES -> Icons.Rounded.Movie
    Category.TV -> Icons.Rounded.Tv
    Category.MUSIC -> Icons.Rounded.LibraryMusic
    Category.DOCUMENTARIES -> Icons.Rounded.Videocam
    Category.EDUCATION -> Icons.Rounded.School
    Category.SOFTWARE -> Icons.Rounded.Apps
    Category.OTHER -> Icons.AutoMirrored.Rounded.Help
}

// ---------------------------------------------------------------- view models

@Composable
inline fun <reified VM : ViewModel> appViewModel(key: String? = null, crossinline create: (AppContainer) -> VM): VM {
    val app = LocalContext.current.applicationContext as OpenSeedApp
    return viewModel(key = key, factory = viewModelFactory { initializer { create(app.container) } })
}

// ---------------------------------------------------------------- pieces

@Composable
fun Thumb(result: TorrentResult, size: Dp, modifier: Modifier = Modifier) {
    val (c1, c2) = categoryColors(result.category)
    val shape = RoundedCornerShape(14.dp)
    Box(
        modifier
            .size(size)
            .clip(shape)
            .background(Brush.linearGradient(listOf(c1, c2))),
        contentAlignment = Alignment.Center,
    ) {
        Icon(categoryIcon(result.category), null, tint = Color.White.copy(alpha = 0.9f), modifier = Modifier.size(size * 0.42f))
        if (result.thumbnailUrl != null) {
            SubcomposeAsyncImage(
                model = result.thumbnailUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                loading = {},
                error = {},
            )
        }
    }
}

@Composable
fun Pill(text: String, modifier: Modifier = Modifier, container: Color = MaterialTheme.colorScheme.surfaceContainerHighest, content: Color = MaterialTheme.colorScheme.onSurfaceVariant, icon: ImageVector? = null) {
    Surface(color = container, contentColor = content, shape = RoundedCornerShape(50), modifier = modifier) {
        Row(Modifier.padding(horizontal = 8.dp, vertical = 3.dp), verticalAlignment = Alignment.CenterVertically) {
            if (icon != null) { Icon(icon, null, Modifier.size(13.dp)); Spacer(Modifier.width(4.dp)) }
            Text(text, style = MaterialTheme.typography.labelSmall, maxLines = 1)
        }
    }
}

@Composable
fun AvailabilityPill(r: TorrentResult) {
    val cs = MaterialTheme.colorScheme
    val seeds = r.seeders
    when {
        seeds != null -> Pill(
            "$seeds seeders · ${r.leechers ?: 0} leechers",
            container = if (seeds > 0) cs.primaryContainer else cs.errorContainer,
            content = if (seeds > 0) cs.onPrimaryContainer else cs.onErrorContainer,
            icon = if (seeds > 0) Icons.Rounded.Wifi else Icons.Rounded.CloudOff,
        )
        r.availability == Availability.WEB_SEED -> Pill("Always available", container = cs.primaryContainer, content = cs.onPrimaryContainer, icon = Icons.Rounded.CloudDone)
        else -> Pill("Seeders unknown", icon = Icons.Rounded.Public)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ResultCard(r: TorrentResult, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        modifier = modifier.fillMaxWidth().testTag("result"),
    ) {
        Row(Modifier.padding(12.dp)) {
            Thumb(r, 76.dp)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(r.title, style = MaterialTheme.typography.titleMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
                val sub = listOfNotNull(r.creator, r.year?.toString(), r.narrator?.let { "read by $it" }).joinToString(" · ")
                if (sub.isNotBlank()) Text(sub, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(6.dp))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Pill(r.category.label, icon = categoryIcon(r.category))
                    if (r.sizeBytes != null) Pill(formatBytes(r.sizeBytes))
                    r.formats.take(2).forEach { Pill(it) }
                    r.language?.let { Pill(it) }
                    r.resolution?.let { Pill(it) }
                }
                Spacer(Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AvailabilityPill(r)
                    Spacer(Modifier.width(8.dp))
                    val src = (listOf(r.sourceName) + r.alsoFoundIn).joinToString(" + ")
                    Text(src, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
                }
                if (r.editions.isNotEmpty()) {
                    Spacer(Modifier.height(4.dp))
                    Text("+${r.editions.size} other edition${if (r.editions.size > 1) "s" else ""}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                }
            }
        }
    }
}

/** Compact vertical card for horizontal rows (home, recommendations). */
@Composable
fun MiniCard(r: TorrentResult, onClick: () -> Unit) {
    Column(
        Modifier
            .width(132.dp)
            .testTag("mini")
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(4.dp),
    ) {
        Thumb(r, 124.dp)
        Spacer(Modifier.height(6.dp))
        Text(r.title, style = MaterialTheme.typography.labelLarge, maxLines = 2, overflow = TextOverflow.Ellipsis)
        Text(
            listOfNotNull(r.creator, r.year?.toString()).joinToString(" · ").ifBlank { r.category.label },
            style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
fun SectionTitle(text: String, modifier: Modifier = Modifier, action: (@Composable () -> Unit)? = null) {
    Row(modifier.fillMaxWidth().padding(top = 18.dp, bottom = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(text, style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
        action?.invoke()
    }
}

@Composable
fun EmptyState(icon: ImageVector, title: String, body: String, modifier: Modifier = Modifier, action: (@Composable () -> Unit)? = null) {
    Column(modifier.fillMaxWidth().padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            Modifier.size(72.dp).clip(RoundedCornerShape(24.dp)).background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center,
        ) { Icon(icon, null, Modifier.size(36.dp), tint = MaterialTheme.colorScheme.onPrimaryContainer) }
        Spacer(Modifier.height(16.dp))
        Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(6.dp))
        Text(body, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
        if (action != null) { Spacer(Modifier.height(16.dp)); action() }
    }
}

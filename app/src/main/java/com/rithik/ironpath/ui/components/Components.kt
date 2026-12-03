package com.rithik.ironpath.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.rithik.ironpath.ui.theme.Ip

@Composable
fun IpCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    highlighted: Boolean = false,
    padding: Dp = 16.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    val c = Ip.colors
    val shape = RoundedCornerShape(18.dp)
    val base = modifier
        .clip(shape)
        .background(if (highlighted) c.surfaceRaised else c.surface)
        .border(BorderStroke(1.dp, if (highlighted) c.accent.copy(alpha = 0.6f) else c.outline), shape)
    Column(
        modifier = (if (onClick != null) base.clickable(onClick = onClick) else base).padding(padding),
        content = content
    )
}

@Composable
fun SectionLabel(text: String, modifier: Modifier = Modifier, trailing: @Composable (() -> Unit)? = null) {
    Row(modifier.fillMaxWidth().padding(top = 8.dp, bottom = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(text.uppercase(), style = MaterialTheme.typography.labelMedium, color = Ip.colors.textMuted, modifier = Modifier.weight(1f))
        trailing?.invoke()
    }
}

/** Large, high-contrast primary action – sized for sweaty thumbs. */
@Composable
fun BigButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    icon: ImageVector? = null,
    secondary: Boolean = false,
    height: Dp = 60.dp
) {
    val c = Ip.colors
    if (secondary) {
        OutlinedButton(
            onClick = onClick, enabled = enabled, modifier = modifier.heightIn(min = height),
            shape = RoundedCornerShape(16.dp), border = BorderStroke(1.5.dp, c.outline),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = c.text)
        ) { ButtonContent(text, icon) }
    } else {
        Button(
            onClick = onClick, enabled = enabled, modifier = modifier.heightIn(min = height),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = c.accent, contentColor = c.onAccent)
        ) { ButtonContent(text, icon) }
    }
}

@Composable
private fun ButtonContent(text: String, icon: ImageVector?) {
    if (icon != null) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(22.dp))
        Spacer(Modifier.width(10.dp))
    }
    Text(text.uppercase(), style = MaterialTheme.typography.labelLarge, maxLines = 1, overflow = TextOverflow.Ellipsis)
}

@Composable
fun StatTile(label: String, value: String, modifier: Modifier = Modifier, sub: String? = null, accent: Boolean = false) {
    val c = Ip.colors
    IpCard(modifier, padding = 14.dp) {
        Text(label.uppercase(), style = MaterialTheme.typography.labelSmall, color = c.textMuted, maxLines = 1)
        Spacer(Modifier.height(6.dp))
        Text(value, style = MaterialTheme.typography.headlineMedium, color = if (accent) c.accent else c.text, maxLines = 1)
        if (sub != null) Text(sub, style = MaterialTheme.typography.bodySmall, color = c.textMuted, maxLines = 2)
    }
}

@Composable
fun Pill(text: String, modifier: Modifier = Modifier, color: Color = Ip.colors.textMuted, filled: Boolean = false) {
    val c = Ip.colors
    Text(
        text.uppercase(),
        style = MaterialTheme.typography.labelSmall,
        color = if (filled) c.onAccent else color,
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(if (filled) c.accent else color.copy(alpha = 0.12f))
            .padding(horizontal = 10.dp, vertical = 4.dp),
        maxLines = 1
    )
}

/** Horizontally scrolling single-select chips. */
@Composable
fun <T> ChoiceChips(options: List<T>, selected: T?, label: (T) -> String, onSelect: (T) -> Unit, modifier: Modifier = Modifier) {
    Row(modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        options.forEach { o ->
            FilterChip(
                selected = o == selected,
                onClick = { onSelect(o) },
                label = { Text(label(o), style = MaterialTheme.typography.titleSmall) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Ip.colors.accent, selectedLabelColor = Ip.colors.onAccent
                ),
                modifier = Modifier.heightIn(min = 40.dp)
            )
        }
    }
}

/** Wrapping multi-select chips. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun <T> MultiChips(options: List<T>, selected: Set<T>, label: (T) -> String, onToggle: (T) -> Unit, modifier: Modifier = Modifier) {
    FlowRow(modifier, horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        options.forEach { o ->
            FilterChip(
                selected = o in selected,
                onClick = { onToggle(o) },
                label = { Text(label(o), style = MaterialTheme.typography.titleSmall) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Ip.colors.accent, selectedLabelColor = Ip.colors.onAccent
                ),
                modifier = Modifier.heightIn(min = 40.dp)
            )
        }
    }
}

/** Large − value + control for weights and reps: usable one-handed between sets. */
@Composable
fun Stepper(
    label: String,
    value: String,
    onMinus: () -> Unit,
    onPlus: () -> Unit,
    modifier: Modifier = Modifier,
    onValueClick: (() -> Unit)? = null
) {
    val c = Ip.colors
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label.uppercase(), style = MaterialTheme.typography.labelSmall, color = c.textMuted)
        Spacer(Modifier.height(4.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            RoundIconButton(Icons.Filled.Remove, "Decrease $label", onMinus)
            Text(
                value,
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center,
                maxLines = 1,
                modifier = Modifier
                    .widthIn(min = 64.dp)
                    .padding(horizontal = 6.dp)
                    .then(if (onValueClick != null) Modifier.clickable(onClick = onValueClick) else Modifier)
                    .semantics { contentDescription = "$label $value" }
            )
            RoundIconButton(Icons.Filled.Add, "Increase $label", onPlus)
        }
    }
}

@Composable
fun RoundIconButton(icon: ImageVector, description: String, onClick: () -> Unit, size: Dp = 48.dp, enabled: Boolean = true) {
    val c = Ip.colors
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(c.surfaceRaised)
            .border(1.dp, c.outline, CircleShape)
            .clickable(enabled = enabled, onClick = onClick)
            .semantics { contentDescription = description },
        contentAlignment = Alignment.Center
    ) { Icon(icon, contentDescription = null, tint = if (enabled) c.text else c.textMuted) }
}

@Composable
fun InfoBanner(text: String, modifier: Modifier = Modifier, warning: Boolean = false) {
    val c = Ip.colors
    val tint = if (warning) c.warning else c.steel
    Row(
        modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(tint.copy(alpha = 0.10f))
            .border(1.dp, tint.copy(alpha = 0.35f), RoundedCornerShape(14.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Icon(if (warning) Icons.Filled.Warning else Icons.Filled.Info, contentDescription = null, tint = tint, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(10.dp))
        Text(text, style = MaterialTheme.typography.bodyMedium, color = c.text)
    }
}

@Composable
fun EmptyState(title: String, body: String, modifier: Modifier = Modifier, action: (@Composable () -> Unit)? = null) {
    val c = Ip.colors
    Column(modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, style = MaterialTheme.typography.titleLarge, color = c.text, textAlign = TextAlign.Center)
        Spacer(Modifier.height(6.dp))
        Text(body, style = MaterialTheme.typography.bodyMedium, color = c.textMuted, textAlign = TextAlign.Center)
        if (action != null) { Spacer(Modifier.height(14.dp)); action() }
    }
}

@Composable
fun ProgressLine(fraction: Float, modifier: Modifier = Modifier, color: Color = Ip.colors.accent, height: Dp = 8.dp) {
    val c = Ip.colors
    Box(modifier.fillMaxWidth().height(height).clip(RoundedCornerShape(50)).background(c.surfaceRaised)) {
        Box(Modifier.fillMaxWidth(fraction.coerceIn(0f, 1f)).fillMaxHeight().clip(RoundedCornerShape(50)).background(color))
    }
}

@Composable
fun KeyValue(key: String, value: String, modifier: Modifier = Modifier) {
    Row(modifier.fillMaxWidth().padding(vertical = 3.dp)) {
        Text(key, style = MaterialTheme.typography.bodyMedium, color = Ip.colors.textMuted, modifier = Modifier.weight(1f))
        Text(value, style = MaterialTheme.typography.bodyMedium, color = Ip.colors.text, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.End)
    }
}

@Composable
fun BulletList(items: List<String>, modifier: Modifier = Modifier, numbered: Boolean = false, color: Color = Ip.colors.text) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        items.forEachIndexed { i, t ->
            Row {
                Text(if (numbered) "${i + 1}." else "•", style = MaterialTheme.typography.bodyMedium, color = Ip.colors.accent, modifier = Modifier.width(24.dp))
                Text(t, style = MaterialTheme.typography.bodyMedium, color = color)
            }
        }
    }
}

fun fmtKg(v: Double?): String = when {
    v == null -> "—"
    v % 1.0 == 0.0 -> v.toInt().toString()
    else -> "%.1f".format(v)
}

fun fmtDuration(seconds: Long): String {
    val s = seconds.coerceAtLeast(0)
    return if (s >= 3600) "%d:%02d:%02d".format(s / 3600, (s % 3600) / 60, s % 60) else "%d:%02d".format(s / 60, s % 60)
}

package com.rithik.englishmastery.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.rithik.englishmastery.core.model.CefrLevel
import com.rithik.englishmastery.ui.theme.Palette

// ------------------------------------------------------------------------------------------------
// Motion helpers

/** Gentle press feedback: the element scales down slightly while pressed. */
fun Modifier.pressScale(source: MutableInteractionSource, pressedScale: Float = 0.975f): Modifier = composed {
    val pressed by source.collectIsPressedAsState()
    val s by animateFloatAsState(if (pressed) pressedScale else 1f, spring(stiffness = 700f), label = "press")
    graphicsLayer { scaleX = s; scaleY = s }
}

/** A hairline border that is a touch brighter at the top, giving cards a sense of depth on the dark canvas. */
private val CardEdge = Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.075f), Color.White.copy(alpha = 0.025f)))

// ------------------------------------------------------------------------------------------------
// Layout

@Composable
fun Screen(
    title: String,
    onBack: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
    scroll: Boolean = true,
    content: @Composable ColumnScope.() -> Unit,
) {
    val topLevel = onBack == null
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        title, maxLines = 1, overflow = TextOverflow.Ellipsis,
                        style = if (topLevel) MaterialTheme.typography.headlineSmall else MaterialTheme.typography.titleMedium,
                    )
                },
                navigationIcon = {
                    if (onBack != null) {
                        IconButton(onClick = onBack) {
                            Box(
                                Modifier.size(38.dp).clip(CircleShape).background(Palette.SurfaceHigh).border(1.dp, Palette.Border, CircleShape),
                                contentAlignment = Alignment.Center,
                            ) { Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back", modifier = Modifier.size(20.dp)) }
                        }
                    }
                },
                actions = actions,
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = Palette.Text,
                    navigationIconContentColor = Palette.Text,
                    actionIconContentColor = Palette.TextMuted,
                ),
            )
        },
    ) { pad ->
        val base = Modifier.fillMaxSize().padding(pad)
        Column(
            modifier = (if (scroll) base.verticalScroll(rememberScrollState()) else base).padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Spacer(Modifier.height(2.dp))
            content()
            Spacer(Modifier.height(28.dp))
        }
    }
}

/** The basic card. `highlight` gives the jade hero treatment for the most important card on a screen. */
@Composable
fun Panel(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    highlight: Boolean = false,
    padding: Dp = 18.dp,
    spacing: Dp = 10.dp,
    content: @Composable ColumnScope.() -> Unit,
) {
    val shape = RoundedCornerShape(20.dp)
    val source = remember { MutableInteractionSource() }
    var m = modifier.fillMaxWidth()
    if (onClick != null) m = m.pressScale(source)
    m = m.clip(shape)
    m = if (highlight) m.background(Palette.HeroGradient).border(1.dp, Palette.Green.copy(alpha = 0.28f), shape)
    else m.background(Palette.Surface).border(BorderStroke(1.dp, CardEdge), shape)
    if (onClick != null) m = m.clickable(interactionSource = source, indication = androidx.compose.material3.ripple(color = Palette.Green), onClick = onClick)
    Column(m.padding(padding), verticalArrangement = Arrangement.spacedBy(spacing), content = content)
}

@Composable
fun SectionTitle(text: String, modifier: Modifier = Modifier) {
    Text(text.uppercase(), style = MaterialTheme.typography.labelSmall, color = Palette.TextMuted, modifier = modifier.padding(top = 10.dp, bottom = 0.dp))
}

@Composable
fun Muted(text: String, modifier: Modifier = Modifier) {
    Text(text, style = MaterialTheme.typography.bodyMedium, color = Palette.TextMuted, modifier = modifier)
}

@Composable
fun Note(text: String) {
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(Palette.SurfaceHigh.copy(alpha = 0.55f)).padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.Top,
    ) {
        Icon(Icons.Rounded.Info, contentDescription = null, tint = Palette.TextFaint, modifier = Modifier.size(16.dp).padding(top = 1.dp))
        Spacer(Modifier.width(10.dp))
        Text(text, style = MaterialTheme.typography.bodySmall, color = Palette.TextMuted)
    }
}

@Composable
fun Pill(text: String, color: Color = Palette.Green, modifier: Modifier = Modifier) {
    Box(
        modifier
            .clip(RoundedCornerShape(50))
            .background(color.copy(alpha = 0.13f))
            .border(1.dp, color.copy(alpha = 0.22f), RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 4.dp),
    ) { Text(text, style = MaterialTheme.typography.labelMedium, color = color, maxLines = 1) }
}

@Composable
fun LevelPill(level: CefrLevel) = Pill(level.code)

/** A progress bar with an animated, gradient fill and an optional threshold marker. Values are 0..1. */
@Composable
fun Meter(value: Float, modifier: Modifier = Modifier, threshold: Float? = null, color: Color = Palette.Green, height: Dp = 8.dp) {
    val v by animateFloatAsState(value.coerceIn(0f, 1f), tween(700, easing = FastOutSlowInEasing), label = "meter")
    Box(modifier.fillMaxWidth().height(height).clip(RoundedCornerShape(50)).background(Palette.SurfaceHighest.copy(alpha = 0.7f))) {
        if (v > 0f) {
            Box(
                Modifier.fillMaxWidth(v).fillMaxHeight().clip(RoundedCornerShape(50))
                    .background(Brush.horizontalGradient(listOf(color.copy(alpha = 0.75f), color))),
            )
        }
        if (threshold != null) {
            Row(Modifier.fillMaxSize()) {
                Spacer(Modifier.fillMaxWidth(threshold.coerceIn(0f, 1f)))
                Box(Modifier.width(2.dp).fillMaxHeight().background(Palette.Text.copy(alpha = 0.75f)))
            }
        }
    }
}

/** A circular progress ring with content in the middle. */
@Composable
fun ProgressRing(
    value: Float,
    modifier: Modifier = Modifier,
    size: Dp = 84.dp,
    stroke: Dp = 8.dp,
    color: Color = Palette.Green,
    track: Color = Palette.SurfaceHighest,
    content: @Composable BoxScope.() -> Unit = {},
) {
    val v by animateFloatAsState(value.coerceIn(0f, 1f), tween(900, easing = FastOutSlowInEasing), label = "ring")
    Box(modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val sw = stroke.toPx()
            val inset = sw / 2
            val arcSize = Size(this.size.width - sw, this.size.height - sw)
            drawArc(track, -90f, 360f, false, Offset(inset, inset), arcSize, style = Stroke(sw))
            if (v > 0f) drawArc(
                Brush.sweepGradient(listOf(color.copy(alpha = 0.7f), color, color.copy(alpha = 0.7f))),
                -90f, 360f * v, false, Offset(inset, inset), arcSize, style = Stroke(sw, cap = StrokeCap.Round),
            )
        }
        content()
    }
}

/** A rounded square with a tinted background holding an icon or letter. */
@Composable
fun IconBadge(color: Color = Palette.Green, size: Dp = 42.dp, content: @Composable BoxScope.() -> Unit) {
    Box(
        Modifier.size(size).clip(RoundedCornerShape(size * 0.32f)).background(color.copy(alpha = 0.14f)).border(1.dp, color.copy(alpha = 0.2f), RoundedCornerShape(size * 0.32f)),
        contentAlignment = Alignment.Center,
        content = content,
    )
}

/** A compact statistic: big number, label and caption. */
@Composable
fun StatTile(value: String, label: String, caption: String, modifier: Modifier = Modifier, accent: Color = Palette.Green, onClick: (() -> Unit)? = null) {
    Panel(modifier, onClick = onClick, padding = 14.dp) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(8.dp).clip(CircleShape).background(accent))
            Spacer(Modifier.width(8.dp))
            Text(label.uppercase(), style = MaterialTheme.typography.labelSmall, color = Palette.TextMuted, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        Text(value, style = MaterialTheme.typography.headlineMedium, color = Palette.Text)
        Text(caption, style = MaterialTheme.typography.bodySmall, color = Palette.TextMuted, maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

// ------------------------------------------------------------------------------------------------
// Buttons

@Composable
fun PrimaryButton(text: String, modifier: Modifier = Modifier, enabled: Boolean = true, onClick: () -> Unit) {
    val source = remember { MutableInteractionSource() }
    val shape = RoundedCornerShape(16.dp)
    Button(
        onClick = onClick, enabled = enabled, interactionSource = source, shape = shape,
        modifier = modifier.fillMaxWidth().heightIn(min = 54.dp).pressScale(source)
            .clip(shape).background(if (enabled) Palette.ActionGradient else Brush.linearGradient(listOf(Palette.SurfaceHigh, Palette.SurfaceHigh))),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent, contentColor = Color(0xFF04201A),
            disabledContainerColor = Color.Transparent, disabledContentColor = Palette.TextFaint,
        ),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
    ) {
        Text(text, style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
    }
}

@Composable
fun SecondaryButton(text: String, modifier: Modifier = Modifier, enabled: Boolean = true, onClick: () -> Unit) {
    val source = remember { MutableInteractionSource() }
    OutlinedButton(
        onClick = onClick, enabled = enabled, interactionSource = source,
        modifier = modifier.fillMaxWidth().heightIn(min = 50.dp).pressScale(source),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, if (enabled) Palette.BorderStrong else Palette.Border),
        colors = ButtonDefaults.outlinedButtonColors(containerColor = Palette.SurfaceHigh.copy(alpha = 0.6f), contentColor = Palette.Text, disabledContentColor = Palette.TextFaint),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
    ) {
        Text(text, style = MaterialTheme.typography.labelLarge, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
    }
}

@Composable
fun SmallTextButton(text: String, onClick: () -> Unit) =
    TextButton(onClick = onClick, contentPadding = PaddingValues(horizontal = 8.dp)) { Text(text, style = MaterialTheme.typography.labelLarge, color = Palette.Green) }

// ------------------------------------------------------------------------------------------------
// Small pieces

@Composable
fun KeyValue(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 2.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = Palette.TextMuted, modifier = Modifier.weight(1f, fill = false))
        Spacer(Modifier.width(12.dp))
        Text(value, style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium), color = Palette.Text, textAlign = androidx.compose.ui.text.style.TextAlign.End)
    }
}

@Composable
fun Dot(color: Color, size: Dp = 10.dp) = Box(Modifier.size(size).clip(CircleShape).background(color))

@Composable
fun Empty(text: String) {
    Panel { Muted(text) }
}

@Composable
fun BulletList(items: List<String>) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        items.forEach {
            Row(verticalAlignment = Alignment.Top) {
                Box(Modifier.padding(top = 8.dp).size(5.dp).clip(CircleShape).background(Palette.Green.copy(alpha = 0.8f)))
                Spacer(Modifier.width(10.dp))
                Text(it, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

/** Unused-surface helper kept for screens that want a plain tonal container. */
@Composable
fun Tonal(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Surface(modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp), color = Palette.SurfaceHigh.copy(alpha = 0.6f)) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp), content = content)
    }
}

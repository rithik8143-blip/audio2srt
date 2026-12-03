package com.rithik.cutwise.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/** Dark editing-suite palette: near-black surfaces, one teal accent, semantic keep/cut/review colours. */
object CW {
    val bg = Color(0xFF0E1013)
    val surface = Color(0xFF16191E)
    val surface2 = Color(0xFF1E2228)
    val line = Color(0xFF2A2F37)
    val text = Color(0xFFE8EAED)
    val muted = Color(0xFF9AA0A8)
    val accent = Color(0xFF2DD4BF)
    val keep = Color(0xFF34D399)
    val cut = Color(0xFFF87171)
    val pause = Color(0xFF60A5FA)
    val review = Color(0xFFFBBF24)
    val wave = Color(0xFF7DD3C8)
}

private val scheme = darkColorScheme(
    primary = CW.accent,
    onPrimary = Color(0xFF00201C),
    primaryContainer = Color(0xFF0F3D38),
    onPrimaryContainer = Color(0xFFB2F5EA),
    secondary = Color(0xFF94A3B8),
    background = CW.bg,
    onBackground = CW.text,
    surface = CW.surface,
    onSurface = CW.text,
    surfaceVariant = CW.surface2,
    onSurfaceVariant = CW.muted,
    surfaceContainer = CW.surface,
    surfaceContainerHigh = CW.surface2,
    surfaceContainerHighest = Color(0xFF262B32),
    surfaceContainerLow = Color(0xFF13161A),
    outline = CW.line,
    outlineVariant = CW.line,
    error = CW.cut,
)

private val type = Typography().let { t ->
    t.copy(
        headlineMedium = t.headlineMedium.copy(fontWeight = FontWeight.SemiBold, letterSpacing = (-0.5).sp),
        titleLarge = t.titleLarge.copy(fontWeight = FontWeight.SemiBold),
        titleMedium = t.titleMedium.copy(fontWeight = FontWeight.SemiBold),
        labelLarge = t.labelLarge.copy(fontWeight = FontWeight.SemiBold),
    )
}

val Mono = TextStyle(fontFamily = FontFamily.Monospace, fontSize = 12.sp)

@Composable
fun CutwiseTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = scheme, typography = type, content = content)
}

package com.rithik.englishmastery.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

object Palette {
    val Charcoal = Color(0xFF121315)
    val Surface = Color(0xFF17191C)
    val SurfaceHigh = Color(0xFF1E2125)
    val SurfaceHighest = Color(0xFF25292E)
    val Border = Color(0xFF2B2F34)
    val Text = Color(0xFFE9E6E1)
    val TextMuted = Color(0xFFA5A29C)
    val TextFaint = Color(0xFF6F6C67)
    val Green = Color(0xFF7FAF92)
    val GreenDeep = Color(0xFF24372C)
    val GreenSoft = Color(0xFFCFE6D7)
    val Amber = Color(0xFFD2B172)
    val Rose = Color(0xFFCF8E7E)
}

private val scheme = darkColorScheme(
    primary = Palette.Green,
    onPrimary = Color(0xFF0E1A13),
    primaryContainer = Palette.GreenDeep,
    onPrimaryContainer = Palette.GreenSoft,
    secondary = Color(0xFF9AB3A4),
    onSecondary = Color(0xFF101814),
    secondaryContainer = Palette.SurfaceHighest,
    onSecondaryContainer = Palette.Text,
    tertiary = Palette.Amber,
    onTertiary = Color(0xFF1E1606),
    background = Palette.Charcoal,
    onBackground = Palette.Text,
    surface = Palette.Charcoal,
    onSurface = Palette.Text,
    surfaceVariant = Palette.SurfaceHigh,
    onSurfaceVariant = Palette.TextMuted,
    surfaceContainerLowest = Palette.Charcoal,
    surfaceContainerLow = Palette.Surface,
    surfaceContainer = Palette.Surface,
    surfaceContainerHigh = Palette.SurfaceHigh,
    surfaceContainerHighest = Palette.SurfaceHighest,
    outline = Color(0xFF3A3F45),
    outlineVariant = Palette.Border,
    error = Palette.Rose,
    onError = Color(0xFF1F0E0A),
)

private val base = Typography()
private val type = Typography(
    headlineSmall = base.headlineSmall.copy(fontWeight = FontWeight.SemiBold, letterSpacing = 0.sp),
    titleLarge = base.titleLarge.copy(fontWeight = FontWeight.SemiBold),
    titleMedium = base.titleMedium.copy(fontWeight = FontWeight.SemiBold),
    titleSmall = base.titleSmall.copy(fontWeight = FontWeight.Medium),
    bodyLarge = base.bodyLarge.copy(lineHeight = 25.sp),
    bodyMedium = base.bodyMedium.copy(lineHeight = 21.sp),
    labelSmall = TextStyle(fontSize = 11.sp, letterSpacing = 0.6.sp, fontWeight = FontWeight.Medium),
)

@Composable
fun EnglishMasteryTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = scheme, typography = type, content = content)
}

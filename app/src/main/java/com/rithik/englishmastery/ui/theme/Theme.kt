package com.rithik.englishmastery.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rithik.englishmastery.R

/**
 * "Ink & Jade" — the English Mastery visual identity.
 * A calm, deep-ink canvas with one confident accent (jade) for progress and actions,
 * a warm gold reserved for achievement, and rose only for corrections.
 * Names kept from the original palette so every screen picks up the new identity.
 */
object Palette {
    // Canvas & surfaces (layered from deepest to highest)
    val Charcoal = Color(0xFF0B0F14)
    val Surface = Color(0xFF131A22)
    val SurfaceHigh = Color(0xFF1A222D)
    val SurfaceHighest = Color(0xFF243040)
    val Border = Color(0xFF222C38)
    val BorderStrong = Color(0xFF2F3B4B)

    // Text
    val Text = Color(0xFFEEF2F6)
    val TextMuted = Color(0xFF97A3B3)
    val TextFaint = Color(0xFF5E6A7A)

    // Brand accent: jade
    val Green = Color(0xFF4FD6A8)
    val GreenBright = Color(0xFF7EE8C3)
    val GreenDeep = Color(0xFF0F332B)
    val GreenSoft = Color(0xFFBDF3DF)

    // Supporting accents (used sparingly)
    val Amber = Color(0xFFF1C36A)
    val Rose = Color(0xFFF08B7F)
    val RoseDeep = Color(0xFF3A1A1A)
    val Sky = Color(0xFF82B6FF)
    val Violet = Color(0xFFB1A2FF)

    /** Primary action gradient. */
    val ActionGradient = Brush.horizontalGradient(listOf(Color(0xFF5FE0B2), Color(0xFF38C6A0)))
    /** Hero / highlight surface gradient. */
    val HeroGradient = Brush.linearGradient(listOf(Color(0xFF123B33), Color(0xFF13202A), Color(0xFF131A22)))
    /** Achievement gradient for completion screens. */
    val GoldGradient = Brush.linearGradient(listOf(Color(0xFF3A2E14), Color(0xFF1A1F27)))
}

val Jakarta = FontFamily(
    Font(R.font.jakarta_500, FontWeight.Medium),
    Font(R.font.jakarta_600, FontWeight.SemiBold),
    Font(R.font.jakarta_700, FontWeight.Bold),
    Font(R.font.jakarta_800, FontWeight.ExtraBold),
)

val InterFamily = FontFamily(
    Font(R.font.inter_400, FontWeight.Normal),
    Font(R.font.inter_500, FontWeight.Medium),
    Font(R.font.inter_600, FontWeight.SemiBold),
    Font(R.font.inter_700, FontWeight.Bold),
)

private val scheme = darkColorScheme(
    primary = Palette.Green,
    onPrimary = Color(0xFF04201A),
    primaryContainer = Palette.GreenDeep,
    onPrimaryContainer = Palette.GreenSoft,
    secondary = Color(0xFF9FC9BA),
    onSecondary = Color(0xFF0C1915),
    secondaryContainer = Palette.SurfaceHighest,
    onSecondaryContainer = Palette.Text,
    tertiary = Palette.Amber,
    onTertiary = Color(0xFF241A04),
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
    outline = Palette.BorderStrong,
    outlineVariant = Palette.Border,
    error = Palette.Rose,
    onError = Color(0xFF240D09),
)

private fun display(size: Int, line: Int, weight: FontWeight = FontWeight.Bold, spacing: Double = -0.2) =
    TextStyle(fontFamily = Jakarta, fontWeight = weight, fontSize = size.sp, lineHeight = line.sp, letterSpacing = spacing.sp)

private fun body(size: Int, line: Int, weight: FontWeight = FontWeight.Normal, spacing: Double = 0.0) =
    TextStyle(fontFamily = InterFamily, fontWeight = weight, fontSize = size.sp, lineHeight = line.sp, letterSpacing = spacing.sp)

private val type = Typography(
    displaySmall = display(34, 40, FontWeight.ExtraBold, -0.6),
    headlineLarge = display(30, 36, FontWeight.ExtraBold, -0.5),
    headlineMedium = display(26, 32, FontWeight.Bold, -0.4),
    headlineSmall = display(22, 28, FontWeight.Bold, -0.3),
    titleLarge = display(20, 26, FontWeight.Bold, -0.2),
    titleMedium = display(17, 23, FontWeight.SemiBold, -0.1),
    titleSmall = display(15, 21, FontWeight.SemiBold, 0.0),
    bodyLarge = body(16, 25),
    bodyMedium = body(14, 21),
    bodySmall = body(12, 17),
    labelLarge = body(14, 18, FontWeight.SemiBold, 0.1),
    labelMedium = body(12, 16, FontWeight.SemiBold, 0.2),
    labelSmall = TextStyle(fontFamily = Jakarta, fontSize = 11.sp, lineHeight = 14.sp, letterSpacing = 1.1.sp, fontWeight = FontWeight.Bold),
)

private val shapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

/** Spacing scale used across screens. */
object Space {
    val xs = 4.dp
    val sm = 8.dp
    val md = 12.dp
    val lg = 16.dp
    val xl = 20.dp
    val xxl = 28.dp
}

@Composable
fun EnglishMasteryTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = scheme, typography = type, shapes = shapes, content = content)
}

package com.rithik.academy.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.rithik.academy.data.ThemeMode

/** Minimalist "library" look: paper and ink, one muted gold accent, serif for reading. */
object Palette {
    val paper = Color(0xFFFAF8F4)
    val paper2 = Color(0xFFF1EDE4)
    val ink = Color(0xFF1C1F26)
    val inkMuted = Color(0xFF5E6470)
    val navy = Color(0xFF1F2A44)
    val gold = Color(0xFFB08A3E)
    val line = Color(0xFFE2DCCF)

    val night = Color(0xFF121418)
    val night2 = Color(0xFF1A1D23)
    val night3 = Color(0xFF23272F)
    val moon = Color(0xFFE6E2D8)
    val moonMuted = Color(0xFF9EA3AD)
    val goldDark = Color(0xFFD8B46A)
    val good = Color(0xFF3F8F5E)
    val warn = Color(0xFFC07A2C)
}

private val light = lightColorScheme(
    primary = Palette.navy,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDDE3F0),
    onPrimaryContainer = Palette.navy,
    secondary = Palette.gold,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFF3E7CC),
    onSecondaryContainer = Color(0xFF4A3A14),
    background = Palette.paper,
    onBackground = Palette.ink,
    surface = Palette.paper,
    onSurface = Palette.ink,
    surfaceVariant = Palette.paper2,
    onSurfaceVariant = Palette.inkMuted,
    surfaceContainer = Palette.paper2,
    surfaceContainerLow = Color(0xFFF5F2EB),
    surfaceContainerHigh = Color(0xFFECE7DC),
    surfaceContainerHighest = Color(0xFFE6E0D3),
    outline = Color(0xFFBDB5A4),
    outlineVariant = Palette.line,
    error = Color(0xFFB3261E),
)

private val dark = darkColorScheme(
    primary = Color(0xFFB7C6E8),
    onPrimary = Color(0xFF14203A),
    primaryContainer = Color(0xFF2B3958),
    onPrimaryContainer = Color(0xFFDDE3F0),
    secondary = Palette.goldDark,
    onSecondary = Color(0xFF2E2205),
    secondaryContainer = Color(0xFF4A3B17),
    onSecondaryContainer = Color(0xFFF3E7CC),
    background = Palette.night,
    onBackground = Palette.moon,
    surface = Palette.night,
    onSurface = Palette.moon,
    surfaceVariant = Palette.night2,
    onSurfaceVariant = Palette.moonMuted,
    surfaceContainer = Palette.night2,
    surfaceContainerLow = Color(0xFF16181D),
    surfaceContainerHigh = Palette.night3,
    surfaceContainerHighest = Color(0xFF2A2F38),
    outline = Color(0xFF4A505B),
    outlineVariant = Color(0xFF2C3038),
    error = Color(0xFFF2B8B5),
)

private val type = Typography().let { t ->
    val serif = FontFamily.Serif
    t.copy(
        displaySmall = t.displaySmall.copy(fontFamily = serif, fontWeight = FontWeight.SemiBold),
        headlineLarge = t.headlineLarge.copy(fontFamily = serif, fontWeight = FontWeight.SemiBold),
        headlineMedium = t.headlineMedium.copy(fontFamily = serif, fontWeight = FontWeight.SemiBold),
        headlineSmall = t.headlineSmall.copy(fontFamily = serif, fontWeight = FontWeight.SemiBold),
        titleLarge = t.titleLarge.copy(fontFamily = serif, fontWeight = FontWeight.SemiBold),
        titleMedium = t.titleMedium.copy(fontWeight = FontWeight.SemiBold),
        bodyLarge = t.bodyLarge.copy(fontFamily = serif, fontSize = 17.sp, lineHeight = 27.sp),
        labelLarge = t.labelLarge.copy(fontWeight = FontWeight.SemiBold),
    )
}

@Composable
fun AcademyTheme(mode: ThemeMode, content: @Composable () -> Unit) {
    val isDark = when (mode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }
    MaterialTheme(colorScheme = if (isDark) dark else light, typography = type, content = content)
}

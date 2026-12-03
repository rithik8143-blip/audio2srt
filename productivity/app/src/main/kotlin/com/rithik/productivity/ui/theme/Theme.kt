package com.rithik.productivity.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rithik.productivity.core.model.Priority
import com.rithik.productivity.data.ThemeMode

/** Central design tokens. Change colours here only. */
@Immutable
data class AppColors(
    val background: Color,
    val surface: Color,
    val card: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val accent: Color,
    val success: Color,
    val warning: Color,
    val danger: Color,
    val divider: Color,
    val isDark: Boolean,
)

val DarkTokens = AppColors(
    background = Color(0xFF101114),
    surface = Color(0xFF191B20),
    card = Color(0xFF20232A),
    textPrimary = Color(0xFFFFFFFF),
    textSecondary = Color(0xFFA3A6B0),
    accent = Color(0xFFA78BFA),
    success = Color(0xFF36C98F),
    warning = Color(0xFFF4B860),
    danger = Color(0xFFF16B78),
    divider = Color(0xFF30333B),
    isDark = true,
)

val LightTokens = AppColors(
    background = Color(0xFFF6F6F9),
    surface = Color(0xFFFFFFFF),
    card = Color(0xFFFFFFFF),
    textPrimary = Color(0xFF15161A),
    textSecondary = Color(0xFF61646E),
    accent = Color(0xFF7C5CE6),
    success = Color(0xFF1F9E6E),
    warning = Color(0xFFC98A1E),
    danger = Color(0xFFD9475A),
    divider = Color(0xFFE2E3E8),
    isDark = false,
)

val LocalAppColors = staticCompositionLocalOf { DarkTokens }

object Tokens {
    val colors: AppColors @Composable get() = LocalAppColors.current
    val cardShape = RoundedCornerShape(20.dp)
    val chipShape = RoundedCornerShape(10.dp)
}

@Composable
fun priorityColor(p: Priority): Color = when (p) {
    Priority.HIGH -> Tokens.colors.danger
    Priority.MEDIUM -> Tokens.colors.warning
    Priority.LOW -> Tokens.colors.success
    Priority.NONE -> Color.Transparent
}

private val AppTypography = Typography(
    displaySmall = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Bold, fontSize = 34.sp, letterSpacing = (-0.5).sp),
    headlineMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Bold, fontSize = 26.sp, letterSpacing = (-0.3).sp),
    headlineSmall = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.SemiBold, fontSize = 22.sp),
    titleLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.SemiBold, fontSize = 20.sp),
    titleMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.SemiBold, fontSize = 16.sp),
    titleSmall = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Medium, fontSize = 14.sp),
    bodyLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontSize = 16.sp, lineHeight = 22.sp),
    bodyMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontSize = 14.sp, lineHeight = 20.sp),
    bodySmall = TextStyle(fontFamily = FontFamily.SansSerif, fontSize = 12.sp, lineHeight = 16.sp),
    labelLarge = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.SemiBold, fontSize = 14.sp),
    labelMedium = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Medium, fontSize = 12.sp, letterSpacing = 0.4.sp),
    labelSmall = TextStyle(fontFamily = FontFamily.SansSerif, fontWeight = FontWeight.Medium, fontSize = 11.sp, letterSpacing = 0.5.sp),
)

@Composable
fun ProductivityTheme(mode: ThemeMode = ThemeMode.DARK, content: @Composable () -> Unit) {
    val dark = when (mode) {
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }
    val t = if (dark) DarkTokens else LightTokens
    val scheme = if (dark) darkColorScheme(
        primary = t.accent, onPrimary = Color(0xFF15102B), secondary = t.success, tertiary = t.warning, error = t.danger,
        background = t.background, onBackground = t.textPrimary, surface = t.surface, onSurface = t.textPrimary,
        surfaceVariant = t.card, onSurfaceVariant = t.textSecondary, outline = t.divider, outlineVariant = t.divider,
        surfaceContainer = t.surface, surfaceContainerHigh = t.card, surfaceContainerHighest = t.card,
        surfaceContainerLow = t.surface, surfaceContainerLowest = t.background, primaryContainer = Color(0xFF2E2647), onPrimaryContainer = t.textPrimary,
        secondaryContainer = Color(0xFF2E2647), onSecondaryContainer = t.textPrimary,
    ) else lightColorScheme(
        primary = t.accent, onPrimary = Color.White, secondary = t.success, tertiary = t.warning, error = t.danger,
        background = t.background, onBackground = t.textPrimary, surface = t.surface, onSurface = t.textPrimary,
        surfaceVariant = Color(0xFFEFEFF4), onSurfaceVariant = t.textSecondary, outline = t.divider, outlineVariant = t.divider,
        surfaceContainer = t.surface, surfaceContainerHigh = Color(0xFFF1F1F5), surfaceContainerHighest = Color(0xFFEDEDF2),
        primaryContainer = Color(0xFFE9E2FF), onPrimaryContainer = t.textPrimary, secondaryContainer = Color(0xFFE9E2FF),
    )
    CompositionLocalProvider(LocalAppColors provides t) {
        MaterialTheme(
            colorScheme = scheme,
            typography = AppTypography,
            shapes = Shapes(small = RoundedCornerShape(10.dp), medium = RoundedCornerShape(16.dp), large = RoundedCornerShape(24.dp)),
            content = content,
        )
    }
}

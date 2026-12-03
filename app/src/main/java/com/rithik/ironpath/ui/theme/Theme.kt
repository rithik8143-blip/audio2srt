package com.rithik.ironpath.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rithik.ironpath.data.prefs.ThemeMode

/** IRONPATH palette: graphite surfaces, chalk-white text, a single "volt" accent for actions and progress. */
@Immutable
data class IpColors(
    val background: Color,
    val surface: Color,
    val surfaceRaised: Color,
    val outline: Color,
    val text: Color,
    val textMuted: Color,
    val accent: Color,
    val onAccent: Color,
    val accentSoft: Color,
    val steel: Color,
    val warning: Color,
    val danger: Color,
    val success: Color,
    val figure: Color,
    val figureFar: Color,
    val prop: Color,
    val isDark: Boolean
)

val DarkIp = IpColors(
    background = Color(0xFF0E1012), surface = Color(0xFF16191C), surfaceRaised = Color(0xFF1F2327),
    outline = Color(0xFF2C3237), text = Color(0xFFF2F4F5), textMuted = Color(0xFF9AA3AB),
    accent = Color(0xFFD4FF3A), onAccent = Color(0xFF0E1012), accentSoft = Color(0x33D4FF3A),
    steel = Color(0xFF7FB2FF), warning = Color(0xFFFFB547), danger = Color(0xFFFF5C5C), success = Color(0xFF5BE49B),
    figure = Color(0xFFE8ECEF), figureFar = Color(0xFF7D868E), prop = Color(0xFF8FA0AE), isDark = true
)

val LightIp = IpColors(
    background = Color(0xFFF4F5F2), surface = Color(0xFFFFFFFF), surfaceRaised = Color(0xFFECEEEA),
    outline = Color(0xFFD5D9D3), text = Color(0xFF121416), textMuted = Color(0xFF5B636A),
    accent = Color(0xFF4E6B00), onAccent = Color(0xFFFFFFFF), accentSoft = Color(0x264E6B00),
    steel = Color(0xFF2F6BD8), warning = Color(0xFFB26B00), danger = Color(0xFFC62828), success = Color(0xFF1E8E4E),
    figure = Color(0xFF1B1F22), figureFar = Color(0xFF8A939B), prop = Color(0xFF55636F), isDark = false
)

val LocalIp = staticCompositionLocalOf { DarkIp }

object Ip {
    val colors: IpColors @Composable get() = LocalIp.current
}

private val baseFont = FontFamily.SansSerif

val IpTypography = Typography(
    displayLarge = TextStyle(fontFamily = baseFont, fontWeight = FontWeight.Black, fontSize = 64.sp, letterSpacing = (-1).sp, lineHeight = 68.sp),
    displayMedium = TextStyle(fontFamily = baseFont, fontWeight = FontWeight.Black, fontSize = 44.sp, letterSpacing = (-0.5).sp, lineHeight = 48.sp),
    headlineLarge = TextStyle(fontFamily = baseFont, fontWeight = FontWeight.ExtraBold, fontSize = 30.sp, letterSpacing = 0.5.sp, lineHeight = 34.sp),
    headlineMedium = TextStyle(fontFamily = baseFont, fontWeight = FontWeight.ExtraBold, fontSize = 24.sp, letterSpacing = 0.5.sp, lineHeight = 28.sp),
    headlineSmall = TextStyle(fontFamily = baseFont, fontWeight = FontWeight.Bold, fontSize = 20.sp, lineHeight = 24.sp),
    titleLarge = TextStyle(fontFamily = baseFont, fontWeight = FontWeight.Bold, fontSize = 19.sp, lineHeight = 24.sp),
    titleMedium = TextStyle(fontFamily = baseFont, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 22.sp),
    titleSmall = TextStyle(fontFamily = baseFont, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, lineHeight = 18.sp),
    bodyLarge = TextStyle(fontFamily = baseFont, fontWeight = FontWeight.Normal, fontSize = 16.sp, lineHeight = 23.sp),
    bodyMedium = TextStyle(fontFamily = baseFont, fontWeight = FontWeight.Normal, fontSize = 14.sp, lineHeight = 20.sp),
    bodySmall = TextStyle(fontFamily = baseFont, fontWeight = FontWeight.Normal, fontSize = 12.sp, lineHeight = 16.sp),
    labelLarge = TextStyle(fontFamily = baseFont, fontWeight = FontWeight.Bold, fontSize = 15.sp, letterSpacing = 1.2.sp),
    labelMedium = TextStyle(fontFamily = baseFont, fontWeight = FontWeight.Bold, fontSize = 12.sp, letterSpacing = 1.4.sp),
    labelSmall = TextStyle(fontFamily = baseFont, fontWeight = FontWeight.SemiBold, fontSize = 11.sp, letterSpacing = 1.2.sp)
)

val IpShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp)
)

@Composable
fun IronPathTheme(mode: ThemeMode = ThemeMode.DARK, content: @Composable () -> Unit) {
    val dark = when (mode) {
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }
    val ip = if (dark) DarkIp else LightIp
    val scheme = if (dark) {
        darkColorScheme(
            primary = ip.accent, onPrimary = ip.onAccent, primaryContainer = ip.accentSoft, onPrimaryContainer = ip.text,
            secondary = ip.steel, onSecondary = ip.background, background = ip.background, onBackground = ip.text,
            surface = ip.surface, onSurface = ip.text, surfaceVariant = ip.surfaceRaised, onSurfaceVariant = ip.textMuted,
            surfaceContainer = ip.surface, surfaceContainerHigh = ip.surfaceRaised, surfaceContainerHighest = ip.surfaceRaised,
            surfaceContainerLow = ip.surface, outline = ip.outline, outlineVariant = ip.outline, error = ip.danger, onError = ip.background
        )
    } else {
        lightColorScheme(
            primary = ip.accent, onPrimary = ip.onAccent, primaryContainer = ip.accentSoft, onPrimaryContainer = ip.text,
            secondary = ip.steel, onSecondary = Color.White, background = ip.background, onBackground = ip.text,
            surface = ip.surface, onSurface = ip.text, surfaceVariant = ip.surfaceRaised, onSurfaceVariant = ip.textMuted,
            surfaceContainer = ip.surface, surfaceContainerHigh = ip.surfaceRaised, surfaceContainerHighest = ip.surfaceRaised,
            surfaceContainerLow = ip.surface, outline = ip.outline, outlineVariant = ip.outline, error = ip.danger, onError = Color.White
        )
    }
    CompositionLocalProvider(LocalIp provides ip) {
        MaterialTheme(colorScheme = scheme, typography = IpTypography, shapes = IpShapes, content = content)
    }
}

package com.rithik.openseed.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.rithik.openseed.core.model.Category
import com.rithik.openseed.data.ThemeMode

private val Light = lightColorScheme(
    primary = Color(0xFF00785A),
    onPrimary = Color.White,
    primaryContainer = Color(0xFF8BF5CF),
    onPrimaryContainer = Color(0xFF002117),
    secondary = Color(0xFF4B635A),
    secondaryContainer = Color(0xFFCDE9DC),
    tertiary = Color(0xFF3F6375),
    tertiaryContainer = Color(0xFFC2E8FD),
    background = Color(0xFFF7FBF8),
    surface = Color(0xFFF7FBF8),
    surfaceVariant = Color(0xFFDBE5DF),
    surfaceContainer = Color(0xFFEBEFEC),
    surfaceContainerHigh = Color(0xFFE5EAE6),
    surfaceContainerHighest = Color(0xFFDFE4E1),
    surfaceContainerLow = Color(0xFFF1F5F2),
    error = Color(0xFFBA1A1A),
)

private val Dark = darkColorScheme(
    primary = Color(0xFF6EDBB4),
    onPrimary = Color(0xFF00382A),
    primaryContainer = Color(0xFF00513E),
    onPrimaryContainer = Color(0xFF8BF5CF),
    secondary = Color(0xFFB2CCC1),
    secondaryContainer = Color(0xFF344C43),
    tertiary = Color(0xFFA6CCE0),
    tertiaryContainer = Color(0xFF254B5C),
    background = Color(0xFF0E1412),
    surface = Color(0xFF0E1412),
    surfaceVariant = Color(0xFF3F4945),
    surfaceContainer = Color(0xFF1A211E),
    surfaceContainerHigh = Color(0xFF242B28),
    surfaceContainerHighest = Color(0xFF2F3633),
    surfaceContainerLow = Color(0xFF161D1A),
    error = Color(0xFFFFB4AB),
)

private val AppTypography = Typography().run {
    copy(
        headlineLarge = headlineLarge.copy(fontWeight = FontWeight.SemiBold, letterSpacing = (-0.5).sp),
        headlineMedium = headlineMedium.copy(fontWeight = FontWeight.SemiBold, letterSpacing = (-0.25).sp),
        titleLarge = titleLarge.copy(fontWeight = FontWeight.SemiBold),
        titleMedium = titleMedium.copy(fontWeight = FontWeight.SemiBold),
        labelLarge = labelLarge.copy(fontWeight = FontWeight.SemiBold),
    )
}

@Composable
fun OpenSeedTheme(mode: ThemeMode, dynamic: Boolean, content: @Composable () -> Unit) {
    val dark = when (mode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }
    val ctx = LocalContext.current
    val scheme = when {
        dynamic && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> if (dark) dynamicDarkColorScheme(ctx) else dynamicLightColorScheme(ctx)
        dark -> Dark
        else -> Light
    }
    MaterialTheme(colorScheme = scheme, typography = AppTypography, content = content)
}

/** Accent colours for category cards (work in light and dark). */
fun categoryColors(c: Category): Pair<Color, Color> = when (c) {
    Category.BOOKS -> Color(0xFF7C5CFF) to Color(0xFFB7A6FF)
    Category.AUDIOBOOKS -> Color(0xFFFF7A45) to Color(0xFFFFB38F)
    Category.MOVIES -> Color(0xFFE5484D) to Color(0xFFFF9A9D)
    Category.TV -> Color(0xFF2F80ED) to Color(0xFF8DBBFF)
    Category.MUSIC -> Color(0xFFD6409F) to Color(0xFFF39AD2)
    Category.DOCUMENTARIES -> Color(0xFF0E9F6E) to Color(0xFF7CE0B9)
    Category.EDUCATION -> Color(0xFFE6A700) to Color(0xFFFFD66B)
    Category.SOFTWARE -> Color(0xFF14A3B8) to Color(0xFF80DCE8)
    Category.OTHER -> Color(0xFF6B7280) to Color(0xFFB8BEC8)
}

val MonoStyle = TextStyle(fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace, fontSize = 12.sp)

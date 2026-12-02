package com.example.front.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat


@Immutable
data class AppColors(
    val accent: Color,
    val soft: Color,
    val line: Color,
    val muted: Color,
    val ink: Color,
    val page: Color,
    val onTime: Color,
)

private val LightAppColors = AppColors(
    accent = AccentLight, soft = SoftLight, line = LineLight, muted = MutedLight,
    ink = InkLight, page = PageLight, onTime = OnTimeLight,
)

private val DarkAppColors = AppColors(
    accent = AccentDark, soft = SoftDark, line = LineDark, muted = MutedDark,
    ink = InkDark, page = PageDark, onTime = OnTimeDark,
)

private val LocalAppColors = staticCompositionLocalOf { LightAppColors }


val MaterialTheme.appColors: AppColors
    @Composable @ReadOnlyComposable get() = LocalAppColors.current

private val LightScheme = lightColorScheme(
    primary = Red,
    onPrimary = Color.White,
    primaryContainer = RedTint10,
    onPrimaryContainer = AccentLight,
    secondary = AccentLight,
    onSecondary = Color.White,
    background = PageLight,
    onBackground = InkLight,
    surface = SurfaceLight,
    onSurface = InkLight,
    surfaceVariant = SoftLight,
    onSurfaceVariant = MutedLight,
    outline = LineLight,
    outlineVariant = LineLight,
    error = AccentLight,
    onError = Color.White,
    scrim = Color(0xFF140C0E),
)

private val DarkScheme = darkColorScheme(
    primary = Red,
    onPrimary = Color.White,
    primaryContainer = RedTint10,
    onPrimaryContainer = AccentDark,
    secondary = AccentDark,
    onSecondary = SurfaceDark,
    background = PageDark,
    onBackground = InkDark,
    surface = SurfaceDark,
    onSurface = InkDark,
    surfaceVariant = SoftDark,
    onSurfaceVariant = MutedDark,
    outline = LineDark,
    outlineVariant = LineDark,
    error = AccentDark,
    onError = SurfaceDark,
    scrim = Color(0xFF140C0E),
)

@Composable
fun LastochkaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val scheme = if (darkTheme) DarkScheme else LightScheme
    val appColors = if (darkTheme) DarkAppColors else LightAppColors

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    CompositionLocalProvider(LocalAppColors provides appColors) {
        MaterialTheme(
            colorScheme = scheme,
            typography = AppTypography,
            content = content,
        )
    }
}
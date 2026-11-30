package com.example.front.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Red,
    onPrimary = Color.White,
    surface = Color.White,
    onSurface = InkLight,
    background = BgLight,
    outline = LineLight,
    secondary = Surface2Light,
    onSecondary = MutedLight
)

private val DarkColors = darkColorScheme(
    primary = Red,
    onPrimary = Color.White,
    surface = SurfaceDark,
    onSurface = InkDark,
    background = BgDark,
    outline = LineDark,
    secondary = Surface2Dark,
    onSecondary = MutedDark
)

@Composable
fun LastochkaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        content = content
    )
}

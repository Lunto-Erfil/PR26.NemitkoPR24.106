package com.example.pr26nemitkopr24106.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = OechBlue,
    onPrimary = OechTextOnOrange,
    primaryContainer = OechOrangeLight,
    onPrimaryContainer = OechBlueDark,
    secondary = OechBlueDark,
    onSecondary = Color.White,
    background = OechBackground,
    onBackground = OechTextPrimary,
    surface = OechSurface,
    onSurface = OechTextPrimary,
    surfaceVariant = OechBackground,
    onSurfaceVariant = OechTextSecondary,
    outline = OechDivider,
    error = Color(0xFFE53935)
)

@Composable
fun OechTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}

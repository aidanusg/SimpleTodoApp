package com.ilya.todoapp.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    background = DarkBackground,
    surface = DarkBackground,
    primary = DarkButton,
    primaryContainer = DarkButton,
    onPrimary = DarkSelectedIcon,
    secondary = DarkUnselectedIcon,
    secondaryContainer = DarkSecondaryButton,
    onSurface = DarkCardTitle,
    onSurfaceVariant = DarkCardSubtitle,
    surfaceVariant = DarkCardBackground
)

private val LightColorScheme = lightColorScheme(
    background = LightBackground,
    surface = LightBackground,
    primary = LightButton,
    primaryContainer = LightButton,
    onPrimary = LightCardTitle,
    secondary = LightUnselectedIcon,
    secondaryContainer = LightSecondaryButton,
    onSurface = LightCardTitle,
    onSurfaceVariant = LightCardSubtitle,
    surfaceVariant = LightCardBackground
)

@Composable
fun TodoAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val chipColors = if (darkTheme) DarkChipColors else LightChipColors
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    CompositionLocalProvider(LocalChipColors provides chipColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = Shapes,
            content = content
        )
    }
}

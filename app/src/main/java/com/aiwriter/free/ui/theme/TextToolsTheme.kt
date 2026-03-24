package com.aiwriter.free.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val TextToolsDarkScheme = darkColorScheme(
    primary = ToolTeal80, secondary = ToolSlate80, tertiary = ToolOrange80,
    background = DarkToolBackground, surface = DarkToolSurface, surfaceVariant = DarkToolSurfaceVariant,
    onPrimary = ToolTeal20, onBackground = ToolSurface, onSurface = ToolSurface,
)
private val TextToolsLightScheme = lightColorScheme(
    primary = ToolTeal40, secondary = ToolSlate40, tertiary = ToolOrange40,
    background = ToolBackground, surface = ToolSurface, surfaceVariant = ToolSurfaceVariant,
    onPrimary = ToolSurface, onBackground = ToolTeal20, onSurface = ToolTeal20,
)

@Composable
fun TextToolsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> TextToolsDarkScheme
        else -> TextToolsLightScheme
    }
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }
    MaterialTheme(colorScheme = colorScheme, content = content)
}

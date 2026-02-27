package com.mindflow.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColors: ColorScheme = lightColorScheme(
    primary = MindFlowIndigo,
    secondary = MindFlowGreen,
    tertiary = MindFlowPurple,
    background = MindFlowSurfaceLight,
    surface = MindFlowSurfaceLight,
    onPrimary = Color.White,
    onSecondary = Color(0xFF06211B),
    onTertiary = Color(0xFF1B1233),
    onBackground = Color(0xFF10131C),
    onSurface = Color(0xFF10131C),
)

private val DarkColors: ColorScheme = darkColorScheme(
    primary = MindFlowBlue,
    secondary = MindFlowGreen,
    tertiary = MindFlowPurple,
    background = MindFlowSurfaceDark,
    surface = Color(0xFF14182B),
    onPrimary = Color(0xFF0B1020),
    onSecondary = Color(0xFF06211B),
    onTertiary = Color(0xFF1B1233),
    onBackground = Color(0xFFE7E8EF),
    onSurface = Color(0xFFE7E8EF),
)

@Composable
fun MindFlowTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColors
        else -> LightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
    )
}


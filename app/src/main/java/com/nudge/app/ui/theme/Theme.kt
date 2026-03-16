package com.nudge.app.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val NudgeDark = darkColorScheme(
    primary        = Color(0xFFFF6B6B),   // coral red
    secondary      = Color(0xFF4ECDC4),   // teal
    tertiary       = Color(0xFFFFE66D),   // yellow
    background     = Color(0xFF0D0D0D),
    surface        = Color(0xFF1A1A2E),
    onPrimary      = Color.White,
    onBackground   = Color(0xFFF0F0F0),
    onSurface      = Color(0xFFF0F0F0),
    surfaceVariant = Color(0xFF16213E),
    outline        = Color(0xFF444466)
)

private val NudgeLight = lightColorScheme(
    primary        = Color(0xFFE05252),
    secondary      = Color(0xFF2AA198),
    tertiary       = Color(0xFFD4AC0D),
    background     = Color(0xFFF8F8FF),
    surface        = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFFEEEEF8)
)

@Composable
fun NudgeTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) NudgeDark else NudgeLight,
        typography  = Typography(),
        content     = content
    )
}

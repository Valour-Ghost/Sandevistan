package com.sandevistan.ready.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

@Composable
fun SandevistanTerminalTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = SandColors.TextPrimary,
            onPrimary = SandColors.Background,
            secondary = SandColors.TextSecondary,
            onSecondary = SandColors.Background,
            background = SandColors.Background,
            onBackground = SandColors.TextPrimary,
            surface = SandColors.Surface,
            onSurface = SandColors.TextPrimary,
            surfaceVariant = SandColors.SurfaceElevated,
            onSurfaceVariant = SandColors.TextSecondary,
            surfaceContainer = SandColors.SurfaceElevated,
            outline = SandColors.Border,
            outlineVariant = SandColors.BorderStrong,
            error = SandColors.DangerText,
            onError = SandColors.Background
        ),
        typography = SandTypography,
        shapes = SandShapes,
        content = content
    )
}

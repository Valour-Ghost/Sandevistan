package com.sandevistan.ready.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun SandevistanTerminalTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Color.Black,
            surface = Color.Black,
            onBackground = Color.White,
            onSurface = Color.White,
            primary = Color.White,
            onPrimary = Color.Black,
            secondary = Color(0xFF9E9E9E),
            onSecondary = Color.Black,
            outline = Color(0xFF424242),
            error = Color(0xFFE0E0E0)
        ),
        content = content
    )
}

@Composable
fun TerminalSurface(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = modifier,
        color = Color.Black
    ) {
        content()
    }
}

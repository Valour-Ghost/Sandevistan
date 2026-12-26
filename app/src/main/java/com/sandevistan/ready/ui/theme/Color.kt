package com.sandevistan.ready.ui.theme

import androidx.compose.ui.graphics.Color

/** Monochrome palette for the SANDEVISTAN terminal interface. */
object SandColors {
    // Surfaces: deep black to elevated charcoal.
    val Background = Color(0xFF050505)
    val Surface = Color(0xFF0D0F11)
    val SurfaceElevated = Color(0xFF15181B)
    val SurfacePressed = Color(0xFF1C2024)

    // Borders and dividers.
    val Border = Color(0xFF262B30)
    val BorderStrong = Color(0xFF343B42)

    // Text: off-white primary, stepped greys.
    val TextPrimary = Color(0xFFF2F4F5)
    val TextSecondary = Color(0xFFA5ADB4)
    val TextMuted = Color(0xFF7B858D)
    val TextDisabled = Color(0xFF4B535A)

    // Muted status tones (no neon).
    val WarningBorder = Color(0xFF5A4A2A)
    val WarningSurface = Color(0xFF1E1A10)
    val WarningText = Color(0xFFD8C58A)
    val DangerBorder = Color(0xFF5A2A2A)
    val DangerSurface = Color(0xFF1E1111)
    val DangerText = Color(0xFFE0A0A0)

    // Accent bar.
    val Accent = Color(0xFFF2F4F5)
}

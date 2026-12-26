package com.sandevistan.ready.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sandevistan.ready.core.model.OperatingMode
import com.sandevistan.ready.core.model.RootStatus
import com.sandevistan.ready.ui.components.KeyValueRow
import com.sandevistan.ready.ui.components.ScreenHeader
import com.sandevistan.ready.ui.components.SectionDivider
import com.sandevistan.ready.ui.components.TerminalButton
import com.sandevistan.ready.ui.components.TerminalSectionCard
import com.sandevistan.ready.ui.components.TerminalText
import com.sandevistan.ready.ui.theme.SandColors
import com.sandevistan.ready.ui.theme.SandDimens
import com.sandevistan.ready.ui.viewmodel.SandevistanViewModel

@Composable
fun SettingsScreen(
    padding: PaddingValues,
    viewModel: SandevistanViewModel,
    onBackToDashboard: () -> Unit
) {
    val telemetry by viewModel.telemetry.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding),
        contentPadding = PaddingValues(
            horizontal = SandDimens.screenHorizontal,
            vertical = SandDimens.screenHorizontal
        )
    ) {
        item {
            ScreenHeader(
                title = "SETTINGS",
                subtitle = "Application configuration and device information."
            )
            SectionDivider()
        }

        item {
            TerminalSectionCard(
                title = "APPLICATION INFORMATION",
                content = {
                    KeyValueRow(label = "Name", value = "SANDEVISTAN")
                    KeyValueRow(label = "Package", value = "com.sandevistan.ready")
                    KeyValueRow(label = "Version", value = "1.0.1 (build 2)")
                    KeyValueRow(label = "Language", value = "Kotlin")
                    KeyValueRow(label = "UI", value = "Jetpack Compose")
                }
            )
        }

        item {
            TerminalSectionCard(
                title = "DEVICE INFORMATION",
                content = {
                    KeyValueRow(
                        label = "Android",
                        value = "${telemetry.androidVersion} (API ${telemetry.apiLevel})"
                    )
                    KeyValueRow(label = "Manufacturer", value = telemetry.manufacturer)
                    KeyValueRow(label = "Model", value = telemetry.model)
                    KeyValueRow(label = "Device", value = telemetry.device)
                    KeyValueRow(label = "Board", value = telemetry.board)
                    KeyValueRow(label = "Hardware", value = telemetry.hardware)
                    KeyValueRow(label = "Security patch", value = telemetry.securityPatch)
                    KeyValueRow(label = "ABIs", value = telemetry.supportedAbis.joinToString(", "))
                }
            )
        }

        item {
            TerminalSectionCard(
                title = "OPERATING MODE INFORMATION",
                content = {
                    KeyValueRow(label = "Default mode", value = OperatingMode.NON_ROOT.label)
                    TerminalText(
                        text = OperatingMode.NON_ROOT.description,
                        color = SandColors.TextMuted,
                        fontSize = 12.sp
                    )
                    KeyValueRow(label = "Root mode", value = RootStatus.NOT_ENABLED.display)
                    TerminalText(
                        text = RootStatus.NOT_ENABLED.detail,
                        color = SandColors.TextMuted,
                        fontSize = 12.sp
                    )
                    TerminalText(
                        text = "Privileged commands: None requested",
                        color = SandColors.TextMuted,
                        fontSize = 12.sp
                    )
                    TerminalText(
                        text = "Core functionality does not depend on root.",
                        color = SandColors.TextMuted,
                        fontSize = 12.sp
                    )
                }
            )
        }

        item {
            TerminalSectionCard(
                title = "THEME INFORMATION",
                content = {
                    KeyValueRow(label = "Theme", value = "Monochrome Terminal", monospaceValue = false)
                    KeyValueRow(label = "Background", value = "#050505")
                    KeyValueRow(label = "Surface", value = "#0D0F11")
                    KeyValueRow(label = "Primary text", value = "#F2F4F5")
                    KeyValueRow(label = "Secondary text", value = "#A5ADB4")
                    KeyValueRow(label = "Borders", value = "#262B30")
                    TerminalText(
                        text = "Monochrome palette with no coloured glow or neon accents.",
                        color = SandColors.TextMuted,
                        fontSize = 12.sp
                    )
                }
            )
        }

        item {
            TerminalSectionCard(
                title = "VERSION INFORMATION",
                content = {
                    KeyValueRow(label = "App version", value = "1.0.1")
                    KeyValueRow(label = "Version code", value = "2")
                    KeyValueRow(label = "Milestone", value = "1 - Dashboard & Navigation", monospaceValue = false)
                    KeyValueRow(label = "Min SDK", value = "26 (Android 8.0)")
                    KeyValueRow(label = "Target SDK", value = "35 (Android 15)")
                }
            )
        }

        item {
            TerminalButton(
                label = "Back to Dashboard",
                onClick = onBackToDashboard,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

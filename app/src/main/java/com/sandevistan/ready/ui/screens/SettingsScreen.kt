package com.sandevistan.ready.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sandevistan.ready.core.model.OperatingMode
import com.sandevistan.ready.core.model.RootStatus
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
    onBackToDashboard: () -> Unit
) {
    val viewModel: SandevistanViewModel = viewModel()
    val telemetry by viewModel.telemetry.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = SandDimens.screenHorizontal, vertical = SandDimens.screenHorizontal)
    ) {
        TerminalText(text = "SETTINGS", color = SandColors.TextPrimary, fontSize = 22.spValue, bold = true)
        TerminalText(
            text = "Application configuration and device information.",
            color = SandColors.TextMuted,
            fontSize = 13.spValue
        )
        SectionDivider()

        TerminalSectionCard(
            title = "APPLICATION INFORMATION",
            content = {
                TerminalText(text = "Name: SANDEVISTAN", color = SandColors.TextPrimary, fontSize = 13.spValue)
                TerminalText(text = "Package: com.sandevistan.ready", color = SandColors.TextPrimary, fontSize = 13.spValue)
                TerminalText(text = "Version: 1.0.0 (build 1)", color = SandColors.TextPrimary, fontSize = 13.spValue)
                TerminalText(text = "Language: Kotlin", color = SandColors.TextPrimary, fontSize = 13.spValue)
                TerminalText(text = "UI: Jetpack Compose", color = SandColors.TextPrimary, fontSize = 13.spValue)
            }
        )
        SectionDivider()

        TerminalSectionCard(
            title = "DEVICE INFORMATION",
            content = {
                TerminalText(text = "Android: ${telemetry.androidVersion} (API ${telemetry.apiLevel})", color = SandColors.TextPrimary, fontSize = 13.spValue)
                TerminalText(text = "Manufacturer: ${telemetry.manufacturer}", color = SandColors.TextPrimary, fontSize = 13.spValue)
                TerminalText(text = "Model: ${telemetry.model}", color = SandColors.TextPrimary, fontSize = 13.spValue)
                TerminalText(text = "Device: ${telemetry.device}", color = SandColors.TextPrimary, fontSize = 13.spValue)
                TerminalText(text = "Board: ${telemetry.board}", color = SandColors.TextPrimary, fontSize = 13.spValue)
                TerminalText(text = "Hardware: ${telemetry.hardware}", color = SandColors.TextPrimary, fontSize = 13.spValue)
                TerminalText(text = "Security Patch: ${telemetry.securityPatch}", color = SandColors.TextPrimary, fontSize = 13.spValue)
                TerminalText(text = "ABIs: ${telemetry.supportedAbis.joinToString(", ")}", color = SandColors.TextPrimary, fontSize = 13.spValue)
            }
        )
        SectionDivider()

        TerminalSectionCard(
            title = "OPERATING MODE INFORMATION",
            content = {
                TerminalText(text = "Default Mode: ${OperatingMode.NON_ROOT.label}", color = SandColors.TextPrimary, fontSize = 13.spValue)
                TerminalText(text = "Description: ${OperatingMode.NON_ROOT.description}", color = SandColors.TextMuted, fontSize = 12.spValue)
                TerminalText(text = "Root Mode: ${RootStatus.NOT_ENABLED.display}", color = SandColors.TextMuted, fontSize = 13.spValue)
                TerminalText(text = "Root Detail: ${RootStatus.NOT_ENABLED.detail}", color = SandColors.TextMuted, fontSize = 12.spValue)
                TerminalText(text = "Privileged commands: None requested", color = SandColors.TextMuted, fontSize = 12.spValue)
                TerminalText(text = "Core functionality does not depend on root.", color = SandColors.TextMuted, fontSize = 12.spValue)
            }
        )
        SectionDivider()

        TerminalSectionCard(
            title = "THEME INFORMATION",
            content = {
                TerminalText(text = "Theme: Monochrome Terminal", color = SandColors.TextPrimary, fontSize = 13.spValue)
                TerminalText(text = "Background: Deep black (#000000)", color = SandColors.TextMuted, fontSize = 12.spValue)
                TerminalText(text = "Primary Text: White (#FFFFFF)", color = SandColors.TextMuted, fontSize = 12.spValue)
                TerminalText(text = "Secondary Text: Neutral grey (#A8A8A8)", color = SandColors.TextMuted, fontSize = 12.spValue)
                TerminalText(text = "Borders: Monochrome (#333333)", color = SandColors.TextMuted, fontSize = 12.spValue)
                TerminalText(text = "Typography: Monospaced for terminal elements", color = SandColors.TextMuted, fontSize = 12.spValue)
                TerminalText(text = "No colored glow or accent colors.", color = SandColors.TextMuted, fontSize = 12.spValue)
            }
        )
        SectionDivider()

        TerminalSectionCard(
            title = "VERSION INFORMATION",
            content = {
                TerminalText(text = "App Version: 1.0.0", color = SandColors.TextPrimary, fontSize = 13.spValue)
                TerminalText(text = "Version Code: 1", color = SandColors.TextPrimary, fontSize = 13.spValue)
                TerminalText(text = "Milestone: 1 - Dashboard & Navigation", color = SandColors.TextPrimary, fontSize = 13.spValue)
                TerminalText(text = "Min SDK: 26 (Android 8.0)", color = SandColors.TextPrimary, fontSize = 13.spValue)
                TerminalText(text = "Target SDK: 35 (Android 15)", color = SandColors.TextPrimary, fontSize = 13.spValue)
            }
        )
        SectionDivider()

        TerminalButton(
            label = "Back to Dashboard",
            onClick = onBackToDashboard,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

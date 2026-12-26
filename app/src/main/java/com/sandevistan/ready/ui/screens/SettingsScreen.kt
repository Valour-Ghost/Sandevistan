package com.sandevistan.ready.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sandevistan.ready.core.registry.ModuleRegistry
import com.sandevistan.ready.ui.components.KeyValueRow
import com.sandevistan.ready.ui.components.OpsSection
import com.sandevistan.ready.ui.components.OperationStatusStrip
import com.sandevistan.ready.ui.components.ScreenHeader
import com.sandevistan.ready.ui.components.TerminalButton
import com.sandevistan.ready.ui.components.TerminalText
import com.sandevistan.ready.ui.theme.SandColors
import com.sandevistan.ready.ui.theme.SandDimens
import com.sandevistan.ready.ui.theme.SandSpacing
import com.sandevistan.ready.ui.viewmodel.SandevistanViewModel

@Composable
fun SettingsScreen(
    padding: PaddingValues,
    viewModel: SandevistanViewModel,
    onBackToDashboard: () -> Unit
) {
    val telemetry by viewModel.telemetry.collectAsStateWithLifecycle()
    val applicationFacts = listOf(
        "Name" to "SANDEVISTAN",
        "Package" to "com.sandevistan.ready",
        "Version" to "1.0.1 (build 2)",
        "Language" to "Kotlin",
        "UI" to "Jetpack Compose"
    )
    val deviceFacts = listOf(
        "Android" to "${telemetry.androidVersion} (API ${telemetry.apiLevel})",
        "Manufacturer" to telemetry.manufacturer,
        "Model" to telemetry.model,
        "Device" to telemetry.device,
        "Board" to telemetry.board,
        "Hardware" to telemetry.hardware,
        "Security patch" to telemetry.securityPatch,
        "ABIs" to telemetry.supportedAbis.joinToString(", ")
    )
    val versionFacts = listOf(
        "App version" to "1.0.1",
        "Version code" to "2",
        "Milestone" to "1 - Dashboard & Navigation",
        "Min SDK" to "26 (Android 8.0)",
        "Target SDK" to "35 (Android 15)"
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(SandColors.Background)
            .padding(padding),
        contentPadding = PaddingValues(
            horizontal = SandDimens.screenHorizontal,
            vertical = SandDimens.screenHorizontal
        ),
        verticalArrangement = Arrangement.spacedBy(28.dp)
    ) {
        item {
            ScreenHeader(
                title = "SETTINGS",
                kicker = "04  /  SYSTEM INFORMATION",
                subtitle = "Application, device and operating-mode information."
            )
        }

        item {
            OperationStatusStrip(
                mode = telemetry.operatingMode.label,
                root = telemetry.rootStatus.display,
                modules = ModuleRegistry.modules.size.toString().padStart(2, '0')
            )
        }

        item {
            OpsSection(title = "APPLICATION", trailing = "SANDEVISTAN") {
                applicationFacts.forEachIndexed { index, (label, value) ->
                    KeyValueRow(
                        label = label,
                        value = value,
                        showDivider = index < applicationFacts.lastIndex
                    )
                }
            }
        }

        item {
            OpsSection(title = "DEVICE INFORMATION", trailing = telemetry.model) {
                deviceFacts.forEachIndexed { index, (label, value) ->
                    KeyValueRow(
                        label = label,
                        value = value,
                        showDivider = index < deviceFacts.lastIndex
                    )
                }
            }
        }

        item {
            OpsSection(title = "OPERATING MODE", trailing = telemetry.operatingMode.label) {
                KeyValueRow(label = "Default mode", value = telemetry.operatingMode.label)
                TerminalText(
                    text = telemetry.operatingMode.description,
                    color = SandColors.TextSecondary,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(vertical = SandSpacing.sm)
                )
                KeyValueRow(label = "Root mode", value = telemetry.rootStatus.display)
                Column(modifier = Modifier.padding(top = SandSpacing.sm)) {
                    TerminalText(
                        text = telemetry.rootStatus.detail,
                        color = SandColors.TextSecondary,
                        fontSize = 13.sp
                    )
                    TerminalText(
                        text = "Privileged commands: None requested",
                        color = SandColors.TextMuted,
                        fontSize = 12.sp,
                        monospace = true,
                        modifier = Modifier.padding(top = SandSpacing.md)
                    )
                    TerminalText(
                        text = "Core functionality does not depend on root.",
                        color = SandColors.TextSecondary,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(top = SandSpacing.xs)
                    )
                }
            }
        }

        item {
            OpsSection(title = "VISUAL SYSTEM", trailing = "CHARCOAL") {
                KeyValueRow(label = "Theme", value = "Monochrome operations", monospaceValue = false)
                KeyValueRow(label = "Background", value = "#050505", showDivider = true)
                KeyValueRow(label = "Surface", value = "#0D0F11", showDivider = true)
                KeyValueRow(label = "Elevated surface", value = "#15181B", showDivider = true)
                KeyValueRow(label = "Primary text", value = "#F2F4F5", showDivider = true)
                KeyValueRow(label = "Secondary text", value = "#A5ADB4", showDivider = true)
                KeyValueRow(label = "Muted text", value = "#7B858D", showDivider = true)
                KeyValueRow(label = "Borders", value = "#262B30")
                TerminalText(
                    text = "Crisp corners, visible borders and disciplined type. No coloured glow or neon accents.",
                    color = SandColors.TextSecondary,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(top = SandSpacing.md)
                )
            }
        }

        item {
            OpsSection(title = "BUILD INFORMATION", trailing = "CURRENT BUILD") {
                versionFacts.forEachIndexed { index, (label, value) ->
                    KeyValueRow(
                        label = label,
                        value = value,
                        monospaceValue = label != "Milestone",
                        showDivider = index < versionFacts.lastIndex
                    )
                }
            }
        }

        item {
            TerminalButton(
                label = "←  Back to dashboard",
                onClick = onBackToDashboard,
                modifier = Modifier.padding(bottom = SandSpacing.sm)
            )
        }
    }
}

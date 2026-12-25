package com.sandevistan.ready.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.sandevistan.ready.core.model.OperatingMode
import com.sandevistan.ready.core.registry.ModuleRegistry
import com.sandevistan.ready.ui.components.SectionDivider
import com.sandevistan.ready.ui.components.TerminalButton
import com.sandevistan.ready.ui.components.TerminalSectionCard
import com.sandevistan.ready.ui.components.TerminalText
import com.sandevistan.ready.ui.navigation.SandevistanRoute
import com.sandevistan.ready.ui.navigation.navigateToTab
import com.sandevistan.ready.ui.theme.SandColors
import com.sandevistan.ready.ui.theme.SandDimens
import com.sandevistan.ready.ui.theme.SandSpacing
import com.sandevistan.ready.ui.viewmodel.SandevistanViewModel

private val modules = ModuleRegistry.modules

@Composable
fun DashboardScreen(padding: PaddingValues, navController: NavController) {
    val viewModel: SandevistanViewModel = viewModel()
    val telemetry by viewModel.telemetry.collectAsStateWithLifecycle()
    val entries by viewModel.activityEntries.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = SandDimens.screenHorizontal, vertical = SandDimens.screenHorizontal)
    ) {
        TerminalText(text = "SANDEVISTAN", color = SandColors.TextPrimary, fontSize = 28.spValue, bold = true)
        TerminalText(
            text = "CYBERSECURITY OPERATIONS TERMINAL",
            color = SandColors.TextMuted,
            fontSize = 13.spValue
        )
        SectionDivider()

        TerminalSectionCard(
            title = "DEVICE STATUS",
            content = {
                TerminalText(text = "Manufacturer: ${telemetry.manufacturer}", color = SandColors.TextSecondary, fontSize = 13.spValue)
                TerminalText(text = "Model: ${telemetry.model}", color = SandColors.TextSecondary, fontSize = 13.spValue)
                TerminalText(text = "Device: ${telemetry.device}", color = SandColors.TextSecondary, fontSize = 13.spValue)
                TerminalText(text = "Board: ${telemetry.board}", color = SandColors.TextSecondary, fontSize = 13.spValue)
                TerminalText(text = "Hardware: ${telemetry.hardware}", color = SandColors.TextSecondary, fontSize = 13.spValue)
                TerminalText(text = "Android: ${telemetry.androidVersion} (SDK ${telemetry.apiLevel})", color = SandColors.TextSecondary, fontSize = 13.spValue)
                TerminalText(text = "Security Patch: ${telemetry.securityPatch}", color = SandColors.TextSecondary, fontSize = 13.spValue)
                TerminalText(text = "ABIs: ${telemetry.supportedAbis.joinToString(", ")}", color = SandColors.TextSecondary, fontSize = 13.spValue)
            }
        )
        SectionDivider()

        TerminalSectionCard(
            title = "ROOT MODE STATUS",
            content = {
                TerminalText(text = "Mode: ${OperatingMode.NON_ROOT.label}", color = SandColors.TextMuted, fontSize = 13.spValue)
                TerminalText(text = "Status: NOT ENABLED", color = SandColors.TextMuted, fontSize = 13.spValue)
                TerminalText(text = "Root: NOT VERIFIED - strict non-root enforcement active", color = SandColors.TextMuted, fontSize = 13.spValue)
            }
        )
        SectionDivider()

        TerminalSectionCard(
            title = "MODULE AVAILABILITY",
            content = {
                modules.forEach { m ->
                    TerminalText(
                        text = "${m.index}. ${m.name} - [${m.status.badge}]",
                        color = SandColors.TextMuted,
                        fontSize = 13.spValue
                    )
                }
            }
        )
        SectionDivider()

        TerminalSectionCard(
            title = "RECENT ACTIVITY",
            content = {
                if (entries.isEmpty()) {
                    TerminalText(text = "No activity recorded yet.", color = SandColors.TextMuted, fontSize = 13.spValue)
                } else {
                    entries.take(5).forEach { entry ->
                        Row(modifier = Modifier.padding(vertical = SandSpacing.xs)) {
                            TerminalText(text = entry.status, color = SandColors.TextMuted, fontSize = 12.spValue)
                            TerminalText(
                                text = entry.action,
                                color = SandColors.TextPrimary,
                                fontSize = 12.spValue,
                                modifier = Modifier.padding(start = SandSpacing.sm)
                            )
                        }
                    }
                }
            }
        )
        SectionDivider()

        TerminalSectionCard(
            title = "QUICK NAVIGATION",
            content = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(SandSpacing.sm)
                ) {
                    TerminalButton(
                        label = "Modules",
                        onClick = { navController.navigateToTab(SandevistanRoute.Modules.route) },
                        modifier = Modifier.weight(1f)
                    )
                    TerminalButton(
                        label = "Activity",
                        onClick = { navController.navigateToTab(SandevistanRoute.Activity.route) },
                        modifier = Modifier.weight(1f)
                    )
                    TerminalButton(
                        label = "Settings",
                        onClick = { navController.navigateToTab(SandevistanRoute.Settings.route) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        )
    }
}

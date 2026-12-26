package com.sandevistan.ready.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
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

@Composable
fun DashboardScreen(
    padding: PaddingValues,
    navController: NavController,
    viewModel: SandevistanViewModel
) {
    val telemetry by viewModel.telemetry.collectAsStateWithLifecycle()
    val entries by viewModel.activityEntries.collectAsStateWithLifecycle()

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
            Column(modifier = Modifier.fillMaxWidth()) {
                TerminalText(text = "SANDEVISTAN", color = SandColors.TextPrimary, fontSize = 28.sp, bold = true)
                TerminalText(
                    text = "CYBERSECURITY OPERATIONS TERMINAL",
                    color = SandColors.TextMuted,
                    fontSize = 13.sp
                )
                SectionDivider()
            }
        }

        item {
            TerminalSectionCard(
                title = "DEVICE STATUS",
                content = {
                    TerminalText(text = "Manufacturer: ${telemetry.manufacturer}", color = SandColors.TextSecondary, fontSize = 13.sp)
                    TerminalText(text = "Model: ${telemetry.model}", color = SandColors.TextSecondary, fontSize = 13.sp)
                    TerminalText(text = "Device: ${telemetry.device}", color = SandColors.TextSecondary, fontSize = 13.sp)
                    TerminalText(text = "Board: ${telemetry.board}", color = SandColors.TextSecondary, fontSize = 13.sp)
                    TerminalText(text = "Hardware: ${telemetry.hardware}", color = SandColors.TextSecondary, fontSize = 13.sp)
                    TerminalText(text = "Android: ${telemetry.androidVersion} (SDK ${telemetry.apiLevel})", color = SandColors.TextSecondary, fontSize = 13.sp)
                    TerminalText(text = "Security Patch: ${telemetry.securityPatch}", color = SandColors.TextSecondary, fontSize = 13.sp)
                    TerminalText(text = "ABIs: ${telemetry.supportedAbis.joinToString(", ")}", color = SandColors.TextSecondary, fontSize = 13.sp)
                }
            )
        }

        item {
            TerminalSectionCard(
                title = "ROOT MODE STATUS",
                content = {
                    TerminalText(text = "Mode: ${OperatingMode.NON_ROOT.label}", color = SandColors.TextMuted, fontSize = 13.sp)
                    TerminalText(text = "Status: NOT ENABLED", color = SandColors.TextMuted, fontSize = 13.sp)
                    TerminalText(text = "Root: NOT VERIFIED - strict non-root enforcement active", color = SandColors.TextMuted, fontSize = 13.sp)
                }
            )
        }

        item {
            TerminalSectionCard(
                title = "MODULE AVAILABILITY",
                content = {
                    ModuleRegistry.modules.forEach { m ->
                        TerminalText(
                            text = "${m.index}. ${m.name} - [${m.status.badge}]",
                            color = SandColors.TextMuted,
                            fontSize = 13.sp
                        )
                    }
                }
            )
        }

        item {
            TerminalSectionCard(
                title = "RECENT ACTIVITY",
                content = {
                    if (entries.isEmpty()) {
                        TerminalText(text = "No activity recorded yet.", color = SandColors.TextMuted, fontSize = 13.sp)
                    } else {
                        entries.take(5).forEach { entry ->
                            Row(modifier = Modifier.padding(vertical = SandSpacing.xs)) {
                                TerminalText(text = entry.status, color = SandColors.TextMuted, fontSize = 12.sp)
                                TerminalText(
                                    text = entry.action,
                                    color = SandColors.TextPrimary,
                                    fontSize = 12.sp,
                                    modifier = Modifier.padding(start = SandSpacing.sm)
                                )
                            }
                        }
                    }
                }
            )
        }

        item {
            TerminalSectionCard(
                title = "QUICK NAVIGATION",
                content = {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(SandSpacing.sm)
                    ) {
                        TerminalButton(
                            label = "Modules",
                            onClick = { navController.navigateToTab(SandevistanRoute.Modules.route) },
                            modifier = Modifier.fillMaxWidth()
                        )
                        TerminalButton(
                            label = "Activity",
                            onClick = { navController.navigateToTab(SandevistanRoute.Activity.route) },
                            modifier = Modifier.fillMaxWidth()
                        )
                        TerminalButton(
                            label = "Settings",
                            onClick = { navController.navigateToTab(SandevistanRoute.Settings.route) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            )
        }
    }
}

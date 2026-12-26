package com.sandevistan.ready.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.sandevistan.ready.core.model.OperatingMode
import com.sandevistan.ready.core.registry.ModuleRegistry
import com.sandevistan.ready.ui.components.KeyValueRow
import com.sandevistan.ready.ui.components.ScreenHeader
import com.sandevistan.ready.ui.components.SectionDivider
import com.sandevistan.ready.ui.components.TerminalButton
import com.sandevistan.ready.ui.components.TerminalSectionCard
import com.sandevistan.ready.ui.components.TerminalText
import com.sandevistan.ready.ui.components.statusTone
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
                ScreenHeader(
                    title = "SANDEVISTAN",
                    kicker = "SECURITY OPERATIONS",
                    subtitle = "Cybersecurity operations terminal"
                )
                SectionDivider()
            }
        }

        item {
            TerminalSectionCard(
                title = "SYSTEM STATE",
                accent = true,
                content = {
                    KeyValueRow(label = "Mode", value = OperatingMode.NON_ROOT.label)
                    KeyValueRow(label = "Root", value = "NOT ENABLED")
                    KeyValueRow(label = "Modules", value = "${ModuleRegistry.modules.size} registered")
                }
            )
        }

        item {
            TerminalSectionCard(
                title = "DEVICE STATUS",
                content = {
                    KeyValueRow(label = "Manufacturer", value = telemetry.manufacturer)
                    KeyValueRow(label = "Model", value = telemetry.model)
                    KeyValueRow(label = "Device", value = telemetry.device)
                    KeyValueRow(label = "Board", value = telemetry.board)
                    KeyValueRow(label = "Hardware", value = telemetry.hardware)
                    KeyValueRow(
                        label = "Android",
                        value = "${telemetry.androidVersion} (SDK ${telemetry.apiLevel})"
                    )
                    KeyValueRow(label = "Security patch", value = telemetry.securityPatch)
                    KeyValueRow(label = "ABIs", value = telemetry.supportedAbis.joinToString(", "))
                }
            )
        }

        item {
            TerminalSectionCard(
                title = "ROOT MODE STATUS",
                content = {
                    KeyValueRow(label = "Mode", value = OperatingMode.NON_ROOT.label)
                    KeyValueRow(label = "Status", value = "NOT ENABLED")
                    TerminalText(
                        text = "Root: NOT VERIFIED - strict non-root enforcement active",
                        color = SandColors.TextMuted,
                        fontSize = 12.sp,
                        maxLines = 3,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(top = SandSpacing.xs)
                    )
                }
            )
        }

        item {
            TerminalSectionCard(
                title = "MODULE AVAILABILITY",
                content = {
                    ModuleRegistry.modules.forEach { module ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = SandSpacing.xs),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TerminalText(
                                text = "${module.index}. ${module.name}",
                                color = SandColors.TextSecondary,
                                fontSize = 13.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                            TerminalText(
                                text = module.status.badge,
                                color = if (statusTone(module.status.badge) ==
                                    com.sandevistan.ready.ui.components.StatusTone.Neutral
                                ) SandColors.TextMuted else SandColors.WarningText,
                                fontSize = 11.sp,
                                monospace = true,
                                maxLines = 1
                            )
                        }
                    }
                }
            )
        }

        item {
            TerminalSectionCard(
                title = "RECENT ACTIVITY",
                content = {
                    if (entries.isEmpty()) {
                        TerminalText(
                            text = "No activity recorded yet.",
                            color = SandColors.TextMuted,
                            fontSize = 13.sp
                        )
                    } else {
                        entries.take(5).forEach { entry ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = SandSpacing.xs),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                TerminalText(
                                    text = entry.status,
                                    color = SandColors.TextMuted,
                                    fontSize = 11.sp,
                                    monospace = true,
                                    maxLines = 1,
                                    modifier = Modifier.padding(end = SandSpacing.sm)
                                )
                                TerminalText(
                                    text = entry.action,
                                    color = SandColors.TextPrimary,
                                    fontSize = 13.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            )
        }

        item {
            TerminalSectionCard(
                title = "NAVIGATION",
                content = {
                    Column {
                        TerminalButton(
                            label = "Modules",
                            onClick = { navController.navigateToTab(SandevistanRoute.Modules.route) },
                            modifier = Modifier.fillMaxWidth()
                        )
                        TerminalButton(
                            label = "Activity",
                            onClick = { navController.navigateToTab(SandevistanRoute.Activity.route) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = SandSpacing.sm)
                        )
                        TerminalButton(
                            label = "Settings",
                            onClick = { navController.navigateToTab(SandevistanRoute.Settings.route) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = SandSpacing.sm)
                        )
                    }
                }
            )
        }
    }
}

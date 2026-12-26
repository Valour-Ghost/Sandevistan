package com.sandevistan.ready.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.sandevistan.ready.core.model.OperatingMode
import com.sandevistan.ready.core.registry.ModuleRegistry
import com.sandevistan.ready.ui.components.CommandMetric
import com.sandevistan.ready.ui.components.KeyValueRow
import com.sandevistan.ready.ui.components.OpsSection
import com.sandevistan.ready.ui.components.ScreenHeader
import com.sandevistan.ready.ui.components.SectionDivider
import com.sandevistan.ready.ui.components.StatusBadge
import com.sandevistan.ready.ui.components.TerminalButton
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
    val moduleFacts = listOf(
        "Mode" to OperatingMode.NON_ROOT.label,
        "Root" to "NOT ENABLED",
        "Modules" to "${ModuleRegistry.modules.size} registered"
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
                title = "SANDEVISTAN",
                kicker = "01  /  SECURITY OPERATIONS",
                subtitle = "A clear view of your device, modules and local activity."
            )
        }

        item {
            OpsSection(title = "SYSTEM STATE", trailing = "NON-ROOT") {
                Row(
                    modifier = Modifier.padding(top = SandSpacing.md),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CommandMetric(
                        label = "MODULES",
                        value = ModuleRegistry.modules.size.toString().padStart(2, '0'),
                        detail = "REGISTERED",
                        modifier = Modifier.weight(1f)
                    )
                    CommandMetric(
                        label = "ACTIVITY",
                        value = entries.size.toString().padStart(2, '0'),
                        detail = "LOCAL ENTRIES",
                        modifier = Modifier.weight(1f)
                    )
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = SandSpacing.md)
                        .background(SandColors.SurfaceElevated, MaterialTheme.shapes.small)
                        .padding(14.dp)
                ) {
                    moduleFacts.forEach { (label, value) ->
                        KeyValueRow(label = label, value = value)
                    }
                }
            }
        }

        item {
            OpsSection(title = "MODULE AVAILABILITY", trailing = "${ModuleRegistry.modules.size} MODULES") {
                ModuleRegistry.modules.forEach { module ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp),
                        horizontalArrangement = Arrangement.spacedBy(SandSpacing.md)
                    ) {
                        TerminalText(
                            text = module.index.toString().padStart(2, '0'),
                            color = SandColors.TextMuted,
                            fontSize = 12.sp,
                            monospace = true,
                            maxLines = 1
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            TerminalText(
                                text = module.name,
                                color = SandColors.TextPrimary,
                                fontSize = 14.sp,
                                bold = true,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            TerminalText(
                                text = module.codeName,
                                color = SandColors.TextMuted,
                                fontSize = 10.sp,
                                monospace = true,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        StatusBadge(
                            text = module.status.badge,
                            tone = statusTone(module.status.badge)
                        )
                    }
                    SectionDivider()
                }
                TerminalButton(
                    label = "Open module index  →",
                    onClick = { navController.navigateToTab(SandevistanRoute.Modules.route) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = SandSpacing.md),
                    primary = true
                )
            }
        }

        item {
            OpsSection(title = "RECENT ACTIVITY", trailing = "${entries.size} LOCAL") {
                if (entries.isEmpty()) {
                    TerminalText(
                        text = "No activity recorded yet. Operations will appear here.",
                        color = SandColors.TextSecondary,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(vertical = SandSpacing.md)
                    )
                } else {
                    entries.take(5).forEach { entry ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 10.dp),
                            horizontalArrangement = Arrangement.spacedBy(SandSpacing.md)
                        ) {
                            TerminalText(
                                text = entry.status,
                                color = SandColors.TextSecondary,
                                fontSize = 10.sp,
                                monospace = true,
                                maxLines = 1
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                TerminalText(
                                    text = entry.action,
                                    color = SandColors.TextPrimary,
                                    fontSize = 14.sp,
                                    bold = true,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                TerminalText(
                                    text = entry.source,
                                    color = SandColors.TextMuted,
                                    fontSize = 10.sp,
                                    monospace = true,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                        SectionDivider()
                    }
                }
                TerminalButton(
                    label = "View activity log  →",
                    onClick = { navController.navigateToTab(SandevistanRoute.Activity.route) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = SandSpacing.md)
                )
            }
        }

        item {
            OpsSection(title = "DEVICE IDENTITY", trailing = telemetry.model) {
                val deviceFacts = listOf(
                    "Manufacturer" to telemetry.manufacturer,
                    "Model" to telemetry.model,
                    "Device" to telemetry.device,
                    "Board" to telemetry.board,
                    "Hardware" to telemetry.hardware,
                    "Android" to "${telemetry.androidVersion} (SDK ${telemetry.apiLevel})",
                    "Security patch" to telemetry.securityPatch,
                    "ABIs" to telemetry.supportedAbis.joinToString(", ")
                )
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
            OpsSection(title = "OPERATING CONSTRAINTS", trailing = "ENFORCED") {
                KeyValueRow(label = "Mode", value = OperatingMode.NON_ROOT.label)
                KeyValueRow(label = "Root", value = "NOT ENABLED")
                TerminalText(
                    text = "Root access is not verified. Strict non-root enforcement remains active; no privileged commands are requested.",
                    color = SandColors.TextSecondary,
                    fontSize = 13.sp,
                    maxLines = 4,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = SandSpacing.md)
                )
                TerminalButton(
                    label = "Application settings  →",
                    onClick = { navController.navigateToTab(SandevistanRoute.Settings.route) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = SandSpacing.md)
                )
            }
        }
    }
}

package com.sandevistan.ready.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sandevistan.ready.core.model.RootStatus
import com.sandevistan.ready.core.registry.ModuleRegistry
import com.sandevistan.ready.ui.components.CapabilityListItem
import com.sandevistan.ready.ui.components.KeyValueRow
import com.sandevistan.ready.ui.components.OpsSection
import com.sandevistan.ready.ui.components.ScreenHeader
import com.sandevistan.ready.ui.components.StatusBadge
import com.sandevistan.ready.ui.components.TerminalButton
import com.sandevistan.ready.ui.components.TerminalSectionCard
import com.sandevistan.ready.ui.components.TerminalText
import com.sandevistan.ready.ui.components.statusTone
import com.sandevistan.ready.ui.theme.SandColors
import com.sandevistan.ready.ui.theme.SandDimens
import com.sandevistan.ready.ui.theme.SandSpacing

@Composable
fun ModuleScreen(
    id: String,
    padding: PaddingValues,
    onBack: () -> Unit
) {
    val module = ModuleRegistry.getById(id)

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
            if (module == null) {
                ScreenHeader(
                    title = "MODULE NOT FOUND",
                    kicker = "MODULE  /  ${id.uppercase()}"
                )
            } else {
                ScreenHeader(
                    title = module.name,
                    kicker = "${module.index.toString().padStart(2, '0')}  /  ${module.codeName}",
                    subtitle = module.category
                )
            }
        }

        if (module == null) {
            item {
                TerminalSectionCard(
                    title = "UNKNOWN MODULE",
                    content = {
                        TerminalText(
                            text = "No module matches that identifier.",
                            color = SandColors.TextSecondary,
                            fontSize = 14.sp
                        )
                    }
                )
            }
        } else {
            item {
                OpsSection(title = "MODULE OVERVIEW", trailing = module.codeName) {
                    TerminalText(
                        text = module.description,
                        color = SandColors.TextPrimary,
                        fontSize = 15.sp,
                        modifier = Modifier.padding(top = SandSpacing.md)
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = SandSpacing.md),
                        horizontalArrangement = Arrangement.spacedBy(SandSpacing.md)
                    ) {
                        TerminalText(
                            text = "IMPLEMENTATION",
                            color = SandColors.TextMuted,
                            fontSize = 10.sp,
                            monospace = true,
                            modifier = Modifier.weight(1f)
                        )
                        StatusBadge(
                            text = module.status.badge,
                            tone = statusTone(module.status.badge)
                        )
                    }
                }
            }
            item {
                OpsSection(title = "OPERATING MODE", trailing = "LOCAL POLICY") {
                    KeyValueRow(
                        label = "Default mode",
                        value = module.defaultMode.label,
                        showDivider = true
                    )
                    KeyValueRow(label = "Root status", value = RootStatus.NOT_ENABLED.display)
                    TerminalText(
                        text = "Capabilities retain their declared mode requirements. No privileged access is enabled by this interface.",
                        color = SandColors.TextSecondary,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(top = SandSpacing.md)
                    )
                }
            }
            item {
                OpsSection(
                    title = "CAPABILITIES",
                    trailing = module.capabilities.size.toString().padStart(2, '0')
                ) {
                    if (module.capabilities.isEmpty()) {
                        TerminalText(
                            text = "No capabilities declared.",
                            color = SandColors.TextSecondary,
                            fontSize = 14.sp,
                            modifier = Modifier.padding(vertical = SandSpacing.md)
                        )
                    } else {
                        module.capabilities.forEachIndexed { index, capability ->
                            CapabilityListItem(
                                capability = capability,
                                index = index,
                                modifier = Modifier.fillMaxWidth(),
                                showDivider = index < module.capabilities.lastIndex
                            )
                        }
                    }
                }
            }
            item {
                OpsSection(title = "IMPLEMENTATION STATUS", trailing = "REGISTRY DATA") {
                    TerminalText(
                        text = "No fabricated results will be displayed. Availability and mode information come directly from the module registry.",
                        color = SandColors.TextSecondary,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(vertical = SandSpacing.md)
                    )
                }
            }
        }
        item {
            TerminalButton(
                label = "←  Back to modules",
                onClick = onBack,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

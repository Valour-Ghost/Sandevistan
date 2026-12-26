package com.sandevistan.ready.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import com.sandevistan.ready.core.model.RootStatus
import com.sandevistan.ready.core.registry.ModuleRegistry
import com.sandevistan.ready.ui.components.CapabilityListItem
import com.sandevistan.ready.ui.components.KeyValueRow
import com.sandevistan.ready.ui.components.ScreenHeader
import com.sandevistan.ready.ui.components.SectionDivider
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
            .padding(padding),
        contentPadding = PaddingValues(
            horizontal = SandDimens.screenHorizontal,
            vertical = SandDimens.screenHorizontal
        ),
        verticalArrangement = Arrangement.spacedBy(SandDimens.cardGap)
    ) {
        item {
            if (module == null) {
                ScreenHeader(
                    title = "MODULE NOT FOUND",
                    kicker = id.uppercase()
                )
            } else {
                ScreenHeader(
                    title = module.name,
                    kicker = module.codeName,
                    subtitle = module.category
                )
            }
            SectionDivider()
        }

        if (module == null) {
            item {
                TerminalSectionCard(
                    title = "UNKNOWN MODULE",
                    content = {
                        TerminalText(
                            text = "No module matches that identifier.",
                            color = SandColors.TextMuted,
                            fontSize = 13.sp
                        )
                    }
                )
            }
            item {
                TerminalButton(
                    label = "Back",
                    onClick = onBack,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        } else {
            item {
                TerminalSectionCard(
                    title = "DESCRIPTION",
                    content = {
                        TerminalText(
                            text = module.description,
                            color = SandColors.TextPrimary,
                            fontSize = 14.sp
                        )
                    }
                )
            }
            item {
                TerminalSectionCard(
                    title = "OPERATING MODE",
                    content = {
                        KeyValueRow(label = "Default", value = module.defaultMode.label)
                        KeyValueRow(label = "Root", value = RootStatus.NOT_ENABLED.display)
                    }
                )
            }
            item {
                TerminalSectionCard(
                    title = "CAPABILITIES",
                    content = {
                        if (module.capabilities.isEmpty()) {
                            TerminalText(
                                text = "No capabilities declared.",
                                color = SandColors.TextMuted,
                                fontSize = 13.sp
                            )
                        } else {
                            module.capabilities.forEachIndexed { index, cap ->
                                CapabilityListItem(
                                    capability = cap,
                                    modifier = Modifier.fillMaxWidth(),
                                    showDivider = index < module.capabilities.lastIndex
                                )
                            }
                        }
                    }
                )
            }
            item {
                TerminalSectionCard(
                    title = "IMPLEMENTATION STATUS",
                    content = {
                        StatusBadge(
                            text = module.status.badge,
                            tone = statusTone(module.status.badge)
                        )
                        TerminalText(
                            text = "No fabricated results will be displayed.",
                            color = SandColors.TextMuted,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(top = SandSpacing.sm)
                        )
                    }
                )
            }
            item {
                TerminalButton(
                    label = "Back",
                    onClick = onBack,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

package com.sandevistan.ready.ui.screens

import androidx.compose.foundation.layout.Column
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
import com.sandevistan.ready.ui.components.SectionDivider
import com.sandevistan.ready.ui.components.StatusBadge
import com.sandevistan.ready.ui.components.TerminalButton
import com.sandevistan.ready.ui.components.TerminalSectionCard
import com.sandevistan.ready.ui.components.TerminalText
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
        )
    ) {
        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                if (module == null) {
                    TerminalText(text = "MODULE NOT FOUND", color = SandColors.TextPrimary, fontSize = 22.sp, bold = true)
                } else {
                    TerminalText(text = module.name.uppercase(), color = SandColors.TextPrimary, fontSize = 22.sp, bold = true)
                    TerminalText(text = module.codeName, color = SandColors.TextMuted, fontSize = 13.sp)
                    TerminalText(text = module.category, color = SandColors.TextMuted, fontSize = 12.sp)
                }
                SectionDivider()
            }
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
                SectionDivider()
                TerminalButton(label = "Back", onClick = onBack, modifier = Modifier.fillMaxWidth())
            }
        } else {
            item {
                TerminalSectionCard(
                    title = "DESCRIPTION",
                    content = {
                        TerminalText(text = module.description, color = SandColors.TextPrimary, fontSize = 13.sp)
                    }
                )
            }
            item {
                TerminalSectionCard(
                    title = "OPERATING MODE",
                    content = {
                        TerminalText(text = "Default: ${module.defaultMode.label}", color = SandColors.TextMuted, fontSize = 13.sp)
                        TerminalText(text = "Root: ${RootStatus.NOT_ENABLED.display}", color = SandColors.TextMuted, fontSize = 13.sp)
                    }
                )
            }
            item {
                TerminalSectionCard(
                    title = "CAPABILITIES",
                    content = {
                        if (module.capabilities.isEmpty()) {
                            TerminalText(text = "No capabilities declared.", color = SandColors.TextMuted, fontSize = 13.sp)
                        } else {
                            module.capabilities.forEach { cap ->
                                CapabilityListItem(
                                    capability = cap,
                                    modifier = Modifier.fillMaxWidth()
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
                        StatusBadge(text = module.status.badge)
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
                SectionDivider()
                TerminalButton(label = "Back", onClick = onBack, modifier = Modifier.fillMaxWidth())
            }
        }
    }
}

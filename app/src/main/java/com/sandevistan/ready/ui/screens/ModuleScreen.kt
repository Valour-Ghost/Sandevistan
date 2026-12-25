package com.sandevistan.ready.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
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
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = SandDimens.screenHorizontal, vertical = SandDimens.screenHorizontal)
    ) {
        if (module == null) {
            TerminalText(text = "MODULE NOT FOUND", color = SandColors.TextPrimary, fontSize = 22.spValue, bold = true)
            SectionDivider()
            TerminalSectionCard(
                title = "UNKNOWN MODULE",
                content = {
                    TerminalText(
                        text = "No module matches that identifier.",
                        color = SandColors.TextMuted,
                        fontSize = 13.spValue
                    )
                }
            )
            SectionDivider()
            TerminalButton(label = "Back", onClick = onBack, modifier = Modifier.fillMaxWidth())
        } else {
            TerminalText(text = module.name.uppercase(), color = SandColors.TextPrimary, fontSize = 22.spValue, bold = true)
            TerminalText(text = module.codeName, color = SandColors.TextMuted, fontSize = 13.spValue)
            TerminalText(text = module.category, color = SandColors.TextMuted, fontSize = 12.spValue)
            SectionDivider()
            TerminalSectionCard(
                title = "DESCRIPTION",
                content = {
                    TerminalText(text = module.description, color = SandColors.TextPrimary, fontSize = 13.spValue)
                }
            )
            SectionDivider()
            TerminalSectionCard(
                title = "OPERATING MODE",
                content = {
                    TerminalText(text = "Default: ${module.defaultMode.label}", color = SandColors.TextMuted, fontSize = 13.spValue)
                    TerminalText(text = "Root: ${RootStatus.NOT_ENABLED.display}", color = SandColors.TextMuted, fontSize = 13.spValue)
                }
            )
            SectionDivider()
            TerminalSectionCard(
                title = "CAPABILITIES",
                content = {
                    if (module.capabilities.isEmpty()) {
                        TerminalText(text = "No capabilities declared.", color = SandColors.TextMuted, fontSize = 13.spValue)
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
            SectionDivider()
            TerminalSectionCard(
                title = "IMPLEMENTATION STATUS",
                content = {
                    StatusBadge(text = module.status.badge)
                    TerminalText(
                        text = "No fabricated results will be displayed.",
                        color = SandColors.TextMuted,
                        fontSize = 12.spValue,
                        modifier = Modifier.padding(top = SandSpacing.sm)
                    )
                }
            )
            SectionDivider()
            TerminalButton(label = "Back", onClick = onBack, modifier = Modifier.fillMaxWidth())
        }
    }
}

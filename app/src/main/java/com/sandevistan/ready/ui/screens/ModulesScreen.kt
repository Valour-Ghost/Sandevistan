package com.sandevistan.ready.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sandevistan.ready.core.registry.ModuleRegistry
import com.sandevistan.ready.ui.components.ModuleCard
import com.sandevistan.ready.ui.components.SectionDivider
import com.sandevistan.ready.ui.components.TerminalText
import com.sandevistan.ready.ui.theme.SandColors
import com.sandevistan.ready.ui.theme.SandDimens
import com.sandevistan.ready.ui.theme.SandSpacing

private val modules = ModuleRegistry.modules

@Composable
fun ModulesScreen(
    padding: PaddingValues,
    onModuleClick: (String) -> Unit
) {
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
            TerminalText(text = "MODULES", color = SandColors.TextPrimary, fontSize = 22.spValue, bold = true)
            TerminalText(
                text = "Select a module to open its dedicated screen.",
                color = SandColors.TextMuted,
                fontSize = 13.spValue
            )
            SectionDivider()
        }
        items(modules, key = { it.id }) { module ->
            ModuleCard(
                descriptor = module,
                onClick = { onModuleClick(module.id) },
                modifier = Modifier.padding(vertical = SandSpacing.sm)
            )
        }
    }
}

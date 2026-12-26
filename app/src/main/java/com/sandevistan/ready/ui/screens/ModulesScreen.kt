package com.sandevistan.ready.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sandevistan.ready.core.registry.ModuleRegistry
import com.sandevistan.ready.ui.components.ModuleCard
import com.sandevistan.ready.ui.components.OpsSection
import com.sandevistan.ready.ui.components.ScreenHeader
import com.sandevistan.ready.ui.components.TerminalText
import com.sandevistan.ready.ui.theme.SandColors
import com.sandevistan.ready.ui.theme.SandDimens
import com.sandevistan.ready.ui.theme.SandSpacing

@Composable
fun ModulesScreen(
    padding: PaddingValues,
    onModuleClick: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(SandColors.Background)
            .padding(padding),
        contentPadding = PaddingValues(
            horizontal = SandDimens.screenHorizontal,
            vertical = SandDimens.screenHorizontal
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            ScreenHeader(
                title = "MODULES",
                subtitle = "Inspect the tools available in this non-root environment.",
                kicker = "02  /  MODULE INDEX"
            )
        }
        item {
            OpsSection(
                title = "AVAILABLE TOOLS",
                trailing = "${ModuleRegistry.modules.size.toString().padStart(2, '0')} REGISTERED"
            ) {
                TerminalText(
                    text = "Select a module to inspect its capabilities and operating requirements.",
                    color = SandColors.TextSecondary,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(top = SandSpacing.md, bottom = 4.dp)
                )
            }
        }
        items(ModuleRegistry.modules, key = { it.id }) { module ->
            ModuleCard(
                descriptor = module,
                onClick = { onModuleClick(module.id) }
            )
        }
        item {
            TerminalText(
                text = "MODULE STATUS IS REPORTED BY THE LOCAL REGISTRY.",
                color = SandColors.TextMuted,
                fontSize = 10.sp,
                monospace = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = SandSpacing.md, bottom = SandSpacing.lg)
            )
        }
    }
}

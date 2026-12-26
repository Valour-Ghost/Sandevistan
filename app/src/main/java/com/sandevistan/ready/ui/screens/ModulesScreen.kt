package com.sandevistan.ready.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.sandevistan.ready.core.registry.ModuleRegistry
import com.sandevistan.ready.ui.components.ModuleCard
import com.sandevistan.ready.ui.components.ScreenHeader
import com.sandevistan.ready.ui.components.SectionDivider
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
            .padding(padding),
        contentPadding = PaddingValues(
            horizontal = SandDimens.screenHorizontal,
            vertical = SandDimens.screenHorizontal
        ),
        verticalArrangement = Arrangement.spacedBy(SandDimens.cardGap)
    ) {
        item {
            ScreenHeader(
                title = "MODULES",
                subtitle = "Select a module to open its dedicated screen.",
                kicker = "${ModuleRegistry.modules.size} REGISTERED"
            )
            SectionDivider()
        }
        items(ModuleRegistry.modules, key = { it.id }) { module ->
            ModuleCard(
                descriptor = module,
                onClick = { onModuleClick(module.id) }
            )
        }
    }
}

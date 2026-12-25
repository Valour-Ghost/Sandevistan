package com.sandevistan.ready.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sandevistan.ready.ui.components.SectionDivider
import com.sandevistan.ready.ui.components.TerminalButton
import com.sandevistan.ready.ui.components.TerminalSectionCard
import com.sandevistan.ready.ui.components.TerminalText
import com.sandevistan.ready.ui.theme.SandColors
import com.sandevistan.ready.ui.theme.SandDimens
import com.sandevistan.ready.ui.theme.SandSpacing
import com.sandevistan.ready.ui.viewmodel.SandevistanViewModel

@Composable
fun ActivityScreen(padding: PaddingValues) {
    val viewModel: SandevistanViewModel = viewModel()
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
            TerminalText(text = "ACTIVITY", color = SandColors.TextPrimary, fontSize = 22.spValue, bold = true)
            TerminalText(
                text = "Local activity log and operation history.",
                color = SandColors.TextMuted,
                fontSize = 13.spValue
            )
            SectionDivider()
        }

        if (entries.isEmpty()) {
            item {
                TerminalSectionCard(
                    title = "EMPTY STATE",
                    content = {
                        TerminalText(
                            text = "No activity has been recorded yet.",
                            color = SandColors.TextMuted,
                            fontSize = 14.spValue
                        )
                        TerminalText(
                            text = "Activity entries will appear here as modules are used.",
                            color = SandColors.TextMuted,
                            fontSize = 12.spValue
                        )
                    }
                )
            }
        } else {
            items(entries, key = { it.id }) { entry ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = SandSpacing.xs),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(0.dp),
                    colors = CardDefaults.cardColors(containerColor = SandColors.Surface),
                    border = androidx.compose.foundation.BorderStroke(SandDimens.border, SandColors.BorderStrong)
                ) {
                    androidx.compose.foundation.layout.Column(modifier = Modifier.padding(SandDimens.cardPadding)) {
                        androidx.compose.foundation.layout.Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            TerminalText(text = entry.source, color = SandColors.TextPrimary, fontSize = 13.spValue, bold = true)
                            TerminalText(text = entry.status, color = SandColors.TextMuted, fontSize = 11.spValue)
                        }
                        TerminalText(
                            text = entry.action,
                            color = SandColors.TextPrimary,
                            fontSize = 13.spValue,
                            modifier = Modifier.padding(top = SandSpacing.xs)
                        )
                        TerminalText(
                            text = entry.details,
                            color = SandColors.TextMuted,
                            fontSize = 11.spValue,
                            modifier = Modifier.padding(top = SandSpacing.xs)
                        )
                    }
                }
            }
        }

        item {
            SectionDivider()
            TerminalButton(
                label = "Clear Log",
                onClick = { viewModel.clearActivity() },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

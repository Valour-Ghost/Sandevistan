package com.sandevistan.ready.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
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
            TerminalText(text = "ACTIVITY", color = SandColors.TextPrimary, fontSize = 22.sp, bold = true)
            TerminalText(
                text = "Local activity log and operation history.",
                color = SandColors.TextMuted,
                fontSize = 13.sp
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
                            fontSize = 14.sp
                        )
                        TerminalText(
                            text = "Activity entries will appear here as modules are used.",
                            color = SandColors.TextMuted,
                            fontSize = 12.sp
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
                    shape = MaterialTheme.shapes.small,
                    colors = CardDefaults.cardColors(containerColor = SandColors.Surface),
                    border = BorderStroke(SandDimens.border, SandColors.BorderStrong)
                ) {
                    Column(modifier = Modifier.padding(SandDimens.cardPadding)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            TerminalText(text = entry.source, color = SandColors.TextPrimary, fontSize = 13.sp, bold = true)
                            TerminalText(text = entry.status, color = SandColors.TextMuted, fontSize = 11.sp)
                        }
                        TerminalText(
                            text = entry.action,
                            color = SandColors.TextPrimary,
                            fontSize = 13.sp,
                            modifier = Modifier.padding(top = SandSpacing.xs)
                        )
                        TerminalText(
                            text = entry.details,
                            color = SandColors.TextMuted,
                            fontSize = 11.sp,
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

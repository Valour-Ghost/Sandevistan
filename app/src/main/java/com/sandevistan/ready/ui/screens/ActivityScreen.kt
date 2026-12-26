package com.sandevistan.ready.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.sandevistan.ready.ui.components.ActivityEntryRow
import com.sandevistan.ready.ui.components.OpsSection
import com.sandevistan.ready.ui.components.ScreenHeader
import com.sandevistan.ready.ui.components.TerminalButton
import com.sandevistan.ready.ui.components.TerminalSectionCard
import com.sandevistan.ready.ui.components.TerminalText
import com.sandevistan.ready.ui.theme.SandColors
import com.sandevistan.ready.ui.theme.SandDimens
import com.sandevistan.ready.ui.theme.SandSpacing
import com.sandevistan.ready.ui.viewmodel.SandevistanViewModel

@Composable
fun ActivityScreen(
    padding: PaddingValues,
    viewModel: SandevistanViewModel
) {
    val entries by viewModel.activityEntries.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(SandColors.Background)
            .padding(padding),
        contentPadding = PaddingValues(
            horizontal = SandDimens.screenHorizontal,
            vertical = SandDimens.screenHorizontal
        ),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            ScreenHeader(
                title = "ACTIVITY",
                kicker = "03  /  LOCAL OPERATIONS",
                subtitle = "A readable record of activity on this device."
            )
        }

        item {
            OpsSection(
                title = "EVENT TIMELINE",
                trailing = "${entries.size.toString().padStart(2, '0')} ENTRIES"
            ) {
                TerminalText(
                    text = if (entries.isEmpty()) "WAITING FOR LOCAL EVENTS" else "MOST RECENT ACTIVITY",
                    color = SandColors.TextSecondary,
                    fontSize = 11.sp,
                    monospace = true,
                    modifier = Modifier.padding(top = SandSpacing.md)
                )
            }
        }

        if (entries.isEmpty()) {
            item {
                TerminalSectionCard(
                    title = "NO ACTIVITY RECORDED",
                    accent = true,
                    content = {
                        TerminalText(
                            text = "This device has no recorded operations yet.",
                            color = SandColors.TextPrimary,
                            fontSize = 15.sp
                        )
                        TerminalText(
                            text = "Activity entries will appear here as modules are used. This log is local to the application.",
                            color = SandColors.TextSecondary,
                            fontSize = 13.sp,
                            modifier = Modifier.padding(top = SandSpacing.sm)
                        )
                    }
                )
            }
        } else {
            itemsIndexed(entries, key = { _, entry -> entry.id }) { index, entry ->
                ActivityEntryRow(
                    index = index,
                    timestamp = entry.timestamp,
                    source = entry.source,
                    status = entry.status,
                    action = entry.action,
                    details = entry.details,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        item {
            OpsSection(title = "LOG CONTROLS", trailing = "THIS DEVICE") {
                TerminalText(
                    text = "Clearing removes the local activity log. It does not change module availability or operating mode.",
                    color = SandColors.TextSecondary,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(vertical = SandSpacing.md)
                )
                TerminalButton(
                    label = "Clear local activity log",
                    onClick = { viewModel.clearActivity() },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

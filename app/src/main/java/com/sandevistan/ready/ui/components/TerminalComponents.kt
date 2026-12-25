package com.sandevistan.ready.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.TextUnit

@Composable
fun TerminalSectionCard(
    modifier: Modifier = Modifier,
    title: String,
    padding: PaddingValues = PaddingValues(0.dp),
    content: @Composable () -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(padding)
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF0D0D0D)),
        border = BorderStroke(width = 1.dp, color = Color(0xFF333333))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                color = Color(0xFF9E9E9E),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            content()
        }
    }
}

@Composable
fun TerminalText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = Color.White,
    fontSize: TextUnit = 14.sp,
    bold: Boolean = false,
    monospace: Boolean = true
) {
    Text(
        text = text,
        modifier = modifier,
        color = color,
        fontSize = fontSize,
        fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
        fontFamily = if (monospace) FontFamily.Monospace else FontFamily.Default
    )
}

@Composable
fun ModuleCard(
    descriptor: com.sandevistan.ready.core.model.ModuleDescriptor,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color(0xFF0D0D0D)),
        border = BorderStroke(width = 1.dp, color = Color(0xFF333333))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                TerminalText(text = descriptor.name, color = Color.White, fontSize = 16.sp, bold = true)
                Spacer(modifier = Modifier.height(4.dp))
                TerminalText(
                    text = "${descriptor.codeName}  •  ${descriptor.category}",
                    color = Color(0xFF9E9E9E),
                    fontSize = 11.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                TerminalText(
                    text = "[STATUS] ${descriptor.status.badge}",
                    color = Color(0xFF9E9E9E),
                    fontSize = 11.sp
                )
            }
            TerminalText(text = ">", color = Color(0xFF9E9E9E), fontSize = 18.sp)
        }
    }
}

@Composable
fun CapabilityListItem(
    capability: com.sandevistan.ready.core.model.Capability,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth().padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TerminalText(
            text = capability.name,
            color = Color.White,
            fontSize = 12.sp
        )
        Spacer(modifier = Modifier.weight(1f))
        TerminalText(
            text = capability.requiredMode.label,
            color = Color(0xFF9E9E9E),
            fontSize = 10.sp
        )
    }
}

@Composable
fun SectionDivider(modifier: Modifier = Modifier) {
    Spacer(
        modifier = modifier
            .fillMaxWidth()
            .height(1.dp)
            .padding(vertical = 8.dp)
    )
}

package com.sandevistan.ready.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sandevistan.ready.core.model.Capability
import com.sandevistan.ready.core.model.ModuleDescriptor
import com.sandevistan.ready.ui.theme.SandColors
import com.sandevistan.ready.ui.theme.SandDimens
import com.sandevistan.ready.ui.theme.SandSpacing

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
            .padding(vertical = SandSpacing.xs),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = SandColors.Surface),
        border = BorderStroke(SandDimens.border, SandColors.BorderStrong)
    ) {
        Column(modifier = Modifier.padding(SandDimens.cardPadding)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = SandColors.TextSecondary,
                modifier = Modifier.padding(bottom = SandSpacing.md)
            )
            content()
        }
    }
}

@Composable
fun TerminalText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = SandColors.TextPrimary,
    fontSize: TextUnit = 14.sp,
    bold: Boolean = false,
    monospace: Boolean = true,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip
) {
    Text(
        text = text,
        modifier = modifier,
        color = color,
        fontSize = fontSize,
        lineHeight = (fontSize.value * 1.35f).sp,
        fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
        fontFamily = if (monospace) FontFamily.Monospace else FontFamily.Default,
        maxLines = maxLines,
        overflow = overflow
    )
}

@Composable
fun TerminalButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.heightIn(min = SandDimens.touchTarget),
        shape = MaterialTheme.shapes.large,
        contentPadding = PaddingValues(horizontal = SandSpacing.lg, vertical = 0.dp),
        border = BorderStroke(SandDimens.border, SandColors.BorderStrong),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = SandColors.SurfaceElevated,
            contentColor = SandColors.TextPrimary
        )
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun StatusBadge(
    text: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = SandColors.SurfacePressed,
        shape = RoundedCornerShape(50),
        border = BorderStroke(SandDimens.border, SandColors.BorderStrong)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = SandColors.TextSecondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = SandSpacing.sm, vertical = SandSpacing.xs)
        )
    }
}

@Composable
fun ModuleCard(
    descriptor: ModuleDescriptor,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = SandColors.Surface),
        border = BorderStroke(SandDimens.border, SandColors.BorderStrong)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(SandDimens.cardPadding),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(SandSpacing.md)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                TerminalText(
                    text = descriptor.name,
                    color = SandColors.TextPrimary,
                    fontSize = 16.sp,
                    bold = true,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                TerminalText(
                    text = "${descriptor.codeName}  •  ${descriptor.category}",
                    color = SandColors.TextMuted,
                    fontSize = 12.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = SandSpacing.xs)
                )
                StatusBadge(
                    text = descriptor.status.badge,
                    modifier = Modifier.padding(top = SandSpacing.sm)
                )
            }
            TerminalText(
                text = "›",
                color = SandColors.TextMuted,
                fontSize = 22.sp,
                modifier = Modifier.align(Alignment.CenterVertically)
            )
        }
    }
}

@Composable
fun CapabilityListItem(
    capability: Capability,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = SandSpacing.xs),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(SandSpacing.sm)
    ) {
        TerminalText(
            text = capability.name,
            color = SandColors.TextPrimary,
            fontSize = 13.sp,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )
        TerminalText(
            text = capability.requiredMode.label,
            color = SandColors.TextMuted,
            fontSize = 11.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun SectionDivider(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = SandSpacing.sm)
            .height(1.dp)
            .clip(RoundedCornerShape(50))
            .background(SandColors.Border)
    )
}

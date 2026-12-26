package com.sandevistan.ready.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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

enum class StatusTone { Neutral, Warning, Danger }

/**
 * Shared screen header so every destination has identical top hierarchy.
 */
@Composable
fun ScreenHeader(
    title: String,
    modifier: Modifier = Modifier,
    kicker: String? = null,
    subtitle: String? = null
) {
    Column(modifier = modifier.fillMaxWidth()) {
        if (kicker != null) {
            TerminalText(
                text = kicker,
                color = SandColors.TextMuted,
                fontSize = 11.sp,
                monospace = true,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(SandSpacing.xs))
        }
        TerminalText(
            text = title,
            color = SandColors.TextPrimary,
            fontSize = 22.sp,
            bold = true,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        if (subtitle != null) {
            TerminalText(
                text = subtitle,
                color = SandColors.TextMuted,
                fontSize = 13.sp,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(top = SandSpacing.xs)
            )
        }
    }
}

@Composable
fun TerminalSectionCard(
    modifier: Modifier = Modifier,
    title: String,
    padding: PaddingValues = PaddingValues(0.dp),
    accent: Boolean = false,
    content: @Composable () -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(padding),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = SandColors.Surface),
        border = BorderStroke(SandDimens.border, SandColors.Border)
    ) {
        Column(modifier = Modifier.padding(SandDimens.cardPadding)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (accent) {
                    Box(
                        modifier = Modifier
                            .width(SandDimens.accentBarWidth)
                            .height(SandDimens.accentBarHeight)
                            .clip(RoundedCornerShape(50))
                            .background(SandColors.Accent)
                    )
                    Spacer(Modifier.width(SandSpacing.sm))
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = SandColors.TextMuted,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(Modifier.height(SandSpacing.md))
            content()
        }
    }
}

/**
 * Text primitive. Sans-serif by default; pass `monospace = true` for technical
 * identifiers, codes and system values.
 */
@Composable
fun TerminalText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = SandColors.TextPrimary,
    fontSize: TextUnit = 14.sp,
    bold: Boolean = false,
    monospace: Boolean = false,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip
) {
    Text(
        text = text,
        modifier = modifier,
        color = color,
        fontSize = fontSize,
        lineHeight = (fontSize.value * 1.35f).sp,
        fontWeight = if (bold) FontWeight.SemiBold else FontWeight.Normal,
        fontFamily = if (monospace) FontFamily.Monospace else FontFamily.SansSerif,
        maxLines = maxLines,
        overflow = overflow
    )
}

/**
 * Label/value row used for system and device facts.
 * Label uses sans-serif, value uses monospace for technical strings.
 */
@Composable
fun KeyValueRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    monospaceValue: Boolean = true
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = SandSpacing.xs),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(SandSpacing.md)
    ) {
        TerminalText(
            text = label,
            color = SandColors.TextMuted,
            fontSize = 13.sp,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(0.42f)
        )
        TerminalText(
            text = value,
            color = SandColors.TextSecondary,
            fontSize = 13.sp,
            monospace = monospaceValue,
            maxLines = 4,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(0.58f)
        )
    }
}

@Composable
fun TerminalButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    primary: Boolean = false
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.heightIn(min = SandDimens.buttonHeight),
        shape = MaterialTheme.shapes.large,
        contentPadding = PaddingValues(horizontal = SandSpacing.lg, vertical = 0.dp),
        border = BorderStroke(
            SandDimens.border,
            if (primary) SandColors.BorderStrong else SandColors.Border
        ),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = if (primary) SandColors.TextPrimary else SandColors.SurfaceElevated,
            contentColor = if (primary) SandColors.Background else SandColors.TextPrimary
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
    modifier: Modifier = Modifier,
    tone: StatusTone = StatusTone.Neutral
) {
    val borderColor = when (tone) {
        StatusTone.Neutral -> SandColors.Border
        StatusTone.Warning -> SandColors.WarningBorder
        StatusTone.Danger -> SandColors.DangerBorder
    }
    val surfaceColor = when (tone) {
        StatusTone.Neutral -> SandColors.SurfacePressed
        StatusTone.Warning -> SandColors.WarningSurface
        StatusTone.Danger -> SandColors.DangerSurface
    }
    val textColor = when (tone) {
        StatusTone.Neutral -> SandColors.TextSecondary
        StatusTone.Warning -> SandColors.WarningText
        StatusTone.Danger -> SandColors.DangerText
    }
    Surface(
        modifier = modifier,
        color = surfaceColor,
        shape = RoundedCornerShape(50),
        border = BorderStroke(SandDimens.border, borderColor)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = textColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = SandSpacing.sm, vertical = SandSpacing.xs)
        )
    }
}

/** Maps the registry's status badge string to a muted display tone. */
fun statusTone(badge: String): StatusTone = when (badge.uppercase()) {
    "NOT AVAILABLE" -> StatusTone.Warning
    else -> StatusTone.Neutral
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
        border = BorderStroke(SandDimens.border, SandColors.Border)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(SandDimens.cardPadding),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(SandSpacing.md)
        ) {
            TerminalText(
                text = descriptor.index.toString().padStart(2, '0'),
                color = SandColors.TextMuted,
                fontSize = 13.sp,
                monospace = true,
                maxLines = 1
            )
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
                    monospace = true,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = SandSpacing.xs)
                )
                StatusBadge(
                    text = descriptor.status.badge,
                    tone = statusTone(descriptor.status.badge),
                    modifier = Modifier.padding(top = SandSpacing.sm)
                )
            }
            TerminalText(
                text = "›",
                color = SandColors.TextMuted,
                fontSize = 22.sp,
                maxLines = 1,
                modifier = Modifier.align(Alignment.CenterVertically)
            )
        }
    }
}

@Composable
fun CapabilityListItem(
    capability: Capability,
    modifier: Modifier = Modifier,
    showDivider: Boolean = false
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 44.dp)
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
                monospace = true,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        if (showDivider) {
            SectionDivider()
        }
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
            .background(SandColors.Border.copy(alpha = 0.6f))
    )
}

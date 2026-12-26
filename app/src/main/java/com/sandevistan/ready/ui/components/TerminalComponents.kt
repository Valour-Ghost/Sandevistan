package com.sandevistan.ready.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class StatusTone { Neutral, Warning, Danger }

/** Distinctive brand masthead: a framed monogram, not a generic dashboard hero. */
@Composable
fun ScreenHeader(
    title: String,
    modifier: Modifier = Modifier,
    kicker: String? = null,
    subtitle: String? = null
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = SandSpacing.sm, bottom = SandSpacing.lg)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(SandSpacing.md)
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .border(1.dp, SandColors.TextPrimary, MaterialTheme.shapes.extraSmall)
                    .padding(4.dp)
                    .border(1.dp, SandColors.BorderStrong, MaterialTheme.shapes.extraSmall),
                contentAlignment = Alignment.Center
            ) {
                TerminalText(
                    text = "S",
                    color = SandColors.TextPrimary,
                    fontSize = 23.sp,
                    monospace = true,
                    bold = true,
                    maxLines = 1
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                TerminalText(
                    text = kicker ?: "SECURITY OPERATIONS",
                    color = SandColors.TextSecondary,
                    fontSize = 11.sp,
                    monospace = true,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Box(
                    Modifier
                        .padding(top = 8.dp)
                        .width(32.dp)
                        .height(2.dp)
                        .background(SandColors.TextPrimary)
                )
            }
            TerminalText(
                text = "SDV",
                color = SandColors.TextMuted,
                fontSize = 11.sp,
                monospace = true,
                maxLines = 1
            )
        }
        Text(
            text = title,
            style = MaterialTheme.typography.displaySmall,
            color = SandColors.TextPrimary,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = SandSpacing.lg)
        )
        if (subtitle != null) {
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = SandColors.TextSecondary,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(top = SandSpacing.xs)
            )
        }
    }
}

/** Bordered panel with a label strip that touches the outer frame. */
@Composable
fun OpsSection(
    title: String,
    modifier: Modifier = Modifier,
    trailing: String? = null,
    content: @Composable () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(SandColors.Surface, MaterialTheme.shapes.small)
            .border(1.dp, SandColors.BorderStrong, MaterialTheme.shapes.small)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(SandColors.SurfaceElevated)
                .padding(horizontal = 14.dp, vertical = 11.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(SandSpacing.sm)
        ) {
            Box(Modifier.size(4.dp).background(SandColors.TextPrimary))
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = SandColors.TextPrimary,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            if (trailing != null) {
                TerminalText(
                    text = trailing,
                    color = SandColors.TextSecondary,
                    fontSize = 11.sp,
                    monospace = true,
                    maxLines = 2,
                    textAlign = TextAlign.End,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.widthIn(max = 120.dp)
                )
            }
        }
        SectionDivider()
        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 4.dp)) {
            content()
        }
    }
}

/** Three-cell live operational readout with hard separators. */
@Composable
fun OperationStatusStrip(
    mode: String,
    root: String,
    modules: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .background(SandColors.Surface, MaterialTheme.shapes.extraSmall)
            .border(1.dp, SandColors.BorderStrong, MaterialTheme.shapes.extraSmall)
    ) {
        OperationStatusCell(label = "MODE", value = mode, modifier = Modifier.weight(1.2f))
        Box(Modifier.width(1.dp).fillMaxHeight().background(SandColors.BorderStrong))
        OperationStatusCell(label = "ROOT", value = root, modifier = Modifier.weight(1.4f))
        Box(Modifier.width(1.dp).fillMaxHeight().background(SandColors.BorderStrong))
        OperationStatusCell(label = "MODULES", value = modules, modifier = Modifier.weight(1f))
    }
}

@Composable
private fun OperationStatusCell(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(horizontal = 10.dp, vertical = 12.dp)) {
        TerminalText(
            text = label,
            color = SandColors.TextMuted,
            fontSize = 11.sp,
            monospace = true,
            maxLines = 1
        )
        TerminalText(
            text = value,
            color = SandColors.TextPrimary,
            fontSize = 12.sp,
            monospace = true,
            bold = true,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 5.dp)
        )
    }
}

/** Retained for self-contained notices and unknown-state panels. */
@Composable
fun TerminalSectionCard(
    modifier: Modifier = Modifier,
    title: String,
    padding: PaddingValues = PaddingValues(0.dp),
    accent: Boolean = false,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(padding),
        shape = MaterialTheme.shapes.small,
        color = SandColors.Surface,
        border = BorderStroke(SandDimens.border, SandColors.BorderStrong)
    ) {
        Column(modifier = Modifier.padding(SandDimens.cardPadding)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (accent) {
                    Box(
                        modifier = Modifier
                            .width(3.dp)
                            .height(18.dp)
                            .background(SandColors.Accent)
                    )
                    Spacer(Modifier.width(SandSpacing.sm))
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = SandColors.TextPrimary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(Modifier.height(SandSpacing.md))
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
    monospace: Boolean = false,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip
) {
    Text(
        text = text,
        modifier = modifier,
        color = color,
        fontSize = fontSize,
        lineHeight = (fontSize.value * 1.4f).sp,
        fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
        fontFamily = if (monospace) FontFamily.Monospace else FontFamily.SansSerif,
        maxLines = maxLines,
        overflow = overflow
    )
}

/** Technical facts with a stable label rail and readable live values. */
@Composable
fun KeyValueRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    monospaceValue: Boolean = true,
    showDivider: Boolean = false
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min)
                .padding(vertical = 9.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(SandSpacing.md)
        ) {
            Box(
                Modifier
                    .width(2.dp)
                    .fillMaxHeight()
                    .background(SandColors.BorderStrong)
            )
            TerminalText(
                text = label,
                color = SandColors.TextMuted,
                fontSize = 11.sp,
                monospace = true,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(0.38f)
            )
            TerminalText(
                text = value,
                color = SandColors.TextPrimary,
                fontSize = 13.sp,
                monospace = monospaceValue,
                maxLines = 4,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(0.62f)
            )
        }
        if (showDivider) {
            SectionDivider()
        }
    }
}

@Composable
fun CommandMetric(
    label: String,
    value: String,
    detail: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(SandColors.SurfaceElevated)
            .border(SandDimens.border, SandColors.Border, MaterialTheme.shapes.extraSmall)
            .padding(horizontal = 12.dp, vertical = 10.dp)
    ) {
        TerminalText(
            text = label,
            color = SandColors.TextMuted,
            fontSize = 11.sp,
            monospace = true,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        TerminalText(
            text = value,
            color = SandColors.TextPrimary,
            fontSize = 25.sp,
            bold = true,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 4.dp)
        )
        TerminalText(
            text = detail,
            color = SandColors.TextSecondary,
            fontSize = 11.sp,
            monospace = true,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 2.dp)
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
        shape = MaterialTheme.shapes.small,
        contentPadding = PaddingValues(horizontal = SandSpacing.lg, vertical = 0.dp),
        border = BorderStroke(
            SandDimens.border,
            if (primary) SandColors.TextPrimary else SandColors.BorderStrong
        ),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = if (primary) SandColors.TextPrimary else SandColors.SurfaceElevated,
            contentColor = if (primary) SandColors.Background else SandColors.TextPrimary
        )
    ) {
        Text(
            text = label.uppercase(),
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
        StatusTone.Neutral -> SandColors.BorderStrong
        StatusTone.Warning -> SandColors.WarningBorder
        StatusTone.Danger -> SandColors.DangerBorder
    }
    val surfaceColor = when (tone) {
        StatusTone.Neutral -> SandColors.SurfaceElevated
        StatusTone.Warning -> SandColors.WarningSurface
        StatusTone.Danger -> SandColors.DangerSurface
    }
    val textColor = when (tone) {
        StatusTone.Neutral -> SandColors.TextPrimary
        StatusTone.Warning -> SandColors.WarningText
        StatusTone.Danger -> SandColors.DangerText
    }
    Surface(
        modifier = modifier,
        color = surfaceColor,
        shape = MaterialTheme.shapes.extraSmall,
        border = BorderStroke(SandDimens.border, borderColor)
    ) {
        Text(
            text = text.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = textColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
        )
    }
}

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
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.small,
        color = SandColors.Surface,
        border = BorderStroke(SandDimens.border, SandColors.BorderStrong)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min)
        ) {
            Column(
                modifier = Modifier
                    .width(42.dp)
                    .fillMaxHeight()
                    .background(SandColors.SurfaceElevated)
                    .padding(top = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                TerminalText(
                    text = descriptor.index.toString().padStart(2, '0'),
                    color = SandColors.TextPrimary,
                    fontSize = 12.sp,
                    monospace = true,
                    maxLines = 1
                )
            }
            Box(Modifier.width(1.dp).fillMaxHeight().background(SandColors.BorderStrong))
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 14.dp, vertical = 16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TerminalText(
                        text = descriptor.name,
                        color = SandColors.TextPrimary,
                        fontSize = 16.sp,
                        bold = true,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    TerminalText(
                        text = "→",
                        color = SandColors.TextPrimary,
                        fontSize = 19.sp,
                        maxLines = 1
                    )
                }
                TerminalText(
                    text = descriptor.codeName,
                    color = SandColors.TextSecondary,
                    fontSize = 11.sp,
                    monospace = true,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 5.dp)
                )
                TerminalText(
                    text = descriptor.category,
                    color = SandColors.TextMuted,
                    fontSize = 11.sp,
                    monospace = true,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 3.dp)
                )
                StatusBadge(
                    text = descriptor.status.badge,
                    tone = statusTone(descriptor.status.badge),
                    modifier = Modifier.padding(top = 10.dp)
                )
            }
        }
    }
}

/** Complete sequential capability row: identifier, description, mode and permissions. */
@Composable
fun CapabilityListItem(
    capability: Capability,
    index: Int = 0,
    modifier: Modifier = Modifier,
    showDivider: Boolean = false
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(
            modifier = Modifier
                .width(30.dp)
                .fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TerminalText(
                text = (index + 1).toString().padStart(2, '0'),
                color = SandColors.TextPrimary,
                fontSize = 11.sp,
                monospace = true,
                maxLines = 1
            )
            Box(
                Modifier
                    .padding(top = 8.dp)
                    .width(1.dp)
                    .fillMaxHeight()
                    .background(SandColors.BorderStrong)
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            TerminalText(
                text = capability.name,
                color = SandColors.TextPrimary,
                fontSize = 15.sp,
                bold = true,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            TerminalText(
                text = capability.id,
                color = SandColors.TextMuted,
                fontSize = 11.sp,
                monospace = true,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(top = 4.dp)
            )
            TerminalText(
                text = capability.description,
                color = SandColors.TextSecondary,
                fontSize = 13.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
            KeyValueRow(
                label = "Required mode",
                value = capability.requiredMode.label,
                modifier = Modifier.padding(top = 4.dp)
            )
            if (capability.requiredPermissions.isNotEmpty()) {
                capability.requiredPermissions.forEach { permission ->
                    KeyValueRow(label = "Permission", value = permission)
                }
            }
        }
    }
    if (showDivider) {
        SectionDivider()
    }
}

@Composable
fun formatActivityTimestamp(timestamp: Long): String = remember(timestamp) {
    SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date(timestamp))
}

@Composable
fun ActivityEntryRow(
    index: Int,
    timestamp: Long,
    source: String,
    status: String,
    action: String,
    details: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min)
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(
                modifier = Modifier
                    .width(32.dp)
                    .fillMaxHeight()
                    .background(SandColors.SurfaceElevated)
                    .padding(vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                TerminalText(
                    text = (index + 1).toString().padStart(2, '0'),
                    color = SandColors.TextPrimary,
                    fontSize = 11.sp,
                    monospace = true,
                    maxLines = 1
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TerminalText(
                        text = source,
                        color = SandColors.TextSecondary,
                        fontSize = 11.sp,
                        monospace = true,
                        bold = true,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    StatusBadge(text = status)
                }
                TerminalText(
                    text = action,
                    color = SandColors.TextPrimary,
                    fontSize = 15.sp,
                    bold = true,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 8.dp)
                )
                TerminalText(
                    text = formatActivityTimestamp(timestamp),
                    color = SandColors.TextMuted,
                    fontSize = 11.sp,
                    monospace = true,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 5.dp)
                )
                TerminalText(
                    text = details,
                    color = SandColors.TextSecondary,
                    fontSize = 13.sp,
                    maxLines = 4,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 5.dp)
                )
            }
        }
        SectionDivider()
    }
}

@Composable
fun SectionDivider(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(SandColors.Border)
    )
}

package codes.chriskeenan.home.client.app.shared.feature.list.composable

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import codes.chriskeenan.home.client.app.shared.api.list.ListItem
import codes.chriskeenan.home.client.app.shared.api.list.ListItemPhase
import codes.chriskeenan.home.client.app.shared.api.list.ListStyle

/**
 * A flexible List Item UI that supports both TODO (checklist) and Jira/Kanban style items.
 *
 * High-level information shown:
 * - Title and optional subtitle
 * - Status chip (with color hint)
 * - Due date (if present)
 * - Labels (condensed)
 * - Assignee count and attachment count
 * - Optional icon/banner thumbnail
 * - Optional checkbox affordance for CHECKLIST
 *
 * Best practices:
 * - Material3 Card and typography
 * - Compact/comfortable density knob via [compact]
 * - Accessible content by default (no essential info in color only)
 */
@Composable
public fun ListItemCard(
    item: ListItem,
    style: ListStyle,
    modifier: Modifier = Modifier,
    compact: Boolean = false,
    showCheckbox: Boolean = style == ListStyle.CHECKLIST,
    checked: Boolean = item.status.phase == ListItemPhase.COMPLETED,
    onCheckedChange: ((Boolean) -> Unit)? = null,
    onClick: (() -> Unit)? = null,
    trailingContent: (@Composable () -> Unit)? = null,
    leadingContent: (@Composable () -> Unit)? = null,
) {
    val cs = MaterialTheme.colorScheme
    val verticalPad = if (compact) 10.dp else 14.dp
    val horizontalPad = if (compact) 12.dp else 16.dp

    Card(
        modifier = modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier),
        colors = CardDefaults.cardColors(containerColor = cs.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = horizontalPad, vertical = verticalPad),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Leading: optional checkbox/icon/avatar/banner thumb
            if (showCheckbox && onCheckedChange != null) {
                // Lightweight circular checkbox style using a colored dot to avoid extra deps
                val dotColor = statusColorOrDefault(item.status.color, cs).copy(alpha = if (checked) 1f else 0.5f)
                Box(
                    modifier = Modifier
                        .size(22.dp)
                        .clip(CircleShape)
                        .background(dotColor)
                        .clickable { onCheckedChange(!checked) },
                )
            } else if (leadingContent != null) {
                leadingContent()
            } else if (item.images?.icon != null) {
                // Placeholder circle for icon URL (actual image loading is platform-specific; keep as colored circle)
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(cs.surfaceVariant),
                )
            }

            if (showCheckbox || leadingContent != null || item.images?.icon != null) {
                Spacer(Modifier.width(12.dp))
            }

            Column(modifier = Modifier.weight(1f)) {
                // Title row with optional trailing actions
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = item.title,
                        style = if (compact) MaterialTheme.typography.titleSmall else MaterialTheme.typography.titleMedium,
                        color = cs.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.width(8.dp))
                    // Status chip near the title
                    StatusChip(label = item.status.label, color = statusColorOrDefault(item.status.color, cs))
                    Spacer(Modifier.weight(1f))
                    if (trailingContent != null) trailingContent()
                }

                // Subtitle / labels / due summary line
                val secondary = remember(item) { buildSecondaryLine(item) }
                if (secondary.isNotBlank()) {
                    Spacer(Modifier.height(if (compact) 2.dp else 4.dp))
                    Text(
                        text = secondary,
                        style = if (compact) MaterialTheme.typography.bodySmall else MaterialTheme.typography.bodyMedium,
                        color = cs.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                // Footer badges row: counts, category, complexity
                val footerBadges = remember(item) { buildFooterBadges(item) }
                if (footerBadges.isNotEmpty()) {
                    Spacer(Modifier.height(if (compact) 6.dp else 8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        footerBadges.forEach { badge ->
                            InfoBadge(text = badge)
                        }
                    }
                }
            }
        }

        // Optional banner image placeholder under content for Kanban style
        if (!compact && style == ListStyle.KANBAN && item.images?.banner != null) {
            Spacer(Modifier.height(4.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            )
        }
    }
}

@Composable
private fun StatusChip(label: String, color: Color) {
    val cs = MaterialTheme.colorScheme
    AssistChip(
        onClick = {},
        label = { Text(label, color = cs.onPrimaryContainer) },
        colors = AssistChipDefaults.assistChipColors(
            containerColor = color.copy(alpha = 0.25f),
            labelColor = cs.onSurface,
            leadingIconContentColor = cs.onSurface
        )
    )
}

@Composable
private fun InfoBadge(text: String) {
    val cs = MaterialTheme.colorScheme
    AssistChip(
        onClick = {},
        label = { Text(text, maxLines = 1, overflow = TextOverflow.Ellipsis) },
        colors = AssistChipDefaults.assistChipColors(
            containerColor = cs.surfaceVariant.copy(alpha = 0.6f),
            labelColor = cs.onSurfaceVariant,
        )
    )
}

private fun statusColorOrDefault(statusColor: Color?, cs: androidx.compose.material3.ColorScheme): Color =
    statusColor ?: when (val phase = ListItemPhase.values().firstOrNull { it == ListItemPhase.IN_PROGRESS }) {
        ListItemPhase.NOT_STARTED -> cs.primary
        ListItemPhase.IN_PROGRESS -> cs.secondary
        ListItemPhase.PAUSED -> cs.tertiary
        ListItemPhase.COMPLETED -> cs.primary
        else -> cs.primary
    }

private fun AnnotatedString?.plainTextOrNull(): String? = this?.text?.takeIf { it.isNotBlank() }

private fun buildSecondaryLine(item: ListItem): String {
    val parts = mutableListOf<String>()
    item.subtitle?.let { if (it.isNotBlank()) parts.add(it) }
    // Prefer labels if present (condensed)
    if (item.labels.isNotEmpty()) {
        parts.add(item.labels.take(3).joinToString(prefix = "#", separator = " #"))
        if (item.labels.size > 3) parts.add("+${item.labels.size - 3}")
    }
    // Due date summary (simple ISO fallback; caller can pass preformatted subtitle if needed)
    item.dueAt?.let { parts.add("Due ${it}") }
    return parts.joinToString(" • ")
}

private fun buildFooterBadges(item: ListItem): List<String> {
    val out = mutableListOf<String>()
    if (item.category != null && item.category.isNotBlank()) out += item.category
    item.complexity?.let { out += it }
    if (item.assigneeIds.isNotEmpty()) out += "${item.assigneeIds.size} assignee${if (item.assigneeIds.size == 1) "" else "s"}"
    val attachmentCount = item.attachments.size
    if (attachmentCount > 0) out += "$attachmentCount attachment${if (attachmentCount == 1) "" else "s"}"
    return out
}

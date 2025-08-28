package codes.chriskeenan.home.client.app.shared.feature.list.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.NetworkListBoard
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.NetworkListStyle
import coil3.compose.AsyncImage
import home.client.app.shared.generated.resources.Res
import home.client.app.shared.generated.resources.list_board_style_checklist
import home.client.app.shared.generated.resources.list_board_style_kanban
import home.client.app.shared.generated.resources.list_board_style_shopping
import org.jetbrains.compose.resources.stringResource

/**
 * Elegant, responsive list item for a ListBoard. Intended for LazyColumn usage.
 * Shows title, optional description, and a high-level style badge (Shopping / Checklist / Kanban).
 * - Uses Material3 and the app's HomeTheme colors and typography.
 * - Clickable to open board details.
 * - Designed to look good on mobile, desktop, TV and other form factors.
 */
@Composable
public fun ListBoardListItem(
    board: NetworkListBoard,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    compact: Boolean = false,
) {
    val cs = MaterialTheme.colorScheme

    Card(
        modifier = modifier,
        onClick = onClick
    ) {
        ListItem(
            leadingContent = {
                // Leading style indicator (subtle colored dot)
                StyleIndicator(
                    style = board.style,
                    size = if (compact) 20.dp else 24.dp,
                )
            },
            headlineContent = {
                Text(
                    text = board.title,
                    style = if (compact) MaterialTheme.typography.titleSmall else MaterialTheme.typography.titleMedium,
                    color = cs.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            },
            supportingContent = {
                Column {
                    val description = board.description?.text
                    if (!description.isNullOrBlank()) {
                        Spacer(Modifier.height(if (compact) 2.dp else 4.dp))
                        Text(
                            text = description,
                            style = if (compact) MaterialTheme.typography.bodySmall else MaterialTheme.typography.bodyMedium,
                            color = cs.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }

                    // Optional subtle footer with counts (members • columns)
                    val members = board.members.size
                    val columns = board.columns.size
                    if (members > 0 || columns > 0) {
                        Spacer(Modifier.height(if (compact) 6.dp else 8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            if (members > 0) InfoBadge(text = "$members member${if (members == 1) "" else "s"}")
                            if (columns > 0) InfoBadge(text = "$columns column${if (columns == 1) "" else "s"}")
                        }
                    }
                }
            },
            trailingContent = {
                StyleChip(style = board.style)
            }
        )
    }
}

@Composable
private fun StyleIndicator(
    style: NetworkListStyle,
    icon: String? = null,
    size: Dp = 20.dp,
) {
    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(style.containerColor()),
        contentAlignment = Alignment.Center,
    ) {
        if (!icon.isNullOrBlank()) {
            AsyncImage(
                modifier = Modifier.matchParentSize(),
                model = icon,
                contentDescription = null,
            )
        }
    }
}


@Composable
private fun StyleChip(style: NetworkListStyle) {
    AssistChip(
        onClick = {},
        label = { Text(text = style.labelText()) },
        colors = AssistChipDefaults.assistChipColors(
            containerColor = style.containerColor(),
            labelColor = style.contentColor(),
        ),
        border = null,
    )
}

@Composable
private fun InfoBadge(text: String) {
    val cs = MaterialTheme.colorScheme
    AssistChip(
        onClick = {},
        label = {
            Text(
                text = text,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        colors = AssistChipDefaults.assistChipColors(
            containerColor = cs.surfaceVariant.copy(alpha = 0.6f),
            labelColor = cs.onSurfaceVariant,
        )
    )
}

@Composable
private fun NetworkListStyle.labelText(): String = when (this) {
    NetworkListStyle.SHOPPING -> stringResource(Res.string.list_board_style_shopping)
    NetworkListStyle.CHECKLIST -> stringResource(Res.string.list_board_style_checklist)
    NetworkListStyle.KANBAN -> stringResource(Res.string.list_board_style_kanban)
}

@Composable
@ReadOnlyComposable
private fun NetworkListStyle.containerColor(): Color = when (this) {
    NetworkListStyle.SHOPPING -> MaterialTheme.colorScheme.tertiary
    NetworkListStyle.CHECKLIST -> MaterialTheme.colorScheme.primary
    NetworkListStyle.KANBAN -> MaterialTheme.colorScheme.secondary
}

@Composable
@ReadOnlyComposable
private fun NetworkListStyle.contentColor(): Color = when (this) {
    NetworkListStyle.SHOPPING -> MaterialTheme.colorScheme.onTertiary
    NetworkListStyle.CHECKLIST -> MaterialTheme.colorScheme.onPrimary
    NetworkListStyle.KANBAN -> MaterialTheme.colorScheme.onSecondary
}
package codes.chriskeenan.home.client.app.shared.feature.list.composable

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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import codes.chriskeenan.home.client.app.shared.api.list.ListBoard
import codes.chriskeenan.home.client.app.shared.api.list.ListStyle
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
    board: ListBoard,
    modifier: Modifier = Modifier,
    compact: Boolean = false,
    onClick: (() -> Unit)? = null,
) {
    val cs = MaterialTheme.colorScheme
    val verticalPad = if (compact) 10.dp else 14.dp
    val horizontalPad = if (compact) 12.dp else 16.dp

    Card(
        modifier = modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier),
        colors = CardDefaults.cardColors(containerColor = cs.surface),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = horizontalPad, vertical = verticalPad),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Leading style indicator (subtle colored dot)
            Box(
                modifier = Modifier
                    .size(if (compact) 20.dp else 24.dp)
                    .clip(CircleShape)
                    .background(styleColor(board.style, cs))
            )

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = board.title,
                        style = if (compact) MaterialTheme.typography.titleSmall else MaterialTheme.typography.titleMedium,
                        color = cs.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Spacer(Modifier.width(8.dp))
                    StyleChip(style = board.style)
                }

                val description = board.description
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
        }
    }
}

@Composable
private fun StyleChip(style: ListStyle) {
    val label = when (style) {
        ListStyle.SHOPPING -> stringResource(Res.string.list_board_style_shopping)
        ListStyle.CHECKLIST -> stringResource(Res.string.list_board_style_checklist)
        ListStyle.KANBAN -> stringResource(Res.string.list_board_style_kanban)
    }
    val cs = MaterialTheme.colorScheme
    AssistChip(
        onClick = {},
        label = { Text(label) },
        colors = AssistChipDefaults.assistChipColors(
            containerColor = cs.surfaceVariant.copy(alpha = 0.6f),
            labelColor = cs.onSurfaceVariant,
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

@Composable
@ReadOnlyComposable
private fun styleColor(style: ListStyle, cs: androidx.compose.material3.ColorScheme): Color = when (style) {
    ListStyle.SHOPPING -> cs.tertiary
    ListStyle.CHECKLIST -> cs.primary
    ListStyle.KANBAN -> cs.secondary
}

package codes.chriskeenan.home.client.app.shared.feature.list.composable

import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.NetworkListItem
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.NetworkListItemAttachment
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.NetworkListItemImages
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.NetworkListItemPhase
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.NetworkListItemStatus
import codes.chriskeenan.home.client.app.shared.feature.list.data.network.model.NetworkListStyle
import codes.chriskeenan.home.client.app.shared.theme.HomeTheme
import kotlinx.datetime.Clock

@Composable
private fun SampleListItem(
    title: String = "Design onboarding flow",
    subtitle: String? = "Update copy and add illustrations",
    style: NetworkListStyle = NetworkListStyle.CHECKLIST,
    labels: List<String> = listOf("design", "v1", "priority-high"),
    withBanner: Boolean = false,
): NetworkListItem {
    val now = Clock.System.now()
    return NetworkListItem(
        id = "item-1",
        boardId = "list-1",
        columnId = "col-1",
        orderKey = "a~",
        status = NetworkListItemStatus(
            key = "in_progress",
            label = "In Progress",
            phase = NetworkListItemPhase.IN_PROGRESS,
        ),
        title = title,
        subtitle = subtitle,
        images = NetworkListItemImages(
            icon = "https://example.com/icon.png",
            banner = if (withBanner) "https://example.com/banner.jpg" else null,
        ),
        assigneeIds = listOf("u1", "u2"),
        category = "UX",
        labels = labels,
        dueAt = now,
        attachments = listOf(
            NetworkListItemAttachment(uri = "file://doc-1", mimeType = "application/pdf", name = "Spec"),
            NetworkListItemAttachment(uri = "file://image-1", mimeType = "image/png", name = "Mock")
        ),
    )
}

@Preview(name = "Checklist • Light", showBackground = true, widthDp = 420)
@Preview(
    name = "Checklist • Dark",
    showBackground = true,
    widthDp = 420,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun ListItemCardChecklistPreview() {
    HomeTheme {
        Surface(modifier = Modifier.fillMaxWidth()) {
            ListItemCard(
                item = SampleListItem(style = NetworkListStyle.CHECKLIST),
                style = NetworkListStyle.CHECKLIST,
                compact = false,
                onCheckedChange = {},
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Preview(name = "Kanban • Light", showBackground = true, widthDp = 420)
@Preview(
    name = "Kanban • Dark",
    showBackground = true,
    widthDp = 420,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun ListItemCardKanbanPreview() {
    HomeTheme {
        Surface(modifier = Modifier.fillMaxWidth()) {
            ListItemCard(
                item = SampleListItem(title = "Implement API integration", style = NetworkListStyle.KANBAN, withBanner = true),
                style = NetworkListStyle.KANBAN,
                compact = false,
                onCheckedChange = null,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

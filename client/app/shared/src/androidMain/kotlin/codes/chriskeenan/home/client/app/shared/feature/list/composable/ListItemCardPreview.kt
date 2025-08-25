package codes.chriskeenan.home.client.app.shared.feature.list.composable

import android.content.res.Configuration
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import codes.chriskeenan.home.client.app.shared.api.list.ListItem
import codes.chriskeenan.home.client.app.shared.api.list.ListItemAttachment
import codes.chriskeenan.home.client.app.shared.api.list.ListItemImages
import codes.chriskeenan.home.client.app.shared.api.list.ListItemPhase
import codes.chriskeenan.home.client.app.shared.api.list.ListItemStatus
import codes.chriskeenan.home.client.app.shared.api.list.ListStyle
import codes.chriskeenan.home.client.app.shared.theme.HomeTheme
import kotlinx.datetime.Clock

@Composable
private fun SampleListItem(
    title: String = "Design onboarding flow",
    subtitle: String? = "Update copy and add illustrations",
    style: ListStyle = ListStyle.CHECKLIST,
    labels: List<String> = listOf("design", "v1", "priority-high"),
    withBanner: Boolean = false,
): ListItem {
    val now = Clock.System.now()
    return ListItem(
        id = "item-1",
        listId = "list-1",
        columnId = "col-1",
        orderKey = "a~",
        status = ListItemStatus(
            key = "in_progress",
            label = "In Progress",
            phase = ListItemPhase.IN_PROGRESS,
        ),
        title = title,
        subtitle = subtitle,
        images = ListItemImages(
            icon = "https://example.com/icon.png",
            banner = if (withBanner) "https://example.com/banner.jpg" else null,
        ),
        assigneeIds = listOf("u1", "u2"),
        category = "UX",
        labels = labels,
        complexity = "M",
        dueAt = now,
        attachments = listOf(
            ListItemAttachment(uri = "file://doc-1", mimeType = "application/pdf", name = "Spec"),
            ListItemAttachment(uri = "file://image-1", mimeType = "image/png", name = "Mock")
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
                item = SampleListItem(style = ListStyle.CHECKLIST),
                style = ListStyle.CHECKLIST,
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
                item = SampleListItem(title = "Implement API integration", style = ListStyle.KANBAN, withBanner = true),
                style = ListStyle.KANBAN,
                compact = false,
                onCheckedChange = null,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

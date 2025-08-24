package codes.chriskeenan.home.client.app.shared.feature.butler.composable

import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.text.AnnotatedString
import codes.chriskeenan.home.client.app.shared.theme.HomeTheme

@Preview(name = "Butler Screen (Light)", showBackground = true)
@Preview(name = "Butler Screen (Dark)", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun ButlerScreenPreview() {
    HomeTheme {
        val conversations = listOf(
            ButlerConversationSummary(id = "c1", title = "Groceries", lastMessagePreview = "I'll add milk and eggs."),
            ButlerConversationSummary(id = "c2", title = "Weekend Trip", lastMessagePreview = "Booked the cabin for Fri-Sun."),
            ButlerConversationSummary(id = "c3", title = "Home Automation", lastMessagePreview = "Turned off all lights."),
        )
        val selectedConversationId = conversations.first().id

        val messages = listOf(
            ButlerMessage(
                id = "m1",
                role = ButlerMessageRole.User,
                plainText = "Plan a simple dinner for tonight with what's in the fridge.",
                status = ButlerMessageStatus.Sent
            ),
            ButlerMessage(
                id = "m2",
                role = ButlerMessageRole.Assistant,
                richText = AnnotatedString("How about a veggie omelette with a side salad? I can start a grocery list for the missing items."),
                attachments = listOf(
                    ButlerAttachment.File(fileName = "grocery_list.txt", sizeBytes = 1024, mimeType = "text/plain")
                ),
                status = ButlerMessageStatus.Sent
            ),
            ButlerMessage(
                id = "m3",
                role = ButlerMessageRole.User,
                plainText = "Show me the last pantry photo.",
                status = ButlerMessageStatus.Sent
            ),
            ButlerMessage(
                id = "m4",
                role = ButlerMessageRole.Assistant,
                richText = AnnotatedString("Here it is."),
                attachments = listOf(
                    ButlerAttachment.Image(url = "https://picsum.photos/200/200", contentDescription = "Pantry photo")
                ),
                status = ButlerMessageStatus.Sent
            ),
        )

        val running = listOf(
            ButlerTask(id = "t1", title = "Syncing shopping list", subtitle = "Kitchen iPad", state = ButlerTaskState.Running)
        )
        val scheduled = listOf(
            ButlerTask(id = "t2", title = "Water plants", subtitle = "Tomorrow 9:00 AM", state = ButlerTaskState.Scheduled),
            ButlerTask(id = "t3", title = "Backup media server", subtitle = "Sun 2:00 AM", state = ButlerTaskState.Scheduled)
        )

        ButlerScreen(
            conversations = conversations,
            selectedConversationId = selectedConversationId,
            onSelectConversation = {},
            onCreateConversation = {},
            onDeleteConversation = {},

            messages = messages,
            onOpenAttachment = {},
            onRetryMessage = {},

            runningTasks = running,
            scheduledTasks = scheduled,
            onStopTask = {},
            onOpenTask = {},

            input = "",
            onInputChange = {},
            onSend = {},
            onAttachFileClick = {},
            onAttachImageClick = {},

            modifier = Modifier.fillMaxSize()
        )
    }
}

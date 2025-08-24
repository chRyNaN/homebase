package codes.chriskeenan.home.client.app.shared.feature.butler.composable

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Attachment
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage

/**
 * Stateless, state-hoisted composable that renders the Butler (AI chatbot + agent) UI scaffold.
 *
 * This composable is UI-only: all state is hoisted via parameters, and all interactions are surfaced
 * via callbacks. It is designed to be responsive across mobile, desktop, and TV form factors.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
public fun ButlerScreen(
    modifier: Modifier = Modifier,
    // Conversations
    conversations: List<ButlerConversationSummary>,
    selectedConversationId: String?,
    onSelectConversation: (String) -> Unit,
    onCreateConversation: () -> Unit,
    onDeleteConversation: (String) -> Unit,

    // Messages for the selected conversation
    messages: List<ButlerMessage>,
    onOpenAttachment: (ButlerAttachment) -> Unit,
    onRetryMessage: (String) -> Unit, // messageId

    // Running / scheduled tasks
    runningTasks: List<ButlerTask>,
    scheduledTasks: List<ButlerTask>,
    onStopTask: (String) -> Unit, // taskId
    onOpenTask: (String) -> Unit, // taskId

    // Input
    input: String,
    onInputChange: (String) -> Unit,
    onSend: () -> Unit,
    onAttachFileClick: () -> Unit,
    onAttachImageClick: () -> Unit,

    // UI tuning
    contentPadding: PaddingValues = PaddingValues(16.dp),
    sidebarMinWidth: Dp = 280.dp,
) {
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isWide = maxWidth >= 920.dp
        if (isWide) {
            Row(modifier = Modifier.fillMaxSize()) {
                ButlerConversationSidebar(
                    conversations = conversations,
                    selectedConversationId = selectedConversationId,
                    onSelectConversation = onSelectConversation,
                    onCreateConversation = onCreateConversation,
                    onDeleteConversation = onDeleteConversation,
                    modifier = Modifier
                        .widthIn(min = sidebarMinWidth)
                        .fillMaxHeight()
                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant)
                )
                Divider(modifier = Modifier.width(1.dp).fillMaxHeight())
                ButlerContentArea(
                    messages = messages,
                    runningTasks = runningTasks,
                    scheduledTasks = scheduledTasks,
                    onOpenAttachment = onOpenAttachment,
                    onRetryMessage = onRetryMessage,
                    onStopTask = onStopTask,
                    onOpenTask = onOpenTask,
                    input = input,
                    onInputChange = onInputChange,
                    onSend = onSend,
                    onAttachFileClick = onAttachFileClick,
                    onAttachImageClick = onAttachImageClick,
                    contentPadding = contentPadding,
                    modifier = Modifier.weight(1f).fillMaxHeight()
                )
            }
        } else {
            // Narrow: Top app bar with conversation selector
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = conversations.firstOrNull { it.id == selectedConversationId }?.title
                                        ?: "Select conversation",
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Icon(Icons.Default.ArrowDropDown, contentDescription = null)
                            }
                        },
                        actions = {
                            IconButton(onClick = onCreateConversation) {
                                Icon(Icons.Default.Add, contentDescription = "New conversation")
                            }
                        }
                    )
                }
            ) { padding ->
                Column(Modifier.fillMaxSize()) {
                    // Lightweight conversation selector row for mobile
                    ConversationSelectorRow(
                        conversations = conversations,
                        selectedConversationId = selectedConversationId,
                        onSelectConversation = onSelectConversation,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                    Divider()
                    ButlerContentArea(
                        messages = messages,
                        runningTasks = runningTasks,
                        scheduledTasks = scheduledTasks,
                        onOpenAttachment = onOpenAttachment,
                        onRetryMessage = onRetryMessage,
                        onStopTask = onStopTask,
                        onOpenTask = onOpenTask,
                        input = input,
                        onInputChange = onInputChange,
                        onSend = onSend,
                        onAttachFileClick = onAttachFileClick,
                        onAttachImageClick = onAttachImageClick,
                        contentPadding = PaddingValues(
                            start = contentPadding.calculateStartPadding(LayoutDirection.Ltr),
                            end = contentPadding.calculateEndPadding(LayoutDirection.Ltr),
                            top = contentPadding.calculateTopPadding() + padding.calculateTopPadding(),
                            bottom = contentPadding.calculateBottomPadding() + padding.calculateBottomPadding()
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun ButlerContentArea(
    messages: List<ButlerMessage>,
    runningTasks: List<ButlerTask>,
    scheduledTasks: List<ButlerTask>,
    onOpenAttachment: (ButlerAttachment) -> Unit,
    onRetryMessage: (String) -> Unit,
    onStopTask: (String) -> Unit,
    onOpenTask: (String) -> Unit,
    input: String,
    onInputChange: (String) -> Unit,
    onSend: () -> Unit,
    onAttachFileClick: () -> Unit,
    onAttachImageClick: () -> Unit,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize(),
    ) {
        // Tasks header
        if (runningTasks.isNotEmpty() || scheduledTasks.isNotEmpty()) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(contentPadding)
            ) {
                if (runningTasks.isNotEmpty()) {
                    Text("Running tasks", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(runningTasks) { task ->
                            TaskChip(task = task, onClick = { onOpenTask(task.id) }, onStop = { onStopTask(task.id) })
                        }
                    }
                }
                if (scheduledTasks.isNotEmpty()) {
                    Spacer(Modifier.height(12.dp))
                    Text("Scheduled", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(8.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(scheduledTasks) { task ->
                            TaskChip(task = task, onClick = { onOpenTask(task.id) })
                        }
                    }
                }
            }
            Divider()
        }

        // Messages list
        Box(modifier = Modifier.weight(1f)) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = contentPadding,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(messages) { message ->
                    MessageBubble(
                        message = message,
                        onOpenAttachment = onOpenAttachment,
                        onRetry = { onRetryMessage(message.id) }
                    )
                }
            }
        }

        Divider()

        // Input area
        ButlerInputBar(
            input = input,
            onInputChange = onInputChange,
            onSend = onSend,
            onAttachFileClick = onAttachFileClick,
            onAttachImageClick = onAttachImageClick,
            modifier = Modifier.fillMaxWidth().padding(contentPadding)
        )
    }
}

@Composable
private fun TaskChip(task: ButlerTask, onClick: () -> Unit, onStop: (() -> Unit)? = null) {
    Surface(
        tonalElevation = 1.dp,
        shape = RoundedCornerShape(24.dp),
        modifier = Modifier
            .defaultMinSize(minHeight = 40.dp)
            .clickable { onClick() }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
        ) {
            Icon(Icons.Default.Refresh, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Column(Modifier.weight(1f)) {
                Text(text = task.title, maxLines = 1, overflow = TextOverflow.Ellipsis)
                task.subtitle?.let { Text(text = it, style = MaterialTheme.typography.labelSmall) }
            }
            if (onStop != null && task.state == ButlerTaskState.Running) {
                Spacer(Modifier.width(8.dp))
                IconButton(onClick = onStop) { Icon(Icons.Default.Stop, contentDescription = "Stop task") }
            }
        }
    }
}

@Composable
private fun ButlerConversationSidebar(
    conversations: List<ButlerConversationSummary>,
    selectedConversationId: String?,
    onSelectConversation: (String) -> Unit,
    onCreateConversation: () -> Unit,
    onDeleteConversation: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Butler", style = MaterialTheme.typography.titleLarge)
            IconButton(onClick = onCreateConversation) { Icon(Icons.Default.Add, contentDescription = "New conversation") }
        }
        Divider()
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(conversations, key = { it.id }) { convo ->
                val selected = convo.id == selectedConversationId
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    tonalElevation = if (selected) 4.dp else 0.dp,
                    color = if (selected) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surface,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelectConversation(convo.id) }
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(convo.title.take(1))
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text(convo.title, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            convo.lastMessagePreview?.let {
                                Text(it, style = MaterialTheme.typography.labelSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                        }
                        IconButton(onClick = { onDeleteConversation(convo.id) }) {
                            Icon(Icons.Default.MoreVert, contentDescription = "Conversation menu")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ConversationSelectorRow(
    conversations: List<ButlerConversationSummary>,
    selectedConversationId: String?,
    onSelectConversation: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val scroll = rememberScrollState()
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.horizontalScroll(scroll)
    ) {
        AssistChip(onClick = { onSelectConversationSelectedMenu(conversations, onSelectConversation) }, label = { Text("Conversations") }, leadingIcon = { Icon(Icons.Default.ArrowDropDown, contentDescription = null) })
        Spacer(Modifier.width(8.dp))
        conversations.forEach { convo ->
            FilterChip(
                selected = convo.id == selectedConversationId,
                onClick = { onSelectConversation(convo.id) },
                label = { Text(convo.title) }
            )
            Spacer(Modifier.width(8.dp))
        }
    }
}

// Placeholder: integrators can hook a menu/sheet picker from here
private fun onSelectConversationSelectedMenu(
    conversations: List<ButlerConversationSummary>,
    onSelect: (String) -> Unit
) {
    // No-op: clients can implement their own sheet/menu; hoisted control flow only.
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun MessageBubble(
    message: ButlerMessage,
    onOpenAttachment: (ButlerAttachment) -> Unit,
    onRetry: () -> Unit,
) {
    val isUser = message.role == ButlerMessageRole.User
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = if (isUser) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
            tonalElevation = 1.dp,
            modifier = Modifier.widthIn(max = 800.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                // Rich text content (provided as AnnotatedString)
                Text(text = message.richText ?: AnnotatedString(message.plainText ?: ""))

                // Attachments grid/row
                if (message.attachments.isNotEmpty()) {
                    Spacer(Modifier.height(8.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(message.attachments) { att ->
                            AttachmentPreview(att, onClick = { onOpenAttachment(att) })
                        }
                    }
                }

                // Status / actions row
                Spacer(Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    when (message.status) {
                        ButlerMessageStatus.Sending -> Text("Sending…", style = MaterialTheme.typography.labelSmall)
                        ButlerMessageStatus.Error -> {
                            Text("Failed", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.labelSmall)
                            Spacer(Modifier.width(8.dp))
                            TextButton(onClick = onRetry) { Text("Retry") }
                        }
                        ButlerMessageStatus.Sent -> {}
                    }
                }
            }
        }
    }
}

@Composable
private fun AttachmentPreview(att: ButlerAttachment, onClick: () -> Unit) {
    val shape = RoundedCornerShape(12.dp)
    when (att) {
        is ButlerAttachment.Image -> {
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(shape)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .clickable { onClick() }
            ) {
                AsyncImage(
                    model = att.url,
                    contentDescription = att.contentDescription,
                    modifier = Modifier.fillMaxSize(),
                )
            }
        }
        is ButlerAttachment.File -> {
            Row(
                modifier = Modifier
                    .clip(shape)
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, shape)
                    .padding(8.dp)
                    .clickable { onClick() },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Attachment, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(att.fileName, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

@Composable
private fun ButlerInputBar(
    input: String,
    onInputChange: (String) -> Unit,
    onSend: () -> Unit,
    onAttachFileClick: () -> Unit,
    onAttachImageClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        IconButton(onClick = onAttachFileClick) { Icon(Icons.Default.Attachment, contentDescription = "Attach file") }
        IconButton(onClick = onAttachImageClick) { Icon(Icons.Default.Image, contentDescription = "Attach image") }
        OutlinedTextField(
            value = input,
            onValueChange = onInputChange,
            modifier = Modifier.weight(1f),
            placeholder = { Text("Ask Butler…") },
            singleLine = false,
            maxLines = 4
        )
        Spacer(Modifier.width(8.dp))
        FilledIconButton(onClick = onSend, enabled = input.isNotBlank()) {
            Icon(Icons.Default.Send, contentDescription = "Send")
        }
    }
}

// --------------------------
// UI Models for hoisted state
// --------------------------

public data class ButlerConversationSummary(
    val id: String,
    val title: String,
    val lastMessagePreview: String? = null,
)

public data class ButlerMessage(
    val id: String,
    val role: ButlerMessageRole,
    val plainText: String? = null,
    val richText: AnnotatedString? = null,
    val attachments: List<ButlerAttachment> = emptyList(),
    val status: ButlerMessageStatus = ButlerMessageStatus.Sent,
)

public enum class ButlerMessageRole { User, Assistant }

public enum class ButlerMessageStatus { Sending, Sent, Error }

public sealed interface ButlerAttachment {
    public data class Image(val url: String, val contentDescription: String? = null): ButlerAttachment
    public data class File(val fileName: String, val sizeBytes: Long? = null, val mimeType: String? = null): ButlerAttachment
}

public data class ButlerTask(
    val id: String,
    val title: String,
    val subtitle: String? = null,
    val state: ButlerTaskState = ButlerTaskState.Scheduled
)

public enum class ButlerTaskState { Running, Scheduled, Completed, Failed }

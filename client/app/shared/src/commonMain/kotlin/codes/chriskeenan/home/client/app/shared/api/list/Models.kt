package codes.chriskeenan.home.client.app.shared.api.list

import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * List domain models to support flexible use cases (checklist, Kanban/Jira-like).
 * - Uses a stable lexicographic order key for sorting that allows reordering between items.
 * - Supports metadata, sharing, assignment, and rich text descriptions.
 */

@Serializable
public enum class ListStyle {
    @SerialName("checklist") CHECKLIST,
    @SerialName("kanban") KANBAN
}

@Serializable
public data class ListBoard(
    @SerialName("id") val id: String,
    @SerialName("title") val title: String,
    @SerialName("description") val description: String? = null,
    @SerialName("icon") val icon: String? = null,
    @SerialName("uri") val uri: String? = null,
    @SerialName("style") val style: ListStyle = ListStyle.CHECKLIST,
    @SerialName("metadata") val metadata: Map<String, String>? = null,
    // Optional columns, primarily used for KANBAN style. For CHECKLIST, may be null or empty.
    @SerialName("columns") val columns: List<ListColumn>? = null,
    @SerialName("owner_user_id") val ownerUserId: String? = null,
    @SerialName("members") val members: List<ListMember> = emptyList(),
    @SerialName("created") val created: Instant? = null,
    @SerialName("updated") val updated: Instant? = null
)

@Serializable
public data class ListColumn(
    @SerialName("id") val id: String,
    @SerialName("list_id") val listId: String,
    @SerialName("name") val name: String,
    // Jira-like lexicographic order key. Clients can compute new keys or use the move API.
    @SerialName("order_key") val orderKey: String,
    @SerialName("wip_limit") val wipLimit: Int? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public enum class MemberRole {
    @SerialName("owner") OWNER,
    @SerialName("editor") EDITOR,
    @SerialName("viewer") VIEWER
}

@Serializable
public data class ListMember(
    @SerialName("user_id") val userId: String,
    @SerialName("role") val role: MemberRole = MemberRole.EDITOR
)

@Serializable
public data class ListItem(
    @SerialName("id") val id: String,
    @SerialName("list_id") val listId: String,
    // Optional for checklist style; required/used for kanban style.
    @SerialName("column_id") val columnId: String? = null,
    @SerialName("title") val title: String,
    // Mobile-friendly rich text description (optional).
    @SerialName("description_rich") val descriptionRich: RichTextDocument? = null,
    // Checklist convenience flag. For Kanban items, this may be null.
    @SerialName("checked") val checked: Boolean? = null,
    // Lexicographic order key within the column (or within the list for checklist style).
    @SerialName("order_key") val orderKey: String,
    @SerialName("assignee_ids") val assigneeIds: List<String> = emptyList(),
    @SerialName("labels") val labels: List<String>? = null,
    @SerialName("due_at") val dueAt: Instant? = null,
    @SerialName("icon") val icon: String? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null,
    @SerialName("created") val created: Instant? = null,
    @SerialName("updated") val updated: Instant? = null
)

// ---- Rich Text ----

/**
 * Minimal, mobile-compatible rich text format with paragraphs and marks.
 * Inspired by common structures (e.g., ProseMirror/TipTap) but simplified for API.
 */
@Serializable
public data class RichTextDocument(
    @SerialName("blocks") val blocks: List<RichTextBlock>
)

@Serializable
public data class RichTextBlock(
    @SerialName("type") val type: RichTextBlockType = RichTextBlockType.PARAGRAPH,
    @SerialName("text") val text: String,
    @SerialName("marks") val marks: List<TextMark> = emptyList()
)

@Serializable
public enum class RichTextBlockType {
    @SerialName("paragraph") PARAGRAPH,
    @SerialName("heading1") HEADING1,
    @SerialName("heading2") HEADING2,
    @SerialName("blockquote") BLOCKQUOTE,
    @SerialName("code") CODE
}

@Serializable
public enum class TextMark {
    @SerialName("bold") BOLD,
    @SerialName("italic") ITALIC,
    @SerialName("underline") UNDERLINE,
    @SerialName("strike") STRIKE,
    @SerialName("code") CODE
}
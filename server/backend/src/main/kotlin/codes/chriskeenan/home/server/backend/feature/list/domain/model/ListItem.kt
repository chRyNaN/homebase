package codes.chriskeenan.home.server.backend.feature.list.domain.model

import codes.chriskeenan.home.shared.port.network.model.text.RichText
import kotlinx.datetime.Instant
import kotlinx.serialization.json.JsonElement

public data class ListItem public constructor(
    public val id: String,
    public val boardId: String,
    public val columnId: String,
    // Lexicographic order key within the column (or within the list for checklist style).
    public val orderKey: String,
    public val status: ListItemStatus,
    public val title: String,
    public val subtitle: String? = null,
    // Mobile-friendly rich text description (optional).
    public val description: RichText? = null,
    public val uri: String? = null,
    public val images: ListItemImages? = null,
    public val createdById: String? = null,
    public val assigneeIds: List<String> = emptyList(),
    public val category: String? = null,
    public val labels: List<String> = emptyList(),
    public val effortEstimate: EffortEstimate? = null,
    public val priority: ListItemPriority? = null,
    public val createdAt: Instant? = null,
    public val updatedAt: Instant? = null,
    public val dueAt: Instant? = null,
    public val expiresAt: Instant? = null,
    public val scheduledAt: Instant? = null,
    public val attachments: List<ListItemAttachment> = emptyList(),
    public val quantity: Int? = null,
    public val metadata: Map<String, JsonElement>? = null,
)
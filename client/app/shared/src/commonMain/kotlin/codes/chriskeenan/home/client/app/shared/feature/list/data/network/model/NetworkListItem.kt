package codes.chriskeenan.home.client.app.shared.feature.list.data.network.model

import codes.chriskeenan.home.client.app.shared.api.text.RichText
import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
public data class NetworkListItem public constructor(
    @SerialName("id") public val id: String,
    @SerialName("board_id") public val boardId: String,
    @SerialName("column_id") public val columnId: String,
    // Lexicographic order key within the column (or within the list for checklist style).
    @SerialName("order_key") public val orderKey: String,
    @SerialName("status") public val status: NetworkListItemStatus,
    @SerialName("title") public val title: String,
    @SerialName("subtitle") public val subtitle: String? = null,
    // Mobile-friendly rich text description (optional).
    @SerialName("description") public val description: RichText? = null,
    @SerialName("uri") public val uri: String? = null,
    @SerialName("images") public val images: NetworkListItemImages? = null,
    @SerialName("created_by") public val createdById: String? = null,
    @SerialName("assigned_to") public val assigneeIds: List<String> = emptyList(),
    @SerialName("category") public val category: String? = null,
    @SerialName("labels") public val labels: List<String> = emptyList(),
    @SerialName("effort") public val effortEstimate: NetworkEffortEstimate? = null,
    @SerialName("priority") public val priority: NetworkListItemPriority? = null,
    @SerialName("created_at") public val createdAt: Instant? = null,
    @SerialName("updated_at") public val updatedAt: Instant? = null,
    @SerialName("due_at") public val dueAt: Instant? = null,
    @SerialName("expires_at") public val expiresAt: Instant? = null,
    @SerialName("scheduled_at") public val scheduledAt: Instant? = null,
    @SerialName("attachments") public val attachments: List<NetworkListItemAttachment> = emptyList(),
    @SerialName("quantity") public val quantity: Int? = null,
    @SerialName("metadata") public val metadata: Map<String, JsonElement>? = null,
)
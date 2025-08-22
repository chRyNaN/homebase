package codes.chriskeenan.home.client.app.shared.api.list

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class CreateListRequest(
    @SerialName("title") val title: String,
    @SerialName("style") val style: ListStyle = ListStyle.CHECKLIST,
    @SerialName("description") val description: String? = null,
    @SerialName("icon") val icon: String? = null,
    @SerialName("uri") val uri: String? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public data class UpdateListRequest(
    @SerialName("title") val title: String? = null,
    @SerialName("style") val style: ListStyle? = null,
    @SerialName("description") val description: String? = null,
    @SerialName("icon") val icon: String? = null,
    @SerialName("uri") val uri: String? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public data class CreateColumnRequest(
    @SerialName("name") val name: String,
    @SerialName("order_key") val orderKey: String,
    @SerialName("wip_limit") val wipLimit: Int? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public data class UpdateColumnRequest(
    @SerialName("name") val name: String? = null,
    @SerialName("order_key") val orderKey: String? = null,
    @SerialName("wip_limit") val wipLimit: Int? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public data class CreateItemRequest(
    @SerialName("title") val title: String,
    @SerialName("column_id") val columnId: String? = null,
    @SerialName("description_rich") val descriptionRich: RichTextDocument? = null,
    @SerialName("checked") val checked: Boolean? = null,
    @SerialName("order_key") val orderKey: String,
    @SerialName("assignee_ids") val assigneeIds: List<String>? = null,
    @SerialName("labels") val labels: List<String>? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public data class UpdateItemRequest(
    @SerialName("title") val title: String? = null,
    @SerialName("column_id") val columnId: String? = null,
    @SerialName("description_rich") val descriptionRich: RichTextDocument? = null,
    @SerialName("checked") val checked: Boolean? = null,
    @SerialName("order_key") val orderKey: String? = null,
    @SerialName("assignee_ids") val assigneeIds: List<String>? = null,
    @SerialName("labels") val labels: List<String>? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public data class MoveItemRequest(
    // Position relative to other items for easier ranking operations.
    @SerialName("before_item_id") val beforeItemId: String? = null,
    @SerialName("after_item_id") val afterItemId: String? = null,
    // Optionally move to another column (for Kanban style). If null, remains in current column.
    @SerialName("new_column_id") val newColumnId: String? = null
)

@Serializable
public data class AddMemberRequest(
    @SerialName("user_id") val userId: String,
    @SerialName("role") val role: MemberRole = MemberRole.EDITOR
)

@Serializable
public data class UpdateMemberRoleRequest(
    @SerialName("role") val role: MemberRole
)
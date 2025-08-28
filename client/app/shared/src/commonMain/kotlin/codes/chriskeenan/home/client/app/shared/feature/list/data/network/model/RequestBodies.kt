package codes.chriskeenan.home.client.app.shared.feature.list.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
public data class CreateListRequest public constructor(
    @SerialName("title") public val title: String,
    @SerialName("style") public val style: NetworkListStyle = NetworkListStyle.CHECKLIST,
    @SerialName("description") public val description: String? = null,
    @SerialName("icon") public val icon: String? = null,
    @SerialName("uri") public val uri: String? = null,
    @SerialName("metadata") public val metadata: Map<String, JsonElement>? = null
)

@Serializable
public data class UpdateListRequest public constructor(
    @SerialName("title") public val title: String? = null,
    @SerialName("style") public val style: NetworkListStyle? = null,
    @SerialName("description") public val description: String? = null,
    @SerialName("icon") public val icon: String? = null,
    @SerialName("uri") public val uri: String? = null,
    @SerialName("metadata") public val metadata: Map<String, JsonElement>? = null
)

@Serializable
public data class CreateColumnRequest public constructor(
    @SerialName("name") public val name: String,
    @SerialName("order_key") public val orderKey: String,
    @SerialName("wip_limit") public val wipLimit: Int? = null,
    @SerialName("metadata") public val metadata: Map<String, JsonElement>? = null
)

@Serializable
public data class UpdateColumnRequest public constructor(
    @SerialName("name") public val name: String? = null,
    @SerialName("order_key") public val orderKey: String? = null,
    @SerialName("wip_limit") public val wipLimit: Int? = null,
    @SerialName("metadata") public val metadata: Map<String, JsonElement>? = null
)

@Serializable
public data class CreateItemRequest public constructor(
    @SerialName("title") public val title: String,
    @SerialName("column_id") public val columnId: String? = null,
    @SerialName("description_rich") public val descriptionRich: String? = null,
    @SerialName("checked") public val checked: Boolean? = null,
    @SerialName("order_key") public val orderKey: String,
    @SerialName("assignee_ids") public val assigneeIds: List<String>? = null,
    @SerialName("labels") public val labels: List<String>? = null,
    @SerialName("metadata") public val metadata: Map<String, JsonElement>? = null
)

@Serializable
public data class UpdateItemRequest public constructor(
    @SerialName("title") public val title: String? = null,
    @SerialName("column_id") public val columnId: String? = null,
    @SerialName("description_rich") public val descriptionRich: String? = null,
    @SerialName("checked") public val checked: Boolean? = null,
    @SerialName("order_key") public val orderKey: String? = null,
    @SerialName("assignee_ids") public val assigneeIds: List<String>? = null,
    @SerialName("labels") public val labels: List<String>? = null,
    @SerialName("metadata") public val metadata: Map<String, JsonElement>? = null
)

@Serializable
public data class MoveItemRequest public constructor(
    // Position relative to other items for easier ranking operations.
    @SerialName("before_item_id") public val beforeItemId: String? = null,
    @SerialName("after_item_id") public val afterItemId: String? = null,
    // Optionally move to another column (for Kanban style). If null, remains in current column.
    @SerialName("new_column_id") public val newColumnId: String? = null
)

@Serializable
public data class AddMemberRequest public constructor(
    @SerialName("user_id") public val userId: String,
    @SerialName("role") public val role: NetworkListMemberRole = NetworkListMemberRole.EDITOR
)

@Serializable
public data class UpdateMemberRoleRequest public constructor(
    @SerialName("role") public val role: NetworkListMemberRole
)
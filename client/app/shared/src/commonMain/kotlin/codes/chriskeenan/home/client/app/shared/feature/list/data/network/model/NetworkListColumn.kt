package codes.chriskeenan.home.client.app.shared.feature.list.data.network.model

import codes.chriskeenan.home.client.app.shared.api.text.RichText
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
public data class NetworkListColumn public constructor(
    @SerialName("id") public val id: String,
    @SerialName("board_id") public val boardId: String,
    @SerialName("name") public val name: String,
    @SerialName("description") public val description: RichText? = null,
    // Jira-like lexicographic order key. Clients can compute new keys or use the move API.
    @SerialName("order_key") public val orderKey: String,
    @SerialName("wip_limit") public val wipLimit: Int? = null,
    @SerialName("visibility") public val visibility: NetworkListColumnVisibility = NetworkListColumnVisibility.ALWAYS_VISIBLE,
    @SerialName("metadata") public val metadata: Map<String, JsonElement>? = null
)
package codes.chriskeenan.home.client.app.shared.feature.list.data.network.model

import codes.chriskeenan.home.client.app.shared.api.text.RichText
import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
public data class NetworkListBoard public constructor(
    @SerialName("id") public val id: String,
    @SerialName("title") public val title: String,
    @SerialName("description") public val description: RichText? = null,
    @SerialName("icon") public val icon: String? = null,
    @SerialName("style") public val style: NetworkListStyle = NetworkListStyle.CHECKLIST,
    @SerialName("columns") public val columns: List<NetworkListColumn> = emptyList(),
    @SerialName("owned_by") public val ownerUserId: String? = null,
    @SerialName("members") public val members: List<NetworkListMember> = emptyList(),
    @SerialName("created_at") public val created: Instant? = null,
    @SerialName("updated_at") public val updated: Instant? = null,
    @SerialName("metadata") public val metadata: Map<String, JsonElement>? = null,
)
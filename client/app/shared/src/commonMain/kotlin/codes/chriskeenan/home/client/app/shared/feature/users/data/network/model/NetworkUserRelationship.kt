package codes.chriskeenan.home.client.app.shared.feature.users.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkUserRelationship public constructor(
    @SerialName(value = "to_id") public val toId: String,
    @SerialName(value = "value") public val value: String,
    @SerialName(value = "details") public val details: String? = null
)
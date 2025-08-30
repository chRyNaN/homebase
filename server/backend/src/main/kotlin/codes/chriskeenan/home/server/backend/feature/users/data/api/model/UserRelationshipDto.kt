package codes.chriskeenan.home.server.backend.feature.users.data.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class UserRelationshipDto public constructor(
    @SerialName(value = "to_id") public val toId: String,
    @SerialName(value = "value") public val value: String,
    @SerialName(value = "details") public val details: String? = null
)
package codes.chriskeenan.home.server.backend.feature.list.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkListMember public constructor(
    @SerialName("user_id") public val userId: String,
    @SerialName("role") public val role: NetworkListMemberRole = NetworkListMemberRole.EDITOR
)

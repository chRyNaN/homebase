package codes.chriskeenan.home.client.app.shared.feature.users.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class NetworkUserRole {
    @SerialName("owner")
    OWNER,

    @SerialName("admin")
    ADMIN,

    @SerialName("member")
    MEMBER,

    @SerialName("viewer")
    VIEWER,

    @SerialName("guest")
    GUEST,

    @SerialName("service")
    SERVICE,
}
package codes.chriskeenan.home.server.backend.feature.users.data.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class UserRoleDto {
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
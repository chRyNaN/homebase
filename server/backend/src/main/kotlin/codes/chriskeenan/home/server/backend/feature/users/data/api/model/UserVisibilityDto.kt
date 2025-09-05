package codes.chriskeenan.home.server.backend.feature.users.data.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class UserVisibilityDto {
    @SerialName(value = "public")
    PUBLIC,

    @SerialName(value = "home")
    HOME,

    @SerialName(value = "followers")
    FOLLOWERS,

    @SerialName(value = "unlisted")
    UNLISTED,

    @SerialName(value = "private")
    PRIVATE,
}
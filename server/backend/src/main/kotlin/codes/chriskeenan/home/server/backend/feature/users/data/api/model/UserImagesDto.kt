package codes.chriskeenan.home.server.backend.feature.users.data.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class UserImagesDto public constructor(
    @SerialName(value = "avatar") public val avatarUrl: String? = null,
    @SerialName(value = "banner") public val bannerUrl: String? = null,
    @SerialName(value = "gravatar_hash") public val gravatarHash: String? = null
)
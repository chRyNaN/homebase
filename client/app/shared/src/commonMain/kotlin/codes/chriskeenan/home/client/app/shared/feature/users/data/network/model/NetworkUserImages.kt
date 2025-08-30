package codes.chriskeenan.home.client.app.shared.feature.users.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkUserImages public constructor(
    @SerialName(value = "avatar") public val avatarUrl: String? = null,
    @SerialName(value = "banner") public val bannerUrl: String? = null,
    @SerialName(value = "gravatar_hash") public val gravatarHash: String? = null
)
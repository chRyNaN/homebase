package codes.chriskeenan.home.server.backend.feature.users.data.api.model

import codes.chriskeenan.home.server.backend.core.data.text.RichText
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class UserProfileDto public constructor(
    @SerialName(value = "tagline") public val tagline: String? = null,
    @SerialName(value = "bio")  public val bio: RichText? = null,
    @SerialName(value = "links") public val links: List<UserLinkDto> = emptyList(),
    @SerialName(value = "fields") public val fields: Map<String, String> = emptyMap(),
)
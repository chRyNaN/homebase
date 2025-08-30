package codes.chriskeenan.home.client.app.shared.feature.users.data.network.model

import codes.chriskeenan.home.client.app.shared.api.text.RichText
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkUserProfile public constructor(
    @SerialName(value = "tagline") public val tagline: String? = null,
    @SerialName(value = "bio")  public val bio: RichText? = null,
    @SerialName(value = "links") public val links: List<NetworkUserLink> = emptyList(),
    @SerialName(value = "fields") public val fields: Map<String, String> = emptyMap(),
)
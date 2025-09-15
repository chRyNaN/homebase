package codes.chriskeenan.home.server.backend.feature.list.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkListItemAttachment public constructor(
    @SerialName("uri") public val uri: String,
    @SerialName("mime_type") public val mimeType: String,
    @SerialName("name") public val name: String? = null,
)
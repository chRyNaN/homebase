package codes.chriskeenan.home.client.app.shared.feature.list.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class NetworkListItemAttachment public constructor(
    @SerialName("uri") public val uri: String,
    @SerialName("mime_type") public val mimeType: String,
    @SerialName("name") public val name: String? = null,
)
package codes.chriskeenan.home.client.app.shared.api.text

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class TextUnit public constructor(
    @SerialName(value = "value") public val value: Float,
    @SerialName(value = "type") public val type: String
)
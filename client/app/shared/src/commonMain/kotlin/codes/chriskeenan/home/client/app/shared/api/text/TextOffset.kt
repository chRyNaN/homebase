package codes.chriskeenan.home.client.app.shared.api.text

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class TextOffset public constructor(
    @SerialName(value = "x") public val x: Float,
    @SerialName(value = "y") public val y: Float
)
package codes.chriskeenan.home.client.app.shared.api.text

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class TextShadow public constructor(
    @SerialName(value = "color") public val color: TextColor,
    @SerialName(value = "offset") public val offset: TextOffset,
    @SerialName(value = "blur_radius") public val blurRadius: Float
)
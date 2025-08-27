package codes.chriskeenan.home.client.app.shared.api.text

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class TextGeometricTransform public constructor(
    @SerialName(value = "scale_x") public val scaleX: Float,
    @SerialName(value = "skew_x") public val skewX: Float
)
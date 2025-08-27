package codes.chriskeenan.home.client.app.shared.api.text

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public sealed interface TextDrawStyle {

    @Serializable
    @SerialName(value = "fill")
    public data object Fill : TextDrawStyle

    @Serializable
    @SerialName(value = "stroke")
    public data class Stroke public constructor(
        @SerialName(value = "width") public val width: Float,
        @SerialName(value = "miter") public val miter: Float,
        @SerialName(value = "cap") public val cap: String,
        @SerialName(value = "join") public val join: String
    ) : TextDrawStyle
}
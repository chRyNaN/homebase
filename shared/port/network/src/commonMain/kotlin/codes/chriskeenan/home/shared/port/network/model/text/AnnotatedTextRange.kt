package codes.chriskeenan.home.shared.port.network.model.text

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class AnnotatedTextRange<T : TextAnnotation> public constructor(
    @SerialName(value = "item") public val item: T,
    @SerialName(value = "start") public val start: Int,
    @SerialName(value = "end") public val end: Int,
    @SerialName(value = "tag") public val tag: String
)
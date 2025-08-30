package codes.chriskeenan.home.server.backend.core.data.text

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
public sealed class RichText {

    public abstract val text: String
}

@Serializable
@SerialName("annotated_text")
public data class AnnotatedText public constructor(
    @SerialName(value = "text") public override val text: String,
    @SerialName(value = "annotations") public val annotations: List<AnnotatedTextRange<out TextAnnotation>> = emptyList(),
    @SerialName(value = "version") public val version: String = "v1",
) : RichText()
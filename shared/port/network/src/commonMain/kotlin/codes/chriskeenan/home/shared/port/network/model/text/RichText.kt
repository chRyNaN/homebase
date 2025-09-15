package codes.chriskeenan.home.shared.port.network.model.text

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
public sealed class RichText {

    public abstract val text: String
}

@Serializable
@SerialName(value = "annotated")
public data class AnnotatedText public constructor(
    @SerialName(value = "text") public override val text: String,
    @SerialName(value = "annotations") public val annotations: List<AnnotatedTextRange<out TextAnnotation>> = emptyList(),
    @SerialName(value = "version") public val version: String = "v1",
) : RichText()

@Serializable
@SerialName(value = "html")
public data class HtmlText public constructor(
    @SerialName(value = "text") public override val text: String,
) : RichText()

@Serializable
@SerialName(value = "commonmark")
public data class MarkdownText public constructor(
    @SerialName(value = "text") public override val text: String,
) : RichText()
package codes.chriskeenan.home.client.app.shared.api.text

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
public data class AnnotatedText public constructor(
    @SerialName(value = "text") public val text: String,
    @SerialName(value = "span_styles") public val spanStyles: List<AnnotatedTextRange<TextSpanStyle>>? = null,
    @SerialName(value = "paragraph_styles") public val paragraphStyles: List<AnnotatedTextRange<TextParagraphStyle>>? = null,
    @SerialName(value = "annotations") public val annotations: List<AnnotatedTextRange<out TextAnnotation>>? = null
)
package codes.chriskeenan.home.client.app.shared.api.text

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class TextParagraphStyle public constructor(
    @SerialName(value = "text_align") public val textAlign: String? = null,
    @SerialName(value = "text_direction") public val textDirection: String? = null,
    @SerialName(value = "line_height") public val lineHeight: TextUnit? = null,
    @SerialName(value = "text_indent") public val textIndent: TextIndent? = null,
    @SerialName(value = "line_height_style") public val lineHeightStyle: TextLineHeightStyle? = null,
    @SerialName(value = "line_break") public val lineBreak: String? = null,
    @SerialName(value = "hyphens") public val hyphens: String? = null,
    @SerialName(value = "text_motion") public val textMotion: String? = null
)
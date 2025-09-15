package codes.chriskeenan.home.shared.port.network.model.text

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public sealed interface TextAnnotation

@Serializable
@SerialName("bold")
public data object BoldAnnotation : TextAnnotation

@Serializable
@SerialName("italic")
public data object ItalicAnnotation : TextAnnotation

@Serializable
@SerialName("underline")
public data object UnderlineAnnotation : TextAnnotation

@Serializable
@SerialName("strikethrough")
public data object StrikethroughAnnotation : TextAnnotation

@Serializable
@SerialName("inline_code")
public data object InlineCodeAnnotation : TextAnnotation

@Serializable
@SerialName("link")
public data class LinkAnnotation public constructor(
    public val uri: String,
    public val title: String? = null,
) : TextAnnotation

@Serializable
@SerialName("user_mention")
public data class UserMentionAnnotation public constructor(
    public val userId: String,
    public val label: String? = null,
) : TextAnnotation

@Serializable
@SerialName("heading")
public data class HeadingAnnotation public constructor(
    public val level: HeadingLevel
) : TextAnnotation

@Serializable
@SerialName("quote_block")
public data object QuoteBlockAnnotation : TextAnnotation

@Serializable
@SerialName("code_block")
public data class CodeBlockAnnotation public constructor(
    public val language: String? = null
) : TextAnnotation

@Serializable
@SerialName("list_item")
public data class ListItemAnnotation public constructor(
    val kind: ListKind = ListKind.BULLETED,
    val depth: Int = 0 // 0..N, clamp in validator
) : TextAnnotation
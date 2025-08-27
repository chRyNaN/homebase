package codes.chriskeenan.home.client.app.shared.api.text

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public sealed interface TextAnnotation {

    public val value: String?
}

@Serializable
@SerialName(value = "string")
public data class StringAnnotation public constructor(
    override val value: String
) : TextAnnotation

@Serializable
@SerialName(value = "uri")
public data class UriAnnotation public constructor(
    override val value: String
) : TextAnnotation

@Serializable
@SerialName(value = "verbatim_tts")
public data class VerbatimTtsAnnotation public constructor(
    override val value: String
) : TextAnnotation
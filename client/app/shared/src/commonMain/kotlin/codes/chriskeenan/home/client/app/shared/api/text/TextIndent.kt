package codes.chriskeenan.home.client.app.shared.api.text

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class TextIndent public constructor(
    @SerialName(value = "first_line") public val firstLine: TextUnit,
    @SerialName(value = "rest_line") public val restLine: TextUnit
)
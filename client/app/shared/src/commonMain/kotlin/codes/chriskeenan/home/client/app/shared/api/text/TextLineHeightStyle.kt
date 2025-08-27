package codes.chriskeenan.home.client.app.shared.api.text

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class TextLineHeightStyle public constructor(
    @SerialName(value = "alignment") public val alignment: String,
    @SerialName(value = "trim") public val trim: String
)
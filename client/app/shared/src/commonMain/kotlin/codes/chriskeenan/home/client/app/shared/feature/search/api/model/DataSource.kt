package codes.chriskeenan.home.client.app.shared.feature.search.api.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Represents the source of where a search result or suggestion was originally found or came from.
 */
@Serializable
public data class DataSource public constructor(
    @SerialName(value = "uri") public val uri: String,
    @SerialName(value = "name") public val name: String? = null,
    @SerialName(value = "image") public val image: String? = null,
    @SerialName(value = "attribution") public val attribution: String? = null
)
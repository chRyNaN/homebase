package codes.chriskeenan.home.client.app.shared.feature.media.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
public data class NetworkMediaLibrary public constructor(
    @SerialName(value = "id") public val id: String,
    @SerialName(value = "name") public val name: String,
    // e.g., "movies", "tvshows", "music", etc.
    @SerialName(value = "collection_type") public val collectionType: String? = null,
    @SerialName(value = "item_count") public val itemCount: Int? = null,
    @SerialName(value = "primary_image") public val primaryImage: String? = null,
    @SerialName(value = "backdrop_image") public val backdropImage: String? = null,
    @SerialName(value = "metadata") public val metadata: Map<String, JsonElement>? = null
)
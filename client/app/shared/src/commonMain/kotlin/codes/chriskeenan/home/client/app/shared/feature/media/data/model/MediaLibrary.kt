package codes.chriskeenan.home.client.app.shared.feature.media.data.model

import kotlinx.serialization.json.JsonElement

public data class MediaLibrary public constructor(
    public val id: String,
    public val name: String,
    // e.g., "movies", "tvshows", "music", etc.
    public val collectionType: String? = null,
    public val itemCount: Int? = null,
    public val primaryImage: String? = null,
    public val backdropImage: String? = null,
    public val metadata: Map<String, JsonElement>? = null
)
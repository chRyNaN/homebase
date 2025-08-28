package codes.chriskeenan.home.client.app.shared.feature.media.data.model

import codes.chriskeenan.home.client.app.shared.feature.media.data.network.model.NetworkMediaSource
import kotlinx.datetime.Instant
import kotlinx.serialization.json.JsonElement

public data class MediaItem public constructor(
    public val id: String,
    public val name: String,
    public val type: MediaItemType = MediaItemType.UNKNOWN,
    public val overview: String? = null,
    public val parentId: String? = null,
    public val seriesId: String? = null,
    public val seasonId: String? = null,
    public val indexNumber: Int? = null,
    public val seasonNumber: Int? = null,
    public val episodeNumber: Int? = null,
    public val productionYear: Int? = null,
    public val premiereDate: Instant? = null,
    public val runTimeTicks: Long? = null,
    public val officialRating: String? = null,
    public val communityRating: Double? = null,
    public val genres: List<String> = emptyList(),
    public val tags: List<String> = emptyList(),
    public val people: List<MediaPerson> = emptyList(),
    public val images: MediaImageSet? = null,
    public val chapters: List<Chapter> = emptyList(),
    public val path: String? = null,
    public val mediaSources: List<NetworkMediaSource> = emptyList(),
    public val userData: MediaUserData? = null,
    public val metadata: Map<String, JsonElement>? = null
)
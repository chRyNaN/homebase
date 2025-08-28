package codes.chriskeenan.home.client.app.shared.feature.media.data.network.model

import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
public data class NetworkMediaItem public constructor(
    @SerialName(value = "id") public val id: String,
    @SerialName(value = "name") public val name: String,
    @SerialName(value = "type") public val type: NetworkMediaItemType = NetworkMediaItemType.UNKNOWN,
    @SerialName(value = "overview") public val overview: String? = null,
    @SerialName(value = "parent_id") public val parentId: String? = null,
    @SerialName(value = "series_id") public val seriesId: String? = null,
    @SerialName(value = "season_id") public val seasonId: String? = null,
    @SerialName(value = "index_number") public val indexNumber: Int? = null,
    @SerialName(value = "season_number") public val seasonNumber: Int? = null,
    @SerialName(value = "episode_number") public val episodeNumber: Int? = null,
    @SerialName(value = "production_year") public val productionYear: Int? = null,
    @SerialName(value = "premiere_date") public val premiereDate: Instant? = null,
    @SerialName(value = "run_time_ticks") public val runTimeTicks: Long? = null,
    @SerialName(value = "official_rating") public val officialRating: String? = null,
    @SerialName(value = "community_rating") public val communityRating: Double? = null,
    @SerialName(value = "genres") public val genres: List<String>? = null,
    @SerialName(value = "tags") public val tags: List<String>? = null,
    @SerialName(value = "people") public val people: List<NetworkMediaPerson>? = null,
    @SerialName(value = "images") public val images: NetworkMediaImageSet? = null,
    @SerialName(value = "chapters") public val chapters: List<NetworkChapter>? = null,
    @SerialName(value = "path") public val path: String? = null,
    @SerialName(value = "media_sources") public val mediaSources: List<NetworkMediaSource>? = null,
    @SerialName(value = "user_data") public val userData: NetworkMediaUserData? = null,
    @SerialName(value = "metadata") public val metadata: Map<String, JsonElement>? = null
)
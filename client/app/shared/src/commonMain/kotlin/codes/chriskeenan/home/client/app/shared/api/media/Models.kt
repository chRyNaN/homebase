package codes.chriskeenan.home.client.app.shared.api.media

import kotlinx.datetime.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Media domain models with a Jellyfin-inspired shape but simplified for the client.
 * These models are intended to be returned by a local backend that delegates to Jellyfin.
 */

@Serializable
public enum class MediaItemType {
    @SerialName("movie") MOVIE,
    @SerialName("series") SERIES,
    @SerialName("season") SEASON,
    @SerialName("episode") EPISODE,
    @SerialName("collection") COLLECTION,
    @SerialName("audio") AUDIO,
    @SerialName("music_album") MUSIC_ALBUM,
    @SerialName("music_artist") MUSIC_ARTIST,
    @SerialName("music_video") MUSIC_VIDEO,
    @SerialName("playlist") PLAYLIST,
    @SerialName("photo") PHOTO,
    @SerialName("live_tv_channel") LIVE_TV_CHANNEL,
    @SerialName("live_tv_program") LIVE_TV_PROGRAM,
    @SerialName("folder") FOLDER,
    @SerialName("unknown") UNKNOWN
}

@Serializable
public data class MediaLibrary(
    @SerialName("id") val id: String,
    @SerialName("name") val name: String,
    // e.g., "movies", "tvshows", "music", etc.
    @SerialName("collection_type") val collectionType: String? = null,
    @SerialName("item_count") val itemCount: Int? = null,
    @SerialName("primary_image") val primaryImage: String? = null,
    @SerialName("backdrop_image") val backdropImage: String? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public data class MediaPerson(
    @SerialName("id") val id: String? = null,
    @SerialName("name") val name: String,
    // e.g., "Director", "Writer", "Actor"
    @SerialName("role") val role: String? = null,
    @SerialName("type") val type: String? = null,
    @SerialName("image") val image: String? = null
)

@Serializable
public data class MediaImageSet(
    // Full URLs the client can load directly
    @SerialName("primary") val primary: String? = null,
    @SerialName("backdrop") val backdrop: String? = null,
    @SerialName("banner") val banner: String? = null,
    @SerialName("logo") val logo: String? = null,
    @SerialName("thumb") val thumb: String? = null
)

@Serializable
public data class MediaUserData(
    @SerialName("played") val played: Boolean? = null,
    @SerialName("play_count") val playCount: Int? = null,
    @SerialName("is_favorite") val isFavorite: Boolean? = null,
    @SerialName("last_played_date") val lastPlayedDate: Instant? = null,
    // Where the user left off (Jellyfin uses ticks). Use duration_ms for UI if preferred.
    @SerialName("playback_position_ticks") val playbackPositionTicks: Long? = null,
    // Optional 1-10 user rating scale (Jellyfin-style)
    @SerialName("user_rating") val userRating: Int? = null,
    @SerialName("note") val note: String? = null,
)

@Serializable
public data class Chapter(
    @SerialName("start_ticks") val startTicks: Long,
    @SerialName("end_ticks") val endTicks: Long? = null,
    @SerialName("name") val name: String? = null,
    @SerialName("image") val image: String? = null
)

@Serializable
public data class MediaItem(
    @SerialName("id") val id: String,
    @SerialName("name") val name: String,
    @SerialName("type") val type: MediaItemType = MediaItemType.UNKNOWN,
    @SerialName("overview") val overview: String? = null,
    @SerialName("parent_id") val parentId: String? = null,
    @SerialName("series_id") val seriesId: String? = null,
    @SerialName("season_id") val seasonId: String? = null,
    @SerialName("index_number") val indexNumber: Int? = null,
    @SerialName("season_number") val seasonNumber: Int? = null,
    @SerialName("episode_number") val episodeNumber: Int? = null,
    @SerialName("production_year") val productionYear: Int? = null,
    @SerialName("premiere_date") val premiereDate: Instant? = null,
    @SerialName("run_time_ticks") val runTimeTicks: Long? = null,
    @SerialName("official_rating") val officialRating: String? = null,
    @SerialName("community_rating") val communityRating: Double? = null,
    @SerialName("genres") val genres: List<String>? = null,
    @SerialName("people") val people: List<MediaPerson>? = null,
    @SerialName("images") val images: MediaImageSet? = null,
    @SerialName("chapters") val chapters: List<Chapter>? = null,
    @SerialName("path") val path: String? = null,
    @SerialName("media_sources") val mediaSources: List<MediaSource>? = null,
    @SerialName("user_data") val userData: MediaUserData? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public data class SubtitleTrack(
    // Track identifier (Jellyfin: MediaStream.Id). May be null for external URLs.
    @SerialName("id") val id: String? = null,
    @SerialName("index") val index: Int? = null,
    @SerialName("language") val language: String? = null,
    @SerialName("title") val title: String? = null,
    @SerialName("codec") val codec: String? = null,
    @SerialName("is_default") val isDefault: Boolean? = null,
    @SerialName("is_forced") val isForced: Boolean? = null,
    // If provided, client can fetch subtitles directly (e.g., VTT/SRT URL)
    @SerialName("external_url") val externalUrl: String? = null
)

@Serializable
public data class MediaSource(
    @SerialName("id") val id: String? = null,
    @SerialName("container") val container: String? = null,
    @SerialName("protocol") val protocol: String? = null,
    @SerialName("bitrate") val bitrate: Int? = null,
    @SerialName("video_codec") val videoCodec: String? = null,
    @SerialName("audio_codec") val audioCodec: String? = null,
    @SerialName("width") val width: Int? = null,
    @SerialName("height") val height: Int? = null,
    @SerialName("duration_ms") val durationMs: Long? = null,
    // Direct stream URL if available (may be signed/short-lived)
    @SerialName("stream_url") val streamUrl: String? = null,
    // Available captions/subtitles for this source
    @SerialName("subtitle_tracks") val subtitleTracks: List<SubtitleTrack>? = null
)

@Serializable
public data class PagedResponse<T>(
    @SerialName("items") val items: List<T>,
    @SerialName("start_index") val startIndex: Int = 0,
    @SerialName("limit") val limit: Int = items.size,
    @SerialName("total") val total: Int = items.size
)

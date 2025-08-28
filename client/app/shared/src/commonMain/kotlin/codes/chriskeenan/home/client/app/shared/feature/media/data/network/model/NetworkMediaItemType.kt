package codes.chriskeenan.home.client.app.shared.feature.media.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public enum class NetworkMediaItemType {
    @SerialName(value = "movie")
    MOVIE,

    @SerialName(value = "series")
    SERIES,

    @SerialName(value = "season")
    SEASON,

    @SerialName(value = "episode")
    EPISODE,

    @SerialName(value = "collection")
    COLLECTION,

    @SerialName(value = "audio")
    AUDIO,

    @SerialName(value = "music_album")
    MUSIC_ALBUM,

    @SerialName(value = "music_artist")
    MUSIC_ARTIST,

    @SerialName(value = "music_video")
    MUSIC_VIDEO,

    @SerialName(value = "playlist")
    PLAYLIST,

    @SerialName(value = "photo")
    PHOTO,

    @SerialName(value = "live_tv_channel")
    LIVE_TV_CHANNEL,

    @SerialName(value = "live_tv_program")
    LIVE_TV_PROGRAM,

    @SerialName(value = "folder")
    FOLDER,

    @SerialName(value = "unknown")
    UNKNOWN
}
package codes.chriskeenan.home.client.library.media.model

/**
 * The type of content described by the media item.
 */
public enum class MediaType {

    /**
     *  Media of undetermined type or a mix of multiple [media types][MediaType].
     */
    MEDIA_TYPE_MIXED,

    /**
     * [MediaType] for music.
     */
    MEDIA_TYPE_MUSIC,

    /**
     *  [MediaType] for an audio book chapter.
     */
    MEDIA_TYPE_AUDIO_BOOK_CHAPTER,

    /**
     * [MediaType] for a podcast episode.
     */
    MEDIA_TYPE_PODCAST_EPISODE,

    /**
     *  [MediaType] for a radio station.
     */
    MEDIA_TYPE_RADIO_STATION,

    /**
     * [MediaType] for news.
     */
    MEDIA_TYPE_NEWS,

    /**
     * [MediaType] for a video.
     */
    MEDIA_TYPE_VIDEO,

    /**
     * [MediaType] for a movie trailer.
     */
    MEDIA_TYPE_TRAILER,

    /**
     * [MediaType] for a movie.
     */
    MEDIA_TYPE_MOVIE,

    /**
     * [MediaType] for a TV show.
     */
    MEDIA_TYPE_TV_SHOW,

    /**
     * [MediaType] for a group of items (e.g., [music][.MEDIA_TYPE_MUSIC]) belonging to an
     * album.
     */
    MEDIA_TYPE_ALBUM,

    /**
     * [MediaType] for a group of items (e.g., [music][.MEDIA_TYPE_MUSIC]) from the same
     * artist.
     */
    MEDIA_TYPE_ARTIST,

    /**
     * [MediaType] for a group of items (e.g., [music][.MEDIA_TYPE_MUSIC]) of the same
     * genre.
     */
    MEDIA_TYPE_GENRE,

    /**
     * [MediaType] for a group of items (e.g., [music][.MEDIA_TYPE_MUSIC]) forming a
     * playlist.
     */
    MEDIA_TYPE_PLAYLIST,

    /**
     * [MediaType] for a group of items (e.g., [music][.MEDIA_TYPE_MUSIC]) from the same
     * year.
     */
    MEDIA_TYPE_YEAR,

    /**
     * [MediaType] for a group of items forming an audio book. Items in this group are typically
     * of type [.MEDIA_TYPE_AUDIO_BOOK_CHAPTER].
     */
    MEDIA_TYPE_AUDIO_BOOK,

    /**
     * [MediaType] for a group of items belonging to a podcast. Items in this group are
     * typically of type [.MEDIA_TYPE_PODCAST_EPISODE].
     */
    MEDIA_TYPE_PODCAST,

    /**
     * [MediaType] for a group of items that are part of a TV channel. Items in this group are
     * typically of type [.MEDIA_TYPE_TV_SHOW], [.MEDIA_TYPE_TV_SERIES] or [ ][.MEDIA_TYPE_MOVIE].
     */
    MEDIA_TYPE_TV_CHANNEL,

    /**
     * [MediaType] for a group of items that are part of a TV series. Items in this group are
     * typically of type [.MEDIA_TYPE_TV_SHOW] or [.MEDIA_TYPE_TV_SEASON].
     */
    MEDIA_TYPE_TV_SERIES,

    /**
     * [MediaType] for a group of items that are part of a TV series. Items in this group are
     * typically of type [.MEDIA_TYPE_TV_SHOW].
     */
    MEDIA_TYPE_TV_SEASON,

    /**
     * [MediaType] for a folder with mixed or undetermined content.
     */
    MEDIA_TYPE_FOLDER_MIXED,

    /**
     * [MediaType] for a folder containing [albums][.MEDIA_TYPE_ALBUM].
     */
    MEDIA_TYPE_FOLDER_ALBUMS,

    /**
     * [MediaType] for a folder containing [artists][.FIELD_ARTIST].
     */
    MEDIA_TYPE_FOLDER_ARTISTS,

    /**
     * [MediaType] for a folder containing [genres][.MEDIA_TYPE_GENRE].
     */
    MEDIA_TYPE_FOLDER_GENRES,

    /**
     * [MediaType] for a folder containing [playlists][.MEDIA_TYPE_PLAYLIST].
     */
    MEDIA_TYPE_FOLDER_PLAYLISTS,

    /**
     * [MediaType] for a folder containing [years][.MEDIA_TYPE_YEAR].
     */
    MEDIA_TYPE_FOLDER_YEARS,

    /**
     * [MediaType] for a folder containing [audio books][.MEDIA_TYPE_AUDIO_BOOK].
     */
    MEDIA_TYPE_FOLDER_AUDIO_BOOKS,

    /**
     * [MediaType] for a folder containing [podcasts][.MEDIA_TYPE_PODCAST].
     */
    MEDIA_TYPE_FOLDER_PODCASTS,

    /**
     * [MediaType] for a folder containing [TV channels][.MEDIA_TYPE_TV_CHANNEL].
     */
    MEDIA_TYPE_FOLDER_TV_CHANNELS,

    /**
     * [MediaType] for a folder containing [TV series][.MEDIA_TYPE_TV_SERIES].
     */
    MEDIA_TYPE_FOLDER_TV_SERIES,

    /**
     * [MediaType] for a folder containing [TV shows][.MEDIA_TYPE_TV_SHOW].
     */
    MEDIA_TYPE_FOLDER_TV_SHOWS,

    /**
     * [MediaType] for a folder containing [radio][.MEDIA_TYPE_RADIO_STATION].
     */
    MEDIA_TYPE_FOLDER_RADIO_STATIONS,

    /**
     * [MediaType] for a folder containing [news][.MEDIA_TYPE_NEWS].
     */
    MEDIA_TYPE_FOLDER_NEWS,

    /**
     * [MediaType] for a folder containing [videos][.MEDIA_TYPE_VIDEO].
     */
    MEDIA_TYPE_FOLDER_VIDEOS,

    /**
     * [MediaType] for a folder containing [movie trailers][.MEDIA_TYPE_TRAILER].
     */
    MEDIA_TYPE_FOLDER_TRAILERS,

    /**
     * [MediaType] for a folder containing [movies][.MEDIA_TYPE_MOVIE].
     */
    MEDIA_TYPE_FOLDER_MOVIES,
}
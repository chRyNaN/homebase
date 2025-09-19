package codes.chriskeenan.home.client.library.media.model

/**
 * Represents information about the current playback state of a [MediaPlayer].
 */
public data class Playback public constructor(
    public val source: PlaybackSource = PlaybackSource.Local,
    public val status: ContentPlaybackStatus? = null,
    public val isPlaying: Boolean = false,
    public val isLoading: Boolean = false,
    public val isBuffering: Boolean = false,
    public val error: PlaybackError? = null
)
package codes.chriskeenan.home.client.library.media.model

import kotlin.time.Duration

public data class PlaybackError public constructor(
    public val message: String? = null,
    public val cause: Throwable? = null,
    public val timestamp: Duration? = null,
    public val code: PlaybackErrorCode? = null
)
package codes.chriskeenan.home.client.library.media.model

/**
 * Represents a playlist of [Content] items.
 *
 * @property [metadata] The playlist metadata. Note that this is the [Metadata] value for the
 * playlist itself and not a particular content item's [Metadata] value.
 *
 * @property [contents] The [List] of [Content] items currently in the playlist, sorted in the
 * order that the items were added in.
 *
 * @property [currentIndex] The index of the current in the playlist, or the prospective index
 * (typically zero) if the current timeline is empty.
 *
 * @property [previousIndex] The index of the previous item in the playlist, or `-1` if
 * [hasPrevious] if `false`. This value depends on the [currentIndex], [isShuffleEnabled], and
 * [repeatMode] values.
 *
 * @property [nextIndex] The index of the previous item in the playlist, or `-1` if [hasNext] if
 * `false`. This value depends on the [currentIndex], [isShuffleEnabled], and [repeatMode] values.
 *
 * @property [hasPrevious] The [State] of whether there is a previous item in the playlist. This
 * value depends on the [currentIndex], [isShuffleEnabled], and [repeatMode] values.
 *
 * @property [hasNext] The [State] of whether there is a next item to load in the playlist. This
 * value depends on the [currentIndex], [isShuffleEnabled], and [repeatMode] values.
 *
 * @property [isShuffleEnabled] The [State] of whether shuffle mode is enabled for this playlist.
 *
 * @property [repeatMode] The [State] of the current [RepeatMode] for this playlist.
 */
public data class Playlist public constructor(
    public val metadata: Metadata? = null,
    public val contents: List<Content> = emptyList(),
    public val currentIndex: Int = 0,
    public val previousIndex: Int = -1,
    public val nextIndex: Int = -1,
    public val hasPrevious: Boolean = false,
    public val hasNext: Boolean = false,
    public val isShuffleEnabled: Boolean = false,
    public val repeatMode: RepeatMode = RepeatMode.Off
)

/**
 * Retrieves the [Content] for the current item in the playlist or `null` if there is no current
 * item.
 *
 * @see [Playlist.currentIndex]
 */
public val Playlist.currentContent: Content?
    inline get() = this.contents.getOrNull(this.currentIndex)

/**
 * Retrieves the [Content] for the previous item in the playlist or `null` if there is no current
 * item.
 *
 * @see [Playlist.previousIndex]
 */
public val Playlist.previousContent: Content?
    inline get() = this.contents.getOrNull(this.previousIndex)

/**
 * Retrieves the [Content] for the next item in the playlist or `null` if there is no current
 * item.
 *
 * @see [Playlist.nextIndex]
 */
public val Playlist.nextContent: Content?
    inline get() = this.contents.getOrNull(this.nextIndex)
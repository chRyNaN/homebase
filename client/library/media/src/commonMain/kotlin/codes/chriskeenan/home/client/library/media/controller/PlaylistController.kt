package codes.chriskeenan.home.client.library.media.controller

import codes.chriskeenan.home.client.library.media.model.Content
import codes.chriskeenan.home.client.library.media.model.Metadata
import codes.chriskeenan.home.client.library.media.model.Playlist
import codes.chriskeenan.home.client.library.media.model.RepeatMode
import kotlinx.coroutines.flow.StateFlow
import kotlin.coroutines.cancellation.CancellationException
import kotlin.time.Duration

/**
 * Represents a controller of a media playlist associated with a [MediaPlayer]. A media playlist is
 * a sequence of [Content] items that are played subsequently in a particular order (defined by
 * their index in the playlist, the [RepeatMode], and whether shuffle is enabled). The
 * [PlaylistController] provides the state of a playlist and operations to mutate that state.
 *
 * > [!Note]
 * > Implementations of this interface must guarantee concurrency-safe mutation operations.
 *
 * > [!Note]
 * > Implementations of this interface must guarantee [Stable] conformance.
 */
public interface PlaylistController : Controller,
    PlaylistQueueController {

    /**
     * The current [Playlist] [State].
     */
    public val playlist: StateFlow<Playlist>

    /**
     * Seeks to the default position of the previous content in the playlist, which may depend on
     * the current repeat mode and whether shuffle mode is enabled. Does nothing if
     * [Playlist.hasPrevious] is `false`.
     */
    public suspend fun previous()

    /**
     * Seeks to the default position of the next content in the playlist, which may depend on the
     * current repeat mode and whether shuffle mode is enabled. Does nothing if [Playlist.hasNext]
     * is `false`.
     */
    public suspend fun next()

    /**
     * Seeks to the default position of the content in the playlist at the specified [index].
     *
     * @param [index] The index of the [Content] item to seek to within the playlist.
     *
     * @param [position] The position in the [Content] item to seek to, or `null` to seek to the
     * default position of the content item. Defaults to `null`.
     */
    @Throws(IndexOutOfBoundsException::class, CancellationException::class)
    public suspend fun select(index: Int, position: Duration? = null)

    /**
     * Clears the playlist and adds the specified [Content] item.
     *
     * To replace a span of content items (possibly seamlessly) without clearing the playlist, use
     * [.replaceMediaItems].
     *
     * @param [content] The new [Content] item.
     *
     * @param [resetPosition] Whether the playback position should be reset to the default position
     * in the first Timeline Window. If `false`, playback will start from the position defined
     * by [.getCurrentMediaItemIndex] and [.getCurrentPosition].
     */
    public suspend fun set(
        content: Content,
        resetPosition: Boolean
    )

    /**
     * Clears the playlist and adds the specified [Content] item.
     *
     * To replace a span of media items (possibly seamlessly) without clearing the playlist, use
     * [.replaceMediaItems].
     *
     * @param [content] The new [Content] item.
     *
     * @param [startPosition] The position to start playback from. If `null` is passed, the default
     * position of the given [Content] is used. In any case, if `startIndex` is set to `null`, this
     * parameter is ignored and the position is not reset at all.
     */
    public suspend fun set(
        content: Content,
        startPosition: Duration? = null
    )

    /**
     * Clears the playlist and adds the specified [Content] items.
     *
     * To replace a span of content items (possibly seamlessly) without clearing the playlist, use
     * [.replaceMediaItems].
     *
     * @param [contents] The new [Content] items.
     *
     * @param [resetPosition] Whether the playback position should be reset to the default position
     * in the first Timeline Window. If `false`, playback will start from the position defined
     * by [.getCurrentMediaItemIndex] and [.getCurrentPosition].
     */
    public suspend fun setAll(
        contents: Collection<Content>,
        resetPosition: Boolean
    )

    /**
     * Clears the playlist and adds the specified [Content] items.
     *
     * To replace a span of media items (possibly seamlessly) without clearing the playlist, use
     * [.replaceMediaItems].
     *
     * @param [contents] The new [Content] items.
     *
     * @param [startIndex] The [Content] index to start playback from. If `null` is passed, the
     * current position is not reset.
     *
     * @param [startPosition] The position to start playback from. If `null` is passed, the default
     * position of the given [Content] is used. In any case, if `startIndex` is set to `null`, this
     * parameter is ignored and the position is not reset at all.
     *
     * @throws [IndexOutOfBoundsException] If the provided [startIndex] is not within the bounds of
     * the list of media items.
     */
    @Throws(IndexOutOfBoundsException::class, CancellationException::class)
    public suspend fun setAll(
        contents: Collection<Content>,
        startIndex: Int? = null,
        startPosition: Duration? = null
    )

    /**
     * Adds provided content to this playlist at the provided [index].
     *
     * @param [content] The [Content] to add to the playlist. Note that only the relevant fields
     * from the provided [Content] will be retained and a new [Content] instance may be created
     * internally.
     *
     * @param [index] The index to put the provided content within the playlist. If the [index]
     * is greater than the size of the playlist, then the content will be added to the end of the
     * playlist. Defaults to the current size value.
     *
     * @return The [Content] item that was added.
     */
    public suspend fun add(
        content: Content,
        index: Int = this.playlist.value.contents.size
    )

    /**
     * Adds provided content to this playlist at the provided [index].
     *
     * @param [contents] The [Content]s to add to the playlist. Note that only the relevant fields
     * from the provided [Content]s will be retained and new [Content] instances may be created
     * internally.
     *
     * @param [index] The index to put the provided content within the playlist. If the [index]
     * is greater than the size of the playlist, then the content will be added to the end of the
     * playlist. Defaults to the current size value.
     *
     * @return The [Content] item that was added.
     */
    public suspend fun addAll(
        contents: Collection<Content>,
        index: Int = this.playlist.value.contents.size
    )

    /**
     * Moves the content at the provided [currentIndex] to the [newIndex].
     *
     * @param [currentIndex] The index of the content item, in the playlist, that is going to be
     * moved.
     *
     * @param [newIndex] The index, in the playlist, where the content item is to now reside. If
     * the [newIndex] is greater than the size of the playlist, then the content will be moved to
     * the end of the playlist.
     *
     * @throws [IndexOutOfBoundsException] if the provided [currentIndex] is out of bounds.
     */
    @Throws(IndexOutOfBoundsException::class, CancellationException::class)
    public suspend fun move(currentIndex: Int, newIndex: Int)

    /**
     * Moves the content item range to the new index.
     *
     * @param [fromIndex] The start of the range to move. If the index is larger than the size of
     * the playlist, the request is ignored.
     *
     * @param [toIndex] The first item not to be included in the range (exclusive). If the index is
     * larger than the size of the playlist, items up to the end of the playlist are moved.
     *
     * @param [newIndex] The new index of the first media item of the range. If the new index is
     * larger than the size of the remaining playlist after removing the range, the range is moved
     * to the end of the playlist.
     */
    public suspend fun moveRange(fromIndex: Int, toIndex: Int, newIndex: Int)

    /**
     * Replaces the content item at the given index of the playlist.
     *
     * Implementations of this method may attempt to seamlessly continue playback if the currently
     * playing media item is replaced with a compatible one (e.g. same URL, only metadata has
     * changed).
     *
     * @param [index] The index at which to replace the media item. If the index is larger than the
     * size of the playlist, the request is ignored.
     *
     * @param [content] The new [Content].
     */
    public suspend fun replace(index: Int, content: Content)

    /**
     * Replaces the content items at the given range of the playlist.
     *
     * Implementations of this method may attempt to seamlessly continue playback if the currently
     * playing media item is replaced with a compatible one (e.g. same URL, only metadata has
     * changed).
     *
     * Note that it is possible to replace a range with an arbitrary number of new items, so that
     * the number of removed items defined by `fromIndex` and `toIndex` does not have to
     * match the number of added items defined by `mediaItems`. As result, it may also change
     * the index of subsequent items not touched by this operation.
     *
     * @param [fromIndex] The start of the range. If the index is larger than the size of the
     * playlist, the request is ignored.
     *
     * @param [toIndex] The first item not to be included in the range (exclusive). If the index is
     * larger than the size of the playlist, items up to the end of the playlist are replaced.
     *
     * @param [contents] The [Content] items to replace the range with.
     */
    public suspend fun replaceRange(
        fromIndex: Int,
        toIndex: Int,
        contents: Collection<Content>
    )

    /**
     * Removes the content of this playlist at the provided [index].
     *
     * @param [index] The index of the content item to remove from the playlist.
     *
     * @throws [IndexOutOfBoundsException] If the provided [index] value is out of bounds.
     *
     * @return The [Content] item that was removed.
     */
    @Throws(IndexOutOfBoundsException::class, CancellationException::class)
    public suspend fun removeAt(index: Int)

    /**
     * Removes the content of this playlist at the provided range.
     *
     * @param [fromIndex] The index at which to start removing media items.
     *
     * @param [toIndex] The index of the first item to be kept (exclusive). If the index is larger
     * than the size of the playlist, media items up to the end of the playlist are removed.
     *
     * @throws [IndexOutOfBoundsException] If the provided indices are out of bounds.
     *
     * @return The [Content] item that was removed.
     */
    @Throws(IndexOutOfBoundsException::class, CancellationException::class)
    public suspend fun removeAtRange(fromIndex: Int, toIndex: Int)

    /**
     * Removes all the content from this playlist.
     */
    public suspend fun clear()

    /**
     * Sets whether shuffling of content in the playlist is enabled. Shuffling means that the
     * content items will not play in indexed linear order, and instead will play in a random
     * order.
     *
     * @param [enabled] `true` if playlist content is shuffled, `false` otherwise.
     */
    public suspend fun shuffle(enabled: Boolean)

    /**
     * Sets the [RepeatMode] used for playback of this playlist. The [RepeatMode] indicates what
     * the action that should occur when finishing the end of the playlist. For instance, whether
     * to repeat the playlist or simply stop playback.
     *
     * @param [mode] The [RepeatMode] to use when reaching the end of the playlist.
     */
    public suspend fun repeatMode(mode: RepeatMode)

    /**
     * Sets the [Metadata] for this playlist.
     *
     * @param [value] The [Metadata] value to set for this playlist.
     */
    public suspend fun metadata(value: Metadata?)

    public companion object
}
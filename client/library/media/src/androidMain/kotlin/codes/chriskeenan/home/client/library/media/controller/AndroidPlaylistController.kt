package codes.chriskeenan.home.client.library.media.controller

import androidx.compose.ui.unit.IntSize
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import androidx.media3.common.Timeline
import androidx.media3.common.VideoSize
import codes.chriskeenan.home.client.library.media.model.Content
import codes.chriskeenan.home.client.library.media.model.Metadata
import codes.chriskeenan.home.client.library.media.model.Playlist
import codes.chriskeenan.home.client.library.media.model.RepeatMode
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds

internal class AndroidPlaylistController internal constructor(
    private val player: Player,
    private val mutex: Mutex = Mutex(locked = false),
    private val dispatcher: CoroutineDispatcher = Dispatchers.Main,
) : PlaylistController,
    Player.Listener {

    init {
        player.addListener(this)
    }

    override val playlist: StateFlow<Playlist>
        get() = mutablePlaylist

    private val mutablePlaylist = MutableStateFlow(player.toPlaylist())

    override suspend fun previous() {
        runThenUpdate {
            player.seekToPreviousMediaItem()
        }
    }

    override suspend fun next() {
        runThenUpdate {
            player.seekToNextMediaItem()
        }
    }

    override suspend fun select(index: Int, position: Duration?) {
        runThenUpdate {
            player.seekTo(index, position?.inWholeMilliseconds ?: C.TIME_UNSET)
        }
    }

    override suspend fun set(content: Content, resetPosition: Boolean) {
        runThenUpdate {
            player.setMediaItem(content.toMediaItem(), resetPosition)
        }
    }

    override suspend fun set(content: Content, startPosition: Duration?) {
        runThenUpdate {
            val milliseconds = startPosition?.inWholeMilliseconds

            if (milliseconds != null) {
                player.setMediaItem(content.toMediaItem(), milliseconds)
            } else {
                player.setMediaItem(content.toMediaItem())
            }
        }
    }

    override suspend fun setAll(contents: Collection<Content>, resetPosition: Boolean) {
        runThenUpdate {
            player.setMediaItems(contents.map { it.toMediaItem() }, resetPosition)
        }
    }

    override suspend fun setAll(
        contents: Collection<Content>,
        startIndex: Int?,
        startPosition: Duration?
    ) {
        runThenUpdate {
            player.setMediaItems(
                contents.map { it.toMediaItem() },
                startIndex ?: C.INDEX_UNSET,
                startPosition?.inWholeMilliseconds ?: C.TIME_UNSET
            )
        }
    }

    override suspend fun add(content: Content, index: Int) {
        runThenUpdate {
            player.addMediaItem(index, content.toMediaItem())
        }
    }

    override suspend fun addAll(contents: Collection<Content>, index: Int) {
        runThenUpdate {
            player.addMediaItems(index, contents.map { it.toMediaItem() })
        }
    }

    override suspend fun move(currentIndex: Int, newIndex: Int) {
        runThenUpdate {
            player.moveMediaItem(currentIndex, newIndex)
        }
    }

    override suspend fun moveRange(fromIndex: Int, toIndex: Int, newIndex: Int) {
        runThenUpdate {
            player.moveMediaItems(fromIndex, toIndex, newIndex)
        }
    }

    override suspend fun replace(index: Int, content: Content) {
        runThenUpdate {
            player.replaceMediaItem(index, content.toMediaItem())
        }
    }

    override suspend fun replaceRange(fromIndex: Int, toIndex: Int, contents: Collection<Content>) {
        runThenUpdate {
            player.replaceMediaItems(fromIndex, toIndex, contents.map { it.toMediaItem() })
        }
    }

    override suspend fun removeAt(index: Int) {
        runThenUpdate {
            player.removeMediaItem(index)
        }
    }

    override suspend fun removeAtRange(fromIndex: Int, toIndex: Int) {
        runThenUpdate {
            player.removeMediaItems(fromIndex, toIndex)
        }
    }

    override suspend fun clear() {
        runThenUpdate {
            player.clearMediaItems()
        }
    }

    override suspend fun shuffle(enabled: Boolean) {
        runThenUpdate {
            player.shuffleModeEnabled = enabled
        }
    }

    override suspend fun repeatMode(mode: RepeatMode) {
        runThenUpdate {
            player.repeatMode = mode.toAndroidRepeatMode()
        }
    }

    override suspend fun metadata(value: Metadata?) {
        runThenUpdate {
            // TODO: player.playlistMetadata = value?.toAndroidMetadata() ?: MediaMetadata.EMPTY
        }
    }

    override suspend fun enqueue(
        content: Content,
        position: Duration
    ) {
        runThenUpdate {
            player.addMediaItem(content.toMediaItem())
            // TODO: Position
        }
    }

    override suspend fun remove(contentId: Any): Boolean =
        runThenUpdate {
            var removed = false

            for (i in 0 until player.mediaItemCount) {
                val mediaItem = player.getMediaItemAt(i)

                if (mediaItem.mediaId == contentId) {
                    player.removeMediaItem(i)
                    removed = true
                    break
                }
            }

            removed
        }

    override fun onTimelineChanged(timeline: Timeline, reason: Int) {
        val updated = player.toPlaylist()

        if (updated != this.playlist.value) {
            mutablePlaylist.value = updated
        }
    }

    override fun onMediaItemTransition(mediaItem: MediaItem?, reason: Int) {
        val updated = player.toPlaylist()

        if (updated != this.playlist.value) {
            mutablePlaylist.value = updated
        }
    }

    override fun onPlaylistMetadataChanged(mediaMetadata: MediaMetadata) {
        val updated = player.toPlaylist()

        if (updated != this.playlist.value) {
            mutablePlaylist.value = updated
        }
    }

    override fun onShuffleModeEnabledChanged(shuffleModeEnabled: Boolean) {
        val updated = player.toPlaylist()

        if (updated != this.playlist.value) {
            mutablePlaylist.value = updated
        }
    }

    override fun onRepeatModeChanged(repeatMode: Int) {
        val updated = player.toPlaylist()

        if (updated != this.playlist.value) {
            mutablePlaylist.value = updated
        }
    }

    override fun onPositionDiscontinuity(
        oldPosition: Player.PositionInfo,
        newPosition: Player.PositionInfo,
        reason: Int
    ) {
        val updated = player.toPlaylist()

        if (updated != this.playlist.value) {
            mutablePlaylist.value = updated
        }
    }

    override fun onVideoSizeChanged(videoSize: VideoSize) {
        val updated = player.toPlaylist()

        if (updated != this.playlist.value) {
            mutablePlaylist.value = updated
        }
    }

    override fun close() {
        player.removeListener(this)
    }

    private fun Player.toPlaylist(): Playlist =
        Playlist(
            metadata = null, // TODO: this.playlistMetadata.toMetadata(),
            currentIndex = this.currentMediaItemIndex,
            previousIndex = this.previousMediaItemIndex,
            nextIndex = this.nextMediaItemIndex,
            hasPrevious = this.hasPreviousMediaItem(),
            hasNext = this.hasNextMediaItem(),
            isShuffleEnabled = this.shuffleModeEnabled,
            repeatMode = RepeatMode.fromAndroidRepeatMode(this.repeatMode),
            contents = this.getContentItems()
        )

    private suspend fun <R> runThenUpdate(block: suspend () -> R): R =
        mutex.withLock {
            val current = this.playlist.value

            withContext(dispatcher) {
                val result = block.invoke()

                val updated = player.toPlaylist()

                if (current != updated) {
                    mutablePlaylist.value = updated
                }

                return@withContext result
            }
        }

    private fun RepeatMode.toAndroidRepeatMode(): Int =
        when (this) {
            RepeatMode.Off -> Player.REPEAT_MODE_OFF
            RepeatMode.One -> Player.REPEAT_MODE_ONE
            RepeatMode.All -> Player.REPEAT_MODE_ALL
        }

    private fun RepeatMode.Companion.fromAndroidRepeatMode(value: Int): RepeatMode =
        when (value) {
            Player.REPEAT_MODE_OFF -> RepeatMode.Off
            Player.REPEAT_MODE_ONE -> RepeatMode.One
            Player.REPEAT_MODE_ALL -> RepeatMode.All
            else -> RepeatMode.Off
        }

    private fun MediaItem.AdsConfiguration.toAdContent(duration: Long): Content =
        Content(
            id = this.adsId,
            uri = this.adTagUri.toString(),
            metadata = null,
            duration = duration.milliseconds
        )

    private fun MediaItem.toContent(
        duration: Long? = null,
        isLive: Boolean? = null,
        isDynamic: Boolean? = null,
        isSeekable: Boolean? = null,
        videoSize: VideoSize? = null
    ): Content = Content(
        id = this.mediaId,
        tag = this.localConfiguration?.tag,
        uri = this.localConfiguration?.uri?.toString(),
        mimeType = this.localConfiguration?.mimeType,
        metadata = null, // TODO: this.mediaMetadata.toMetadata(),
        duration = duration?.milliseconds,
        isLive = isLive,
        isDynamic = isDynamic,
        isSeekable = isSeekable,
        size = videoSize?.let { IntSize(width = it.width, height = it.height) }
    )

    private fun Content.toMediaItem(): MediaItem {
        val builder = MediaItem.Builder()
            .setUri(this.uri)
            .setMimeType(this.mimeType)
            .setTag(this.tag)

        this.id?.toString()?.let { id ->
            builder.setMediaId(id)
        }

        /* TODO
        this.metadata?.toAndroidMetadata()?.let { metadata ->
            builder.setMediaMetadata(metadata)
        }*/

        return builder.build()
    }

    private fun Player.getMediaItems(): List<MediaItem> {
        val result = mutableListOf<MediaItem>()

        for (i in 0 until this.mediaItemCount) {
            result.add(this.getMediaItemAt(i))
        }

        return result
    }

    private fun Player.getContentItems(): List<Content> =
        this.getMediaItems().mapIndexed { index, mediaItem ->
            if (index == this.currentMediaItemIndex) {
                mediaItem.toContent(
                    duration = contentDuration,
                    isLive = isCurrentMediaItemLive,
                    isDynamic = isCurrentMediaItemDynamic,
                    isSeekable = isCurrentMediaItemSeekable,
                    videoSize = videoSize
                )
            } else {
                mediaItem.toContent()
            }
        }
}
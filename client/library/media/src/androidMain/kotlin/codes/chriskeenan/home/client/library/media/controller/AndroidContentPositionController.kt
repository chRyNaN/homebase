package codes.chriskeenan.home.client.library.media.controller

import androidx.media3.common.C
import androidx.media3.common.Player
import codes.chriskeenan.home.client.library.media.model.ContentPosition
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds

internal class AndroidContentPositionController internal constructor(
    private val player: Player,
    private val mutex: Mutex = Mutex(locked = false),
    private val dispatcher: CoroutineDispatcher = Dispatchers.Main,
) : ContentPositionController,
    Player.Listener {

    init {
        player.addListener(this)
    }

    override val position: StateFlow<ContentPosition?>
        get() = mutablePosition

    private val mutablePosition = MutableStateFlow<ContentPosition?>(null)

    override suspend fun seekTo(position: Duration) {
        runThenUpdate {
            player.seekTo(position.inWholeMilliseconds)
        }
    }

    override suspend fun seekToDefaultPosition() {
        runThenUpdate {
            player.seekToDefaultPosition()
        }
    }

    override suspend fun rewindBy(duration: Duration) {
        runThenUpdate {
            position.value?.current?.let { current ->
                val newPosition = (current - duration).coerceAtLeast(0.milliseconds)

                player.seekTo(newPosition.inWholeMilliseconds)
            }
        }
    }

    override suspend fun forwardBy(duration: Duration) {
        runThenUpdate {
            position.value?.current?.let { current ->
                val newPosition = (current + duration).coerceAtLeast(0.milliseconds)

                player.seekTo(newPosition.inWholeMilliseconds)
            }
        }
    }

    override fun onPositionDiscontinuity(
        oldPosition: Player.PositionInfo,
        newPosition: Player.PositionInfo,
        reason: Int
    ) {
        val updated = player.currentPosition()

        if (this.position.value != updated) {
            mutablePosition.value = updated
        }
    }

    override fun onSeekBackIncrementChanged(seekBackIncrementMs: Long) {
        val updated = player.currentPosition()

        if (this.position.value != updated) {
            mutablePosition.value = updated
        }
    }

    override fun onSeekForwardIncrementChanged(seekForwardIncrementMs: Long) {
        val updated = player.currentPosition()

        if (this.position.value != updated) {
            mutablePosition.value = updated
        }
    }

    override fun onMaxSeekToPreviousPositionChanged(maxSeekToPreviousPositionMs: Long) {
        val updated = player.currentPosition()

        if (this.position.value != updated) {
            mutablePosition.value = updated
        }
    }

    override fun onPlaybackStateChanged(playbackState: Int) {
        val updated = player.currentPosition()

        if (this.position.value != updated) {
            mutablePosition.value = updated
        }
    }

    override fun close() {
        player.removeListener(this)
    }

    private suspend fun <R> runThenUpdate(block: suspend () -> R): R =
        mutex.withLock {
            val current = this.position.value

            withContext(dispatcher) {
                val result = block.invoke()

                val updated = player.currentPosition()

                if (current != updated) {
                    mutablePosition.value = updated
                }

                return@withContext result
            }
        }

    private fun Player.currentPosition(): ContentPosition? =
        if (currentMediaItem == null) {
            null
        } else {
            ContentPosition(
                current = currentPosition.milliseconds,
                liveOffset = currentLiveOffset.takeIf { it != C.TIME_UNSET }?.milliseconds,
                buffered = bufferedPosition.milliseconds
            )
        }
}
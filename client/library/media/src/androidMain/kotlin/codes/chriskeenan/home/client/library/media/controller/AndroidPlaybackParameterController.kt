package codes.chriskeenan.home.client.library.media.controller

import androidx.media3.common.Player
import codes.chriskeenan.home.client.library.media.model.PlaybackParameters
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

internal class AndroidPlaybackParameterController internal constructor(
    private val player: Player,
    private val mutex: Mutex = Mutex(locked = false),
    private val dispatcher: CoroutineDispatcher = Dispatchers.Main,
) : PlaybackParameterController,
    Player.Listener {

    init {
        player.addListener(this)
    }

    override val playbackParameters: StateFlow<PlaybackParameters>
        get() = mutablePlaybackSpeed

    private val mutablePlaybackSpeed = MutableStateFlow(player.toPlaybackSpeed())

    override suspend fun playback(speed: Float, pitch: Float) {
        mutex.withLock {
            withContext(dispatcher) {
                player.playbackParameters =
                    androidx.media3.common.PlaybackParameters(speed, pitch)
                mutablePlaybackSpeed.value = playbackParameters.value.copy(
                    speed = speed,
                    pitch = pitch
                )
            }
        }
    }

    override fun onPlaybackParametersChanged(playbackParameters: androidx.media3.common.PlaybackParameters) {
        val updated = playbackParameters.toPlaybackParameters()

        if (updated != this.playbackParameters.value) {
            mutablePlaybackSpeed.value = updated
        }
    }

    override fun close() {
        player.removeListener(this)
    }

    private fun androidx.media3.common.PlaybackParameters.toPlaybackParameters(): PlaybackParameters =
        PlaybackParameters(
            speed = this.speed,
            pitch = this.pitch
        )

    private fun Player.toPlaybackSpeed(): PlaybackParameters =
        PlaybackParameters(
            speed = this.playbackParameters.speed,
            pitch = this.playbackParameters.pitch
        )
}
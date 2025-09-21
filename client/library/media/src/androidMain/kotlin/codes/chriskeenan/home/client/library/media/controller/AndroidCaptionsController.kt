package codes.chriskeenan.home.client.library.media.controller

import androidx.media3.common.Player
import codes.chriskeenan.home.client.library.media.model.Captions
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

internal class AndroidCaptionsController internal constructor(
    private val player: Player,
    private val mutex: Mutex = Mutex(locked = false),
    private val dispatcher: CoroutineDispatcher = Dispatchers.Main,
) : CaptionsController,
    Player.Listener {

    init {
        player.addListener(this)
    }

    override val captions: StateFlow<Captions>
        get() = mutableCaptions

    private val mutableCaptions = MutableStateFlow(player.toCaptions())

    override suspend fun captions(enabled: Boolean) {
        mutex.withLock {
            withContext(dispatcher) {
                val updatedCaptions = player.toCaptions().copy(enabled = enabled)

                mutableCaptions.value = updatedCaptions
            }
        }
    }

    override fun close() {
        player.removeListener(this)
    }

    private fun Player.toCaptions(): Captions =
        Captions() // TODO
}
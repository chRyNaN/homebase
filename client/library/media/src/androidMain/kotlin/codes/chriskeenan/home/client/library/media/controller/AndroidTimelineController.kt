package codes.chriskeenan.home.client.library.media.controller

import androidx.media3.common.Player
import codes.chriskeenan.home.client.library.media.model.TimeMarked
import codes.chriskeenan.home.client.library.media.model.Timeline
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.sync.Mutex

internal class AndroidLocalTimelineController internal constructor(
    private val player: Player,
    private val mutex: Mutex = Mutex(locked = false),
    private val dispatcher: CoroutineDispatcher = Dispatchers.Main,
) : TimelineController,
    Player.Listener {

    init {
        player.addListener(this)
    }

    override val timeline: StateFlow<Timeline>
        get() = mutableTimeline

    private val mutableTimeline = MutableStateFlow(player.toTimeline())

    override suspend fun addMarker(marker: TimeMarked) {
        TODO("Not yet implemented")
    }

    override suspend fun removeMarker(marker: TimeMarked) {
        TODO("Not yet implemented")
    }

    override suspend fun clearMarkers() {
        TODO("Not yet implemented")
    }

    override fun onTimelineChanged(timeline: androidx.media3.common.Timeline, reason: Int) {
        val updated = player.toTimeline()

        if (updated != this.timeline.value) {
            mutableTimeline.value = player.toTimeline()
        }
    }

    override fun onPositionDiscontinuity(
        oldPosition: Player.PositionInfo,
        newPosition: Player.PositionInfo,
        reason: Int
    ) {
        val updated = player.toTimeline()

        if (updated != this.timeline.value) {
            mutableTimeline.value = player.toTimeline()
        }
    }

    override fun close() {
        player.removeListener(this)
    }

    private fun Player.toTimeline(): Timeline = Timeline()
}
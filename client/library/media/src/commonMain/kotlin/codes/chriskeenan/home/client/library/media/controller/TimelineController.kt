package codes.chriskeenan.home.client.library.media.controller

import codes.chriskeenan.home.client.library.media.model.TimeMarked
import codes.chriskeenan.home.client.library.media.model.Timeline
import kotlinx.coroutines.flow.StateFlow

public interface TimelineController : Controller {

    public val timeline: StateFlow<Timeline>

    public suspend fun addMarker(marker: TimeMarked)

    public suspend fun removeMarker(marker: TimeMarked)

    public suspend fun clearMarkers()

    public companion object
}
package codes.chriskeenan.home.shared.port.telemetry.analytics

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class ScreenViewAnalyticsEvent public constructor(
    @SerialName(value = "screen_name") private val screenName: String,
    @SerialName(value = "mode") private val mode: Mode = Mode.ENTER,
) : AnalyticsEvent {

    @SerialName(value = AnalyticsEvent.Key.NAME)
    override val name: String = "Screen: $mode: $screenName"

    public enum class Mode {
        ENTER,
        EXIT
    }
}

public suspend fun AnalyticsRecorder.recordScreenView(
    screenName: String,
    mode: ScreenViewAnalyticsEvent.Mode = ScreenViewAnalyticsEvent.Mode.ENTER,
): Unit = record(
    event = ScreenViewAnalyticsEvent(
        screenName = screenName,
        mode = mode,
    ),
    serializer = ScreenViewAnalyticsEvent.serializer()
)
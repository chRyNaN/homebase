package codes.chriskeenan.home.client.app.shared.analytics

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import codes.chriskeenan.home.client.app.shared.di.LocalApplicationComponent
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.serializer

public interface AnalyticsRecorder {

    public suspend fun <Event : AnalyticsEvent> record(
        event: Event,
        serializer: KSerializer<Event>
    )

    public suspend fun <Metadata> setMetadata(
        metadata: Metadata,
        serializer: KSerializer<Metadata>
    )

    public suspend fun clearMetadata()

    public companion object
}

public suspend inline fun <reified Event : AnalyticsEvent> AnalyticsRecorder.record(
    event: Event,
) {
    this.record(
        event = event,
        serializer = serializer()
    )
}

public suspend inline fun <reified Metadata> AnalyticsRecorder.setMetadata(
    metadata: Metadata,
) {
    this.setMetadata(
        metadata = metadata,
        serializer = serializer()
    )
}

public interface AnalyticsEvent {

    public val name: String

    public object Key {

        public const val NAME: String = "name"
    }

    public companion object
}

@Serializable
public data class GenericAnalyticsEvent public constructor(
    @SerialName(value = AnalyticsEvent.Key.NAME) override val name: String
) : AnalyticsEvent

public suspend fun AnalyticsRecorder.recordEvent(name: String): Unit =
    record(
        event = GenericAnalyticsEvent(name),
        serializer = GenericAnalyticsEvent.serializer()
    )

@Composable
public fun rememberAnalyticsRecorder(): AnalyticsRecorder {
    val applicationComponent = LocalApplicationComponent.current

    return remember(applicationComponent) {
        applicationComponent.analyticsRecorder
    }
}
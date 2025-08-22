package codes.chriskeenan.home.client.app.shared.analytics

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import codes.chriskeenan.home.client.app.shared.di.LocalApplicationComponent
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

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
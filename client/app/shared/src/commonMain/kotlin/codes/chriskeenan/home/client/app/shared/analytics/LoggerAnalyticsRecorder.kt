package codes.chriskeenan.home.client.app.shared.analytics

import codes.chriskeenan.home.client.app.shared.util.Logger
import codes.chriskeenan.home.client.app.shared.util.info
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.Json
import me.tatarka.inject.annotations.Inject

public class LoggerAnalyticsRecorder @Inject public constructor(
    private val logger: Logger,
    private val json: Json
) : AnalyticsRecorder {

    private var metadata: String? = null

    override suspend fun <Event : AnalyticsEvent> record(
        event: Event,
        serializer: KSerializer<Event>
    ) {
        val message = json.encodeToString(serializer, event)
        logger.info(message)
    }

    override suspend fun <Metadata> setMetadata(
        metadata: Metadata,
        serializer: KSerializer<Metadata>
    ) {
        this.metadata = json.encodeToString(serializer, metadata)
    }

    override suspend fun clearMetadata() {
        metadata = null
    }
}
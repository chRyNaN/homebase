package codes.chriskeenan.home.shared.port.telemetry.analytics

import codes.chriskeenan.home.shared.port.telemetry.Logger
import codes.chriskeenan.home.shared.port.telemetry.info
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.Json

public class LoggerAnalyticsRecorder public constructor(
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
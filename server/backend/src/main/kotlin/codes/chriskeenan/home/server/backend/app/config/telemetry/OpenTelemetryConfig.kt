package codes.chriskeenan.home.server.backend.app.config.telemetry

public data class OpenTelemetryConfig public constructor(
    // If null, will use OTel autoconfigure via env vars (recommended):
    // OTEL_SERVICE_NAME, OTEL_EXPORTER_OTLP_ENDPOINT, OTEL_TRACES_SAMPLER, etc.
    public val otlpEndpoint: String? = null,
    // 0.0 to 1.0; used when not relying solely on env vars
    public val traceSampleRatio: Double? = null,
    // Optional: enable OTel metrics in addition to traces
    public val metricsEnabled: Boolean = false
)
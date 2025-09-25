package codes.chriskeenan.home.server.backend.app.config.telemetry

public data class TelemetryConfig public constructor(
    public val micrometer: MicrometerConfig? = null,
    public val openTelemetry: OpenTelemetryConfig? = null,
)
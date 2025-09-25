package codes.chriskeenan.home.server.backend.app.config.telemetry

public data class MicrometerConfig public constructor(
    // Prometheus scraping: expose /metrics endpoint
    public val exposePrometheusEndpoint: Boolean = true,
    public val prometheusPath: String = "/metrics",
    // Extra metrics you may want:
    public val jvmMetrics: Boolean = true, // memory, GC, threads
    public val systemMetrics: Boolean = true, // CPU, load
)
package codes.chriskeenan.home.client.app.shared.feature.smarthome.data.model

public data class SmartHomeZone public constructor(
    public val id: String,
    public val name: String,
    public val latitude: Double,
    public val longitude: Double,
    public val radiusMeters: Double = 100.0,
    public val passive: Boolean = false,
    public val icon: String? = null,
    public val color: String? = null,
    public val metadata: Map<String, String>? = null
)
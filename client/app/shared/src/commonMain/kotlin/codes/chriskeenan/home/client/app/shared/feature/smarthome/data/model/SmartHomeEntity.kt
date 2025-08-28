package codes.chriskeenan.home.client.app.shared.feature.smarthome.data.model

import kotlinx.serialization.json.JsonElement

public data class SmartHomeEntity public constructor(
    public val id: String,
    public val deviceId: String,
    public val areaId: String? = null, // optional override
    public val domain: String,
    public val deviceClass: String? = null,
    public val unitOfMeasurement: String? = null,
    public val stateClass: String? = null,
    public val supportedFeatures: Int? = null,
    public val icon: String? = null,
    public val category: String? = null,
    public val hidden: Boolean? = null,
    public val disabled: Boolean? = null,
    public val metadata: Map<String, JsonElement>? = null
)
package codes.chriskeenan.home.client.app.shared.feature.smarthome.data.model

import kotlinx.serialization.json.JsonElement

public data class SmartHomeDevice public constructor(
    public val id: String,
    public val name: String,
    public val areaId: String? = null,
    public val manufacturer: String? = null,
    public val model: String? = null,
    public val integrationId: String? = null,
    public val viaDeviceId: String? = null,
    public val identifiers: List<String>? = null,
    public val connections: List<String>? = null,
    public val metadata: Map<String, JsonElement>? = null
)
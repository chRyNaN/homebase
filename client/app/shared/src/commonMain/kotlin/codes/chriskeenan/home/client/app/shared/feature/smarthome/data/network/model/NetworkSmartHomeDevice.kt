package codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
public data class NetworkSmartHomeDevice public constructor(
    @SerialName(value = "id") public val id: String,
    @SerialName(value = "name") public val name: String,
    @SerialName(value = "area_id") public val areaId: String? = null,
    @SerialName(value = "manufacturer") public val manufacturer: String? = null,
    @SerialName(value = "model") public val model: String? = null,
    @SerialName(value = "integration_id") public val integrationId: String? = null,
    @SerialName(value = "via_device_id") public val viaDeviceId: String? = null,
    @SerialName(value = "identifiers") public val identifiers: List<String>? = null,
    @SerialName(value = "connections") public val connections: List<String>? = null,
    @SerialName(value = "metadata") public val metadata: Map<String, JsonElement>? = null
)
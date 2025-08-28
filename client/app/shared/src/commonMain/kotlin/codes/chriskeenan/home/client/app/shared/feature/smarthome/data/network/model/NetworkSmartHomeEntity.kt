package codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
public data class NetworkSmartHomeEntity public constructor(
    @SerialName(value = "id") public val id: String,
    @SerialName(value = "device_id") public val deviceId: String,
    @SerialName(value = "area_id") public val areaId: String? = null, // optional override
    @SerialName(value = "domain") public val domain: String,
    @SerialName(value = "device_class") public val deviceClass: String? = null,
    @SerialName(value = "unit_of_measurement") public val unitOfMeasurement: String? = null,
    @SerialName(value = "state_class") public val stateClass: String? = null,
    @SerialName(value = "supported_features") public val supportedFeatures: Int? = null,
    @SerialName(value = "icon") public val icon: String? = null,
    @SerialName(value = "category") public val category: String? = null,
    @SerialName(value = "hidden") public val hidden: Boolean? = null,
    @SerialName(value = "disabled") public val disabled: Boolean? = null,
    @SerialName(value = "metadata") public val metadata: Map<String, JsonElement>? = null
)
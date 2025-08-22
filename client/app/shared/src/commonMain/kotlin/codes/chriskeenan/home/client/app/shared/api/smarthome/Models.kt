package codes.chriskeenan.home.client.app.shared.api.smarthome

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// Level (generic “Floor”)
@Serializable
public data class Level(
    @SerialName("id") val id: String,
    @SerialName("name") val name: String,
    @SerialName("sort") val sort: Int? = null,
    @SerialName("icon") val icon: String? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

// Area
@Serializable
public data class Area(
    @SerialName("id") val id: String,
    @SerialName("name") val name: String,
    @SerialName("level_id") val levelId: String? = null,
    @SerialName("icon") val icon: String? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

// Device
@Serializable
public data class Device(
    @SerialName("id") val id: String,
    @SerialName("name") val name: String,
    @SerialName("area_id") val areaId: String? = null,
    @SerialName("manufacturer") val manufacturer: String? = null,
    @SerialName("model") val model: String? = null,
    @SerialName("integration_id") val integrationId: String? = null,
    @SerialName("via_device_id") val viaDeviceId: String? = null,
    @SerialName("identifiers") val identifiers: List<String>? = null,
    @SerialName("connections") val connections: List<String>? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

// Entity (single-area override recommended)
@Serializable
public data class Entity(
    @SerialName("id") val id: String,
    @SerialName("device_id") val deviceId: String,
    @SerialName("area_id") val areaId: String? = null, // optional override
    @SerialName("domain") val domain: String,
    @SerialName("device_class") val deviceClass: String? = null,
    @SerialName("unit_of_measurement") val unitOfMeasurement: String? = null,
    @SerialName("state_class") val stateClass: String? = null,
    @SerialName("supported_features") val supportedFeatures: Int? = null,
    @SerialName("icon") val icon: String? = null,
    @SerialName("category") val category: String? = null,
    @SerialName("hidden") val hidden: Boolean? = null,
    @SerialName("disabled") val disabled: Boolean? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

// Zone (geofence)
@Serializable
public data class Zone(
    @SerialName("id") val id: String,
    @SerialName("name") val name: String,
    @SerialName("latitude") val latitude: Double,
    @SerialName("longitude") val longitude: Double,
    @SerialName("radius_m") val radiusMeters: Double = 100.0,
    @SerialName("passive") val passive: Boolean = false,
    @SerialName("icon") val icon: String? = null,
    @SerialName("color") val color: String? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)
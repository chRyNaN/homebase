package codes.chriskeenan.home.client.app.shared.api.smarthome

import codes.chriskeenan.home.client.app.shared.api.location.Address
import codes.chriskeenan.home.client.app.shared.api.units.HomeUnits
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class CreateLevelRequest(
    @SerialName("name") val name: String,
    @SerialName("sort") val sort: Int? = null,
    @SerialName("icon") val icon: String? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public data class UpdateLevelRequest(
    @SerialName("name") val name: String? = null,
    @SerialName("sort") val sort: Int? = null,
    @SerialName("icon") val icon: String? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public data class CreateAreaRequest(
    @SerialName("name") val name: String,
    @SerialName("level_id") val levelId: String? = null,
    @SerialName("icon") val icon: String? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public data class UpdateAreaRequest(
    @SerialName("name") val name: String? = null,
    @SerialName("level_id") val levelId: String? = null,
    @SerialName("icon") val icon: String? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public data class UpdateDeviceRequest(
    @SerialName("area_id") val areaId: String? = null,
    @SerialName("name") val name: String? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public data class UpdateEntityRequest(
    @SerialName("area_id") val areaId: String? = null,
    @SerialName("name") val name: String? = null,
    @SerialName("icon") val icon: String? = null,
    @SerialName("hidden") val hidden: Boolean? = null,
    @SerialName("disabled") val disabled: Boolean? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public data class CreateZoneRequest(
    @SerialName("name") val name: String,
    @SerialName("latitude") val latitude: Double,
    @SerialName("longitude") val longitude: Double,
    @SerialName("radius_m") val radiusMeters: Double = 100.0,
    @SerialName("passive") val passive: Boolean = false,
    @SerialName("icon") val icon: String? = null,
    @SerialName("color") val color: String? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public data class UpdateZoneRequest(
    @SerialName("name") val name: String? = null,
    @SerialName("latitude") val latitude: Double? = null,
    @SerialName("longitude") val longitude: Double? = null,
    @SerialName("radius_m") val radiusMeters: Double? = null,
    @SerialName("passive") val passive: Boolean? = null,
    @SerialName("icon") val icon: String? = null,
    @SerialName("color") val color: String? = null,
    @SerialName("metadata") val metadata: Map<String, String>? = null
)

@Serializable
public data class UpdateHomeRequest(
    @SerialName("domain") val domain: String? = null,
    @SerialName("name") val name: String? = null,
    @SerialName("description") val description: String? = null,
    @SerialName("address") val address: Address? = null,
    @SerialName("timezone") val timezone: String? = null,
    @SerialName("locale") val locale: String? = null,
    @SerialName("latitude") val latitude: Double? = null,
    @SerialName("longitude") val longitude: Double? = null,
    @SerialName("units") val units: HomeUnits? = null
)
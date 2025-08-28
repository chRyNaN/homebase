package codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.service

import codes.chriskeenan.home.client.app.shared.core.data.network.annotation.AuthRequired
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeArea
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.CreateAreaRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.CreateLevelRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.CreateZoneRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeDevice
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeEntity
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeLevel
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.UpdateAreaRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.UpdateDeviceRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.UpdateEntityRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.UpdateLevelRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.UpdateZoneRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeZone
import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.DELETE
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.PATCH
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.Path
import de.jensklingenberg.ktorfit.http.Query

public interface SmartHomeNetworkService {

    @AuthRequired
    @GET("smarthome/levels")
    public suspend fun listLevels(): List<NetworkSmartHomeLevel>

    @AuthRequired
    @POST("smarthome/levels")
    public suspend fun createLevel(@Body body: CreateLevelRequest): NetworkSmartHomeLevel

    @AuthRequired
    @GET("smarthome/levels/{level_id}")
    public suspend fun getLevel(@Path("level_id") levelId: String): NetworkSmartHomeLevel

    @AuthRequired
    @PATCH("smarthome/levels/{level_id}")
    public suspend fun updateLevel(
        @Path("level_id") levelId: String,
        @Body body: UpdateLevelRequest
    ): NetworkSmartHomeLevel

    @AuthRequired
    @DELETE("smarthome/levels/{level_id}")
    public suspend fun deleteLevel(@Path("level_id") levelId: String)

    @AuthRequired
    @GET("smarthome/areas")
    public suspend fun listAreas(@Query("level_id") levelId: String? = null): List<NetworkSmartHomeArea>

    @AuthRequired
    @POST("smarthome/areas")
    public suspend fun createArea(@Body body: CreateAreaRequest): NetworkSmartHomeArea

    @AuthRequired
    @GET("smarthome/areas/{area_id}")
    public suspend fun getArea(@Path("area_id") areaId: String): NetworkSmartHomeArea

    @AuthRequired
    @PATCH("smarthome/areas/{area_id}")
    public suspend fun updateArea(
        @Path("area_id") areaId: String,
        @Body body: UpdateAreaRequest
    ): NetworkSmartHomeArea

    @AuthRequired
    @DELETE("smarthome/areas/{area_id}")
    public suspend fun deleteArea(@Path("area_id") areaId: String)

    @AuthRequired
    @GET("smarthome/devices")
    public suspend fun listDevices(@Query("area_id") areaId: String? = null): List<NetworkSmartHomeDevice>

    @AuthRequired
    @GET("smarthome/devices/{device_id}")
    public suspend fun getDevice(@Path("device_id") deviceId: String): NetworkSmartHomeDevice

    @AuthRequired
    @PATCH("smarthome/devices/{device_id}")
    public suspend fun updateDevice(
        @Path("device_id") deviceId: String,
        @Body body: UpdateDeviceRequest
    ): NetworkSmartHomeDevice

    @AuthRequired
    @GET("smarthome/entities")
    public suspend fun listEntities(
        @Query("device_id") deviceId: String? = null,
        @Query("area_id") areaId: String? = null
    ): List<NetworkSmartHomeEntity>

    @AuthRequired
    @GET("smarthome/entities/{entity_id}")
    public suspend fun getEntity(@Path("entity_id") entityId: String): NetworkSmartHomeEntity

    @AuthRequired
    @PATCH("smarthome/entities/{entity_id}")
    public suspend fun updateEntity(
        @Path("entity_id") entityId: String,
        @Body body: UpdateEntityRequest
    ): NetworkSmartHomeEntity

    @AuthRequired
    @GET("smarthome/zones")
    public suspend fun listZones(): List<NetworkSmartHomeZone>

    @AuthRequired
    @POST("smarthome/zones")
    public suspend fun createZone(@Body body: CreateZoneRequest): NetworkSmartHomeZone

    @AuthRequired
    @GET("smarthome/zones/{zone_id}")
    public suspend fun getZone(@Path("zone_id") zoneId: String): NetworkSmartHomeZone

    @AuthRequired
    @PATCH("smarthome/zones/{zone_id}")
    public suspend fun updateZone(
        @Path("zone_id") zoneId: String,
        @Body body: UpdateZoneRequest
    ): NetworkSmartHomeZone

    @AuthRequired
    @DELETE("smarthome/zones/{zone_id}")
    public suspend fun deleteZone(@Path("zone_id") zoneId: String)
}
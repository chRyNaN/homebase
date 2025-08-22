package codes.chriskeenan.home.client.app.shared.api.smarthome

import de.jensklingenberg.ktorfit.http.Body
import de.jensklingenberg.ktorfit.http.DELETE
import de.jensklingenberg.ktorfit.http.GET
import de.jensklingenberg.ktorfit.http.PATCH
import de.jensklingenberg.ktorfit.http.POST
import de.jensklingenberg.ktorfit.http.Path
import de.jensklingenberg.ktorfit.http.Query

public interface HomeApi {
    @GET("home")
    public suspend fun getHome(): Home

    @PATCH("home")
    public suspend fun updateHome(@Body body: UpdateHomeRequest): Home
}

public interface LevelsApi {
    @GET("levels")
    public suspend fun listLevels(): List<Level>

    @POST("levels")
    public suspend fun createLevel(@Body body: CreateLevelRequest): Level

    @GET("levels/{level_id}")
    public suspend fun getLevel(@Path("level_id") levelId: String): Level

    @PATCH("levels/{level_id}")
    public suspend fun updateLevel(
        @Path("level_id") levelId: String,
        @Body body: UpdateLevelRequest
    ): Level

    @DELETE("levels/{level_id}")
    public suspend fun deleteLevel(@Path("level_id") levelId: String)
}

public interface AreasApi {
    @GET("areas")
    public suspend fun listAreas(@Query("level_id") levelId: String? = null): List<Area>

    @POST("areas")
    public suspend fun createArea(@Body body: CreateAreaRequest): Area

    @GET("areas/{area_id}")
    public suspend fun getArea(@Path("area_id") areaId: String): Area

    @PATCH("areas/{area_id}")
    public suspend fun updateArea(
        @Path("area_id") areaId: String,
        @Body body: UpdateAreaRequest
    ): Area

    @DELETE("areas/{area_id}")
    public suspend fun deleteArea(@Path("area_id") areaId: String)
}

public interface DevicesApi {
    @GET("devices")
    public suspend fun listDevices(@Query("area_id") areaId: String? = null): List<Device>

    @GET("devices/{device_id}")
    public suspend fun getDevice(@Path("device_id") deviceId: String): Device

    @PATCH("devices/{device_id}")
    public suspend fun updateDevice(
        @Path("device_id") deviceId: String,
        @Body body: UpdateDeviceRequest
    ): Device
}

public interface EntitiesApi {
    @GET("entities")
    public suspend fun listEntities(
        @Query("device_id") deviceId: String? = null,
        @Query("area_id") areaId: String? = null
    ): List<Entity>

    @GET("entities/{entity_id}")
    public suspend fun getEntity(@Path("entity_id") entityId: String): Entity

    @PATCH("entities/{entity_id}")
    public suspend fun updateEntity(
        @Path("entity_id") entityId: String,
        @Body body: UpdateEntityRequest
    ): Entity
}

public interface ZonesApi {
    @GET("zones")
    public suspend fun listZones(): List<Zone>

    @POST("zones")
    public suspend fun createZone(@Body body: CreateZoneRequest): Zone

    @GET("zones/{zone_id}")
    public suspend fun getZone(@Path("zone_id") zoneId: String): Zone

    @PATCH("zones/{zone_id}")
    public suspend fun updateZone(
        @Path("zone_id") zoneId: String,
        @Body body: UpdateZoneRequest
    ): Zone

    @DELETE("zones/{zone_id}")
    public suspend fun deleteZone(@Path("zone_id") zoneId: String)
}
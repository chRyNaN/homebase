package codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.service

import codes.chriskeenan.home.client.app.shared.core.data.network.annotation.AuthRequired
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeArea
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.CreateAreaRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.CreateAutomationFromBlueprintRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.CreateAutomationRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.CreateLevelRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.CreateScriptRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.CreateZoneRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkAutomation
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkAutomationBlueprintDetails
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkAutomationBlueprintSummary
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkScript
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeDevice
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeEntity
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeLevel
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.UpdateAreaRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.UpdateDeviceRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.UpdateEntityRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.UpdateLevelRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.UpdateZoneRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeZone
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.SimulateAutomationRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.SimulateAutomationResult
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.UpdateAutomationRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.UpdateScriptRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.ValidateAutomationRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.ValidateAutomationResult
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

    // ---- Automations ----

    @AuthRequired
    @GET("smarthome/automations")
    public suspend fun listAutomations(
        @Query("enabled") enabled: Boolean? = null,
        @Query("area_id") areaId: String? = null,
        @Query("level_id") levelId: String? = null,
        @Query("zone_id") zoneId: String? = null,
        @Query("tag") tag: String? = null,
        @Query("search") search: String? = null,
        @Query("page") page: Int? = null,
        @Query("page_size") pageSize: Int? = null
    ): List<NetworkAutomation>

    @AuthRequired
    @POST("smarthome/automations")
    public suspend fun createAutomation(@Body body: CreateAutomationRequest): NetworkAutomation

    @AuthRequired
    @GET("smarthome/automations/{automation_id}")
    public suspend fun getAutomation(@Path("automation_id") automationId: String): NetworkAutomation

    @AuthRequired
    @PATCH("smarthome/automations/{automation_id}")
    public suspend fun updateAutomation(
        @Path("automation_id") automationId: String,
        @Body body: UpdateAutomationRequest
    ): NetworkAutomation

    @AuthRequired
    @DELETE("smarthome/automations/{automation_id}")
    public suspend fun deleteAutomation(@Path("automation_id") automationId: String)

    @AuthRequired
    @POST("smarthome/automations/{automation_id}:action=enable")
    public suspend fun enableAutomation(@Path("automation_id") automationId: String)

    @AuthRequired
    @POST("smarthome/automations/{automation_id}:action=disable")
    public suspend fun disableAutomation(@Path("automation_id") automationId: String)

    @AuthRequired
    @POST("smarthome/automations/{automation_id}:action=trigger")
    public suspend fun triggerAutomation(@Path("automation_id") automationId: String)

    @AuthRequired
    @POST("smarthome/automations:validate")
    public suspend fun validateAutomation(@Body body: ValidateAutomationRequest): ValidateAutomationResult

    @AuthRequired
    @POST("smarthome/automations/{automation_id}:simulate")
    public suspend fun simulateAutomation(
        @Path("automation_id") automationId: String,
        @Body body: SimulateAutomationRequest
    ): SimulateAutomationResult

    @AuthRequired
    @POST("smarthome/automations:fromBlueprint")
    public suspend fun createAutomationFromBlueprint(
        @Body body: CreateAutomationFromBlueprintRequest
    ): NetworkAutomation

    // ---- Blueprints ----

    @AuthRequired
    @GET("smarthome/blueprints/automation")
    public suspend fun listAutomationBlueprints(): List<NetworkAutomationBlueprintSummary>

    @AuthRequired
    @GET("smarthome/blueprints/automation/{namespace}/{name}")
    public suspend fun getAutomationBlueprint(
        @Path("namespace") namespace: String,
        @Path("name") name: String
    ): NetworkAutomationBlueprintDetails

    // ---- Scripts ----

    @AuthRequired
    @GET("smarthome/scripts")
    public suspend fun listScripts(): List<NetworkScript>

    @AuthRequired
    @POST("smarthome/scripts")
    public suspend fun createScript(@Body body: CreateScriptRequest): NetworkScript

    @AuthRequired
    @GET("smarthome/scripts/{script_id}")
    public suspend fun getScript(@Path("script_id") scriptId: String): NetworkScript

    @AuthRequired
    @PATCH("smarthome/scripts/{script_id}")
    public suspend fun updateScript(
        @Path("script_id") scriptId: String,
        @Body body: UpdateScriptRequest
    ): NetworkScript

    @AuthRequired
    @DELETE("smarthome/scripts/{script_id}")
    public suspend fun deleteScript(@Path("script_id") scriptId: String)

    @AuthRequired
    @POST("smarthome/scripts/{script_id}:action=run")
    public suspend fun runScript(@Path("script_id") scriptId: String)

}
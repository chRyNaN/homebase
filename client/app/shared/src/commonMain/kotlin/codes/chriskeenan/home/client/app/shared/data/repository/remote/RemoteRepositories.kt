package codes.chriskeenan.home.client.app.shared.data.repository.remote

import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeArea
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.service.AreasApi
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeDevice
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.service.DevicesApi
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.service.EntitiesApi
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeEntity
import codes.chriskeenan.home.client.app.shared.api.smarthome.Home
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.service.SmartHomeNetworkService
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeLevel
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.service.LevelsApi
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.UpdateAreaRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.UpdateDeviceRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.UpdateEntityRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.UpdateHomeRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.UpdateLevelRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.UpdateZoneRequest
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeZone
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.service.ZonesApi
import codes.chriskeenan.home.client.app.shared.data.repository.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

public class RemoteHomeRepository(private val api: SmartHomeNetworkService) : HomeRepository {
    private val state = MutableStateFlow<Home?>(null)
    override fun observe(): Flow<Home?> = state.asStateFlow()
    override suspend fun get(): Home? = api.getHome().also { state.value = it }
    override suspend fun upsert(home: Home) {
        // Only updates are supported remotely
        state.value = api.updateHome(
            UpdateHomeRequest(
                domain = home.domain,
                name = home.name,
                description = home.description,
                address = home.location?.address,
                timezone = home.location?.timezone?.id,
                locale = home.location?.locale?.value,
                latitude = home.location?.latitude,
                longitude = home.location?.longitude,
                units = home.units
            )
        )
    }
}

public class RemoteLevelRepository(private val api: LevelsApi) : LevelRepository {
    private val all = MutableStateFlow<List<NetworkSmartHomeLevel>>(emptyList())
    override fun observeAll(): Flow<List<NetworkSmartHomeLevel>> = all.asStateFlow()
    override fun observeById(id: String): Flow<NetworkSmartHomeLevel?> = MutableStateFlow(null).asStateFlow()
    override suspend fun list(): List<NetworkSmartHomeLevel> = api.listLevels().also { all.value = it }
    override suspend fun get(id: String): NetworkSmartHomeLevel? = api.getLevel(id)
    override suspend fun upsert(item: NetworkSmartHomeLevel) {
        val updated = api.updateLevel(item.id,
            UpdateLevelRequest(name = item.name, sort = item.sort, icon = item.icon, metadata = item.metadata)
        )
        all.value = all.value.filterNot { it.id == updated.id } + updated
    }
    override suspend fun delete(id: String) {
        api.deleteLevel(id)
        all.value = all.value.filterNot { it.id == id }
    }
}

public class RemoteAreaRepository(private val api: AreasApi) : AreaRepository {
    private val all = MutableStateFlow<List<NetworkSmartHomeArea>>(emptyList())
    override fun observeAll(levelId: String?): Flow<List<NetworkSmartHomeArea>> = all.asStateFlow()
    override fun observeById(id: String): Flow<NetworkSmartHomeArea?> = MutableStateFlow(null).asStateFlow()
    override suspend fun list(levelId: String?): List<NetworkSmartHomeArea> = api.listAreas(levelId).also { all.value = it }
    override suspend fun get(id: String): NetworkSmartHomeArea? = api.getArea(id)
    override suspend fun upsert(item: NetworkSmartHomeArea) {
        val updated = api.updateArea(item.id,
            UpdateAreaRequest(name = item.name, levelId = item.levelId, icon = item.icon, metadata = item.metadata)
        )
        all.value = all.value.filterNot { it.id == updated.id } + updated
    }
    override suspend fun delete(id: String) {
        api.deleteArea(id)
        all.value = all.value.filterNot { it.id == id }
    }
}

public class RemoteDeviceRepository(private val api: DevicesApi) : DeviceRepository {
    private val all = MutableStateFlow<List<NetworkSmartHomeDevice>>(emptyList())
    override fun observeAll(areaId: String?): Flow<List<NetworkSmartHomeDevice>> = all.asStateFlow()
    override fun observeById(id: String): Flow<NetworkSmartHomeDevice?> = MutableStateFlow(null).asStateFlow()
    override suspend fun list(areaId: String?): List<NetworkSmartHomeDevice> = api.listDevices(areaId).also { all.value = it }
    override suspend fun get(id: String): NetworkSmartHomeDevice? = api.getDevice(id)
    override suspend fun upsert(item: NetworkSmartHomeDevice) {
        val updated = api.updateDevice(item.id,
            UpdateDeviceRequest(areaId = item.areaId, name = item.name, metadata = item.metadata)
        )
        all.value = all.value.filterNot { it.id == updated.id } + updated
    }
}

public class RemoteEntityRepository(private val api: EntitiesApi) : EntityRepository {
    private val all = MutableStateFlow<List<NetworkSmartHomeEntity>>(emptyList())
    override fun observeAll(deviceId: String?, areaId: String?): Flow<List<NetworkSmartHomeEntity>> = all.asStateFlow()
    override fun observeById(id: String): Flow<NetworkSmartHomeEntity?> = MutableStateFlow(null).asStateFlow()
    override suspend fun list(deviceId: String?, areaId: String?): List<NetworkSmartHomeEntity> = api.listEntities(deviceId, areaId).also { all.value = it }
    override suspend fun get(id: String): NetworkSmartHomeEntity? = api.getEntity(id)
    override suspend fun upsert(item: NetworkSmartHomeEntity) {
        val updated = api.updateEntity(item.id,
            UpdateEntityRequest(
                areaId = item.areaId,
                name = null,
                icon = item.icon,
                hidden = item.hidden,
                disabled = item.disabled,
                metadata = item.metadata
            )
        )
        all.value = all.value.filterNot { it.id == updated.id } + updated
    }
}

public class RemoteZoneRepository(private val api: ZonesApi) : ZoneRepository {
    private val all = MutableStateFlow<List<NetworkSmartHomeZone>>(emptyList())
    override fun observeAll(): Flow<List<NetworkSmartHomeZone>> = all.asStateFlow()
    override fun observeById(id: String): Flow<NetworkSmartHomeZone?> = MutableStateFlow(null).asStateFlow()
    override suspend fun list(): List<NetworkSmartHomeZone> = api.listZones().also { all.value = it }
    override suspend fun get(id: String): NetworkSmartHomeZone? = api.getZone(id)
    override suspend fun upsert(item: NetworkSmartHomeZone) {
        val updated = api.updateZone(item.id,
            UpdateZoneRequest(
                name = item.name,
                latitude = item.latitude,
                longitude = item.longitude,
                radiusMeters = item.radiusMeters,
                passive = item.passive,
                icon = item.icon,
                color = item.color,
                metadata = item.metadata
            )
        )
        all.value = all.value.filterNot { it.id == updated.id } + updated
    }
    override suspend fun delete(id: String) {
        api.deleteZone(id)
        all.value = all.value.filterNot { it.id == id }
    }
}

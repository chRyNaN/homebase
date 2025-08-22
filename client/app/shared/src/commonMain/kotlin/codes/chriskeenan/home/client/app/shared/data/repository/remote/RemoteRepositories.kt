package codes.chriskeenan.home.client.app.shared.data.repository.remote

import codes.chriskeenan.home.client.app.shared.api.smarthome.Area
import codes.chriskeenan.home.client.app.shared.api.smarthome.AreasApi
import codes.chriskeenan.home.client.app.shared.api.smarthome.Device
import codes.chriskeenan.home.client.app.shared.api.smarthome.DevicesApi
import codes.chriskeenan.home.client.app.shared.api.smarthome.EntitiesApi
import codes.chriskeenan.home.client.app.shared.api.smarthome.Entity
import codes.chriskeenan.home.client.app.shared.api.smarthome.Home
import codes.chriskeenan.home.client.app.shared.api.smarthome.HomeApi
import codes.chriskeenan.home.client.app.shared.api.smarthome.Level
import codes.chriskeenan.home.client.app.shared.api.smarthome.LevelsApi
import codes.chriskeenan.home.client.app.shared.api.smarthome.UpdateAreaRequest
import codes.chriskeenan.home.client.app.shared.api.smarthome.UpdateDeviceRequest
import codes.chriskeenan.home.client.app.shared.api.smarthome.UpdateEntityRequest
import codes.chriskeenan.home.client.app.shared.api.smarthome.UpdateHomeRequest
import codes.chriskeenan.home.client.app.shared.api.smarthome.UpdateLevelRequest
import codes.chriskeenan.home.client.app.shared.api.smarthome.UpdateZoneRequest
import codes.chriskeenan.home.client.app.shared.api.smarthome.Zone
import codes.chriskeenan.home.client.app.shared.api.smarthome.ZonesApi
import codes.chriskeenan.home.client.app.shared.data.repository.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

public class RemoteHomeRepository(private val api: HomeApi) : HomeRepository {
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
    private val all = MutableStateFlow<List<Level>>(emptyList())
    override fun observeAll(): Flow<List<Level>> = all.asStateFlow()
    override fun observeById(id: String): Flow<Level?> = MutableStateFlow(null).asStateFlow()
    override suspend fun list(): List<Level> = api.listLevels().also { all.value = it }
    override suspend fun get(id: String): Level? = api.getLevel(id)
    override suspend fun upsert(item: Level) {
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
    private val all = MutableStateFlow<List<Area>>(emptyList())
    override fun observeAll(levelId: String?): Flow<List<Area>> = all.asStateFlow()
    override fun observeById(id: String): Flow<Area?> = MutableStateFlow(null).asStateFlow()
    override suspend fun list(levelId: String?): List<Area> = api.listAreas(levelId).also { all.value = it }
    override suspend fun get(id: String): Area? = api.getArea(id)
    override suspend fun upsert(item: Area) {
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
    private val all = MutableStateFlow<List<Device>>(emptyList())
    override fun observeAll(areaId: String?): Flow<List<Device>> = all.asStateFlow()
    override fun observeById(id: String): Flow<Device?> = MutableStateFlow(null).asStateFlow()
    override suspend fun list(areaId: String?): List<Device> = api.listDevices(areaId).also { all.value = it }
    override suspend fun get(id: String): Device? = api.getDevice(id)
    override suspend fun upsert(item: Device) {
        val updated = api.updateDevice(item.id,
            UpdateDeviceRequest(areaId = item.areaId, name = item.name, metadata = item.metadata)
        )
        all.value = all.value.filterNot { it.id == updated.id } + updated
    }
}

public class RemoteEntityRepository(private val api: EntitiesApi) : EntityRepository {
    private val all = MutableStateFlow<List<Entity>>(emptyList())
    override fun observeAll(deviceId: String?, areaId: String?): Flow<List<Entity>> = all.asStateFlow()
    override fun observeById(id: String): Flow<Entity?> = MutableStateFlow(null).asStateFlow()
    override suspend fun list(deviceId: String?, areaId: String?): List<Entity> = api.listEntities(deviceId, areaId).also { all.value = it }
    override suspend fun get(id: String): Entity? = api.getEntity(id)
    override suspend fun upsert(item: Entity) {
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
    private val all = MutableStateFlow<List<Zone>>(emptyList())
    override fun observeAll(): Flow<List<Zone>> = all.asStateFlow()
    override fun observeById(id: String): Flow<Zone?> = MutableStateFlow(null).asStateFlow()
    override suspend fun list(): List<Zone> = api.listZones().also { all.value = it }
    override suspend fun get(id: String): Zone? = api.getZone(id)
    override suspend fun upsert(item: Zone) {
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

package codes.chriskeenan.home.client.app.shared.data.repository.local

import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeArea
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeDevice
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeEntity
import codes.chriskeenan.home.client.app.shared.api.smarthome.Home
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeLevel
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeZone
import codes.chriskeenan.home.client.app.shared.api.units.HomeUnits
import codes.chriskeenan.home.client.app.shared.data.local.db.HomeDatabase
import codes.chriskeenan.home.client.app.shared.data.repository.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.CoroutineDispatcher

/**
 * Local SQLDelight-backed repository implementations (database-first cache layer).
 * Kept minimal: flows are backed by in-memory state that is kept in sync when callers invoke list/get/upsert/delete.
 */

private fun unitsFromColumns(temp: String?, len: String?, mass: String?, press: String?, speed: String?): HomeUnits =
    HomeUnits(
        temperature = temp?.let { UnitsLookup.temperatureFromSymbol(it) } ?: HomeUnits().temperature,
        length = len?.let { UnitsLookup.lengthFromSymbol(it) } ?: HomeUnits().length,
        mass = mass?.let { UnitsLookup.massFromSymbol(it) } ?: HomeUnits().mass,
        pressure = press?.let { UnitsLookup.pressureFromSymbol(it) } ?: HomeUnits().pressure,
        speed = speed?.let { UnitsLookup.speedFromSymbol(it) } ?: HomeUnits().speed
    )

public class LocalHomeRepository(
    private val db: HomeDatabase,
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default
) : HomeRepository {
    private val state = MutableStateFlow<Home?>(null)

    override fun observe(): Flow<Home?> = state.asStateFlow()

    override suspend fun get(): Home? {
        // TODO: Implement with SQLDelight queries (getHome)
        return state.value
    }

    override suspend fun upsert(home: Home) {
        // TODO: Implement with SQLDelight queries (upsertHome)
        state.value = home
    }
}

public class LocalLevelRepository(
    private val db: HomeDatabase,
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default
) : LevelRepository {
    private val all = MutableStateFlow<List<NetworkSmartHomeLevel>>(emptyList())

    override fun observeAll(): Flow<List<NetworkSmartHomeLevel>> = all.asStateFlow()

    override fun observeById(id: String): Flow<NetworkSmartHomeLevel?> = all.map { list -> list.firstOrNull { it.id == id } }

    override suspend fun list(): List<NetworkSmartHomeLevel> {
        // TODO: Implement with SQLDelight queries (getLevels)
        return all.value
    }

    override suspend fun get(id: String): NetworkSmartHomeLevel? {
        // TODO: Implement with SQLDelight queries (getLevel)
        return all.value.firstOrNull { it.id == id }
    }

    override suspend fun upsert(item: NetworkSmartHomeLevel) {
        // TODO: Implement with SQLDelight queries (upsertLevel)
        val current = all.value.toMutableList().apply { removeAll { it.id == item.id }; add(item) }
        all.value = current
    }

    override suspend fun delete(id: String) {
        // TODO: Implement with SQLDelight queries (deleteLevel)
        all.value = all.value.filterNot { it.id == id }
    }
}

public class LocalAreaRepository(
    private val db: HomeDatabase,
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default
) : AreaRepository {
    private val all = MutableStateFlow<List<NetworkSmartHomeArea>>(emptyList())

    override fun observeAll(levelId: String?): Flow<List<NetworkSmartHomeArea>> = all.map { list ->
        if (levelId == null) list else list.filter { it.levelId == levelId }
    }

    override fun observeById(id: String): Flow<NetworkSmartHomeArea?> = all.map { list -> list.firstOrNull { it.id == id } }

    override suspend fun list(levelId: String?): List<NetworkSmartHomeArea> {
        // TODO: Implement with SQLDelight queries (getAreas)
        return if (levelId == null) all.value else all.value.filter { it.levelId == levelId }
    }

    override suspend fun get(id: String): NetworkSmartHomeArea? {
        // TODO: Implement with SQLDelight queries (getArea)
        return all.value.firstOrNull { it.id == id }
    }

    override suspend fun upsert(item: NetworkSmartHomeArea) {
        // TODO: Implement with SQLDelight queries (upsertArea)
        val current = all.value.toMutableList().apply { removeAll { it.id == item.id }; add(item) }
        all.value = current
    }

    override suspend fun delete(id: String) {
        // TODO: Implement with SQLDelight queries (deleteArea)
        all.value = all.value.filterNot { it.id == id }
    }
}

public class LocalDeviceRepository(
    private val db: HomeDatabase,
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default
) : DeviceRepository {
    private val all = MutableStateFlow<List<NetworkSmartHomeDevice>>(emptyList())

    override fun observeAll(areaId: String?): Flow<List<NetworkSmartHomeDevice>> = all.map { list ->
        if (areaId == null) list else list.filter { it.areaId == areaId }
    }

    override fun observeById(id: String): Flow<NetworkSmartHomeDevice?> = all.map { list -> list.firstOrNull { it.id == id } }

    override suspend fun list(areaId: String?): List<NetworkSmartHomeDevice> {
        // TODO: Implement with SQLDelight queries (getDevices)
        return if (areaId == null) all.value else all.value.filter { it.areaId == areaId }
    }

    override suspend fun get(id: String): NetworkSmartHomeDevice? {
        // TODO: Implement with SQLDelight queries (getDevice)
        return all.value.firstOrNull { it.id == id }
    }

    override suspend fun upsert(item: NetworkSmartHomeDevice) {
        // TODO: Implement with SQLDelight queries (upsertDevice)
        val current = all.value.toMutableList().apply { removeAll { it.id == item.id }; add(item) }
        all.value = current
    }
}

public class LocalEntityRepository(
    private val db: HomeDatabase,
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default
) : EntityRepository {
    private val all = MutableStateFlow<List<NetworkSmartHomeEntity>>(emptyList())

    override fun observeAll(deviceId: String?, areaId: String?): Flow<List<NetworkSmartHomeEntity>> = all.map { list ->
        list.filter { e -> (deviceId == null || e.deviceId == deviceId) && (areaId == null || e.areaId == areaId) }
    }

    override fun observeById(id: String): Flow<NetworkSmartHomeEntity?> = all.map { list -> list.firstOrNull { it.id == id } }

    override suspend fun list(deviceId: String?, areaId: String?): List<NetworkSmartHomeEntity> {
        // TODO: Implement with SQLDelight queries (getEntities)
        return all.value.filter { e -> (deviceId == null || e.deviceId == deviceId) && (areaId == null || e.areaId == areaId) }
    }

    override suspend fun get(id: String): NetworkSmartHomeEntity? {
        // TODO: Implement with SQLDelight queries (getEntity)
        return all.value.firstOrNull { it.id == id }
    }

    override suspend fun upsert(item: NetworkSmartHomeEntity) {
        // TODO: Implement with SQLDelight queries (upsertEntity)
        val current = all.value.toMutableList().apply { removeAll { it.id == item.id }; add(item) }
        all.value = current
    }
}

public class LocalZoneRepository(
    private val db: HomeDatabase,
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default
) : ZoneRepository {
    private val all = MutableStateFlow<List<NetworkSmartHomeZone>>(emptyList())

    override fun observeAll(): Flow<List<NetworkSmartHomeZone>> = all.asStateFlow()

    override fun observeById(id: String): Flow<NetworkSmartHomeZone?> = all.map { list -> list.firstOrNull { it.id == id } }

    override suspend fun list(): List<NetworkSmartHomeZone> {
        // TODO: Implement with SQLDelight queries (getZones)
        return all.value
    }

    override suspend fun get(id: String): NetworkSmartHomeZone? {
        // TODO: Implement with SQLDelight queries (getZone)
        return all.value.firstOrNull { it.id == id }
    }

    override suspend fun upsert(item: NetworkSmartHomeZone) {
        // TODO: Implement with SQLDelight queries (upsertZone)
        val current = all.value.toMutableList().apply { removeAll { it.id == item.id }; add(item) }
        all.value = current
    }

    override suspend fun delete(id: String) {
        // TODO: Implement with SQLDelight queries (deleteZone)
        all.value = all.value.filterNot { it.id == id }
    }
}

// Helpers for converting HomeUnits enums to/from stored symbols used in schema
private object UnitsLookup {
    fun temperatureToSymbol(u: codes.chriskeenan.home.client.app.shared.api.units.TemperatureUnit) = when (u) {
        codes.chriskeenan.home.client.app.shared.api.units.TemperatureUnit.Celsius -> "C"
        codes.chriskeenan.home.client.app.shared.api.units.TemperatureUnit.Fahrenheit -> "F"
    }
    fun lengthToSymbol(u: codes.chriskeenan.home.client.app.shared.api.units.LengthUnit) = when (u) {
        codes.chriskeenan.home.client.app.shared.api.units.LengthUnit.Meter -> "m"
        codes.chriskeenan.home.client.app.shared.api.units.LengthUnit.Foot -> "ft"
    }
    fun massToSymbol(u: codes.chriskeenan.home.client.app.shared.api.units.MassUnit) = when (u) {
        codes.chriskeenan.home.client.app.shared.api.units.MassUnit.Kilogram -> "kg"
        codes.chriskeenan.home.client.app.shared.api.units.MassUnit.Pound -> "lb"
    }
    fun pressureToSymbol(u: codes.chriskeenan.home.client.app.shared.api.units.PressureUnit) = when (u) {
        codes.chriskeenan.home.client.app.shared.api.units.PressureUnit.HectoPascal -> "hPa"
        codes.chriskeenan.home.client.app.shared.api.units.PressureUnit.InchOfMercury -> "inHg"
    }
    fun speedToSymbol(u: codes.chriskeenan.home.client.app.shared.api.units.SpeedUnit) = when (u) {
        codes.chriskeenan.home.client.app.shared.api.units.SpeedUnit.MetersPerSecond -> "m/s"
        codes.chriskeenan.home.client.app.shared.api.units.SpeedUnit.KilometersPerHour -> "km/h"
        codes.chriskeenan.home.client.app.shared.api.units.SpeedUnit.MilesPerHour -> "mph"
    }

    fun temperatureFromSymbol(s: String) = when (s) {
        "C" -> codes.chriskeenan.home.client.app.shared.api.units.TemperatureUnit.Celsius
        "F" -> codes.chriskeenan.home.client.app.shared.api.units.TemperatureUnit.Fahrenheit
        else -> codes.chriskeenan.home.client.app.shared.api.units.TemperatureUnit.Celsius
    }
    fun lengthFromSymbol(s: String) = when (s) {
        "m" -> codes.chriskeenan.home.client.app.shared.api.units.LengthUnit.Meter
        "ft" -> codes.chriskeenan.home.client.app.shared.api.units.LengthUnit.Foot
        else -> codes.chriskeenan.home.client.app.shared.api.units.LengthUnit.Meter
    }
    fun massFromSymbol(s: String) = when (s) {
        "kg" -> codes.chriskeenan.home.client.app.shared.api.units.MassUnit.Kilogram
        "lb" -> codes.chriskeenan.home.client.app.shared.api.units.MassUnit.Pound
        else -> codes.chriskeenan.home.client.app.shared.api.units.MassUnit.Kilogram
    }
    fun pressureFromSymbol(s: String) = when (s) {
        "hPa" -> codes.chriskeenan.home.client.app.shared.api.units.PressureUnit.HectoPascal
        "inHg" -> codes.chriskeenan.home.client.app.shared.api.units.PressureUnit.InchOfMercury
        else -> codes.chriskeenan.home.client.app.shared.api.units.PressureUnit.HectoPascal
    }
    fun speedFromSymbol(s: String) = when (s) {
        "m/s" -> codes.chriskeenan.home.client.app.shared.api.units.SpeedUnit.MetersPerSecond
        "km/h" -> codes.chriskeenan.home.client.app.shared.api.units.SpeedUnit.KilometersPerHour
        "mph" -> codes.chriskeenan.home.client.app.shared.api.units.SpeedUnit.MilesPerHour
        else -> codes.chriskeenan.home.client.app.shared.api.units.SpeedUnit.MetersPerSecond
    }
}

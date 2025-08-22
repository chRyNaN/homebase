package codes.chriskeenan.home.client.app.shared.data.repository

import codes.chriskeenan.home.client.app.shared.api.smarthome.Area
import codes.chriskeenan.home.client.app.shared.api.smarthome.Device
import codes.chriskeenan.home.client.app.shared.api.smarthome.Entity
import codes.chriskeenan.home.client.app.shared.api.smarthome.Home
import codes.chriskeenan.home.client.app.shared.api.smarthome.Level
import codes.chriskeenan.home.client.app.shared.api.smarthome.Zone
import kotlinx.coroutines.flow.Flow

// Generic KRUD-like repository interfaces for high-level models
public interface LevelRepository {
    public fun observeAll(): Flow<List<Level>>
    public fun observeById(id: String): Flow<Level?>
    public suspend fun list(): List<Level>
    public suspend fun get(id: String): Level?
    public suspend fun upsert(item: Level)
    public suspend fun delete(id: String)
}

public interface AreaRepository {
    public fun observeAll(levelId: String? = null): Flow<List<Area>>
    public fun observeById(id: String): Flow<Area?>
    public suspend fun list(levelId: String? = null): List<Area>
    public suspend fun get(id: String): Area?
    public suspend fun upsert(item: Area)
    public suspend fun delete(id: String)
}

public interface DeviceRepository {
    public fun observeAll(areaId: String? = null): Flow<List<Device>>
    public fun observeById(id: String): Flow<Device?>
    public suspend fun list(areaId: String? = null): List<Device>
    public suspend fun get(id: String): Device?
    public suspend fun upsert(item: Device)
}

public interface EntityRepository {
    public fun observeAll(deviceId: String? = null, areaId: String? = null): Flow<List<Entity>>
    public fun observeById(id: String): Flow<Entity?>
    public suspend fun list(deviceId: String? = null, areaId: String? = null): List<Entity>
    public suspend fun get(id: String): Entity?
    public suspend fun upsert(item: Entity)
}

public interface ZoneRepository {
    public fun observeAll(): Flow<List<Zone>>
    public fun observeById(id: String): Flow<Zone?>
    public suspend fun list(): List<Zone>
    public suspend fun get(id: String): Zone?
    public suspend fun upsert(item: Zone)
    public suspend fun delete(id: String)
}

public interface HomeRepository {
    public fun observe(): Flow<Home?>
    public suspend fun get(): Home?
    public suspend fun upsert(home: Home)
}

// Aggregated facade exposing typical use cases with strategy (local/remote/both)
public interface SmartHomeRepository {
    public val home: Flow<Home?>
    public fun devices(areaId: String? = null): Flow<List<Device>>
    public fun areas(levelId: String? = null): Flow<List<Area>>
    public fun levels(): Flow<List<Level>>
    public fun entities(deviceId: String? = null, areaId: String? = null): Flow<List<Entity>>
    public fun zones(): Flow<List<Zone>>

    // Synchronization helpers
    public suspend fun refreshAll()
    public suspend fun refreshDevices(areaId: String? = null)
}

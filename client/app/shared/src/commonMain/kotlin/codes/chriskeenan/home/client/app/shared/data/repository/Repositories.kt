package codes.chriskeenan.home.client.app.shared.data.repository

import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeArea
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeDevice
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeEntity
import codes.chriskeenan.home.client.app.shared.api.smarthome.Home
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeLevel
import codes.chriskeenan.home.client.app.shared.feature.smarthome.data.network.model.NetworkSmartHomeZone
import kotlinx.coroutines.flow.Flow

// Generic KRUD-like repository interfaces for high-level models
public interface LevelRepository {
    public fun observeAll(): Flow<List<NetworkSmartHomeLevel>>
    public fun observeById(id: String): Flow<NetworkSmartHomeLevel?>
    public suspend fun list(): List<NetworkSmartHomeLevel>
    public suspend fun get(id: String): NetworkSmartHomeLevel?
    public suspend fun upsert(item: NetworkSmartHomeLevel)
    public suspend fun delete(id: String)
}

public interface AreaRepository {
    public fun observeAll(levelId: String? = null): Flow<List<NetworkSmartHomeArea>>
    public fun observeById(id: String): Flow<NetworkSmartHomeArea?>
    public suspend fun list(levelId: String? = null): List<NetworkSmartHomeArea>
    public suspend fun get(id: String): NetworkSmartHomeArea?
    public suspend fun upsert(item: NetworkSmartHomeArea)
    public suspend fun delete(id: String)
}

public interface DeviceRepository {
    public fun observeAll(areaId: String? = null): Flow<List<NetworkSmartHomeDevice>>
    public fun observeById(id: String): Flow<NetworkSmartHomeDevice?>
    public suspend fun list(areaId: String? = null): List<NetworkSmartHomeDevice>
    public suspend fun get(id: String): NetworkSmartHomeDevice?
    public suspend fun upsert(item: NetworkSmartHomeDevice)
}

public interface EntityRepository {
    public fun observeAll(deviceId: String? = null, areaId: String? = null): Flow<List<NetworkSmartHomeEntity>>
    public fun observeById(id: String): Flow<NetworkSmartHomeEntity?>
    public suspend fun list(deviceId: String? = null, areaId: String? = null): List<NetworkSmartHomeEntity>
    public suspend fun get(id: String): NetworkSmartHomeEntity?
    public suspend fun upsert(item: NetworkSmartHomeEntity)
}

public interface ZoneRepository {
    public fun observeAll(): Flow<List<NetworkSmartHomeZone>>
    public fun observeById(id: String): Flow<NetworkSmartHomeZone?>
    public suspend fun list(): List<NetworkSmartHomeZone>
    public suspend fun get(id: String): NetworkSmartHomeZone?
    public suspend fun upsert(item: NetworkSmartHomeZone)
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
    public fun devices(areaId: String? = null): Flow<List<NetworkSmartHomeDevice>>
    public fun areas(levelId: String? = null): Flow<List<NetworkSmartHomeArea>>
    public fun levels(): Flow<List<NetworkSmartHomeLevel>>
    public fun entities(deviceId: String? = null, areaId: String? = null): Flow<List<NetworkSmartHomeEntity>>
    public fun zones(): Flow<List<NetworkSmartHomeZone>>

    // Synchronization helpers
    public suspend fun refreshAll()
    public suspend fun refreshDevices(areaId: String? = null)
}

package codes.chriskeenan.home.shared.adapter.storage.datastore.settings

import codes.chriskeenan.home.shared.port.storage.store.DataStore
import com.russhwolf.settings.ExperimentalSettingsApi
import com.russhwolf.settings.Settings
import com.russhwolf.settings.contains
import com.russhwolf.settings.serialization.decodeValueOrNull
import com.russhwolf.settings.serialization.encodeValue
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.KSerializer

@OptIn(ExperimentalSettingsApi::class, ExperimentalSerializationApi::class)
public class SettingsDataStore public constructor(
    private val settings: Settings
) : DataStore {

    private val updatedKeys = MutableStateFlow<Set<String>?>(null)

    override suspend fun count(): Int = settings.size

    override suspend fun isEmpty(): Boolean = settings.size == 0

    override suspend fun contains(key: String): Boolean = settings.contains(key)

    override suspend fun <Value : Any> get(
        key: String,
        deserializer: KSerializer<Value>
    ): Value? = settings.decodeValueOrNull(
        key = key,
        serializer = deserializer
    )

    override fun <Value : Any> flow(
        key: String,
        deserializer: KSerializer<Value>
    ): Flow<Value?> =
        updatedKeys.filter { keys -> keys?.contains(key) == true }
            .map {
                get(key = key, deserializer = deserializer)
            }

    override suspend fun <Value : Any> set(
        key: String,
        value: Value?,
        serializer: KSerializer<Value>
    ) {
        if (value == null) {
            settings.remove(key)
        } else {
            settings.encodeValue(
                key = key,
                value = value,
                serializer = serializer
            )
        }

        updatedKeys.value = setOf(key)
    }

    override suspend fun remove(key: String) {
        settings.remove(key)

        updatedKeys.value = setOf(key)
    }

    override suspend fun clear() {
        val keys = settings.keys

        settings.clear()

        updatedKeys.value = keys
    }
}
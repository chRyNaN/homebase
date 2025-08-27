package codes.chriskeenan.home.client.app.shared.core.data.store

import com.mooncloak.kodetools.storagex.keyvalue.MutableKeyValueStorage
import kotlinx.coroutines.flow.Flow
import kotlinx.serialization.KSerializer
import me.tatarka.inject.annotations.Inject

public class DefaultDataStore @Inject public constructor(
    private val keyValueStorage: MutableKeyValueStorage<String>
) : DataStore {

    override suspend fun count(): Int = keyValueStorage.count()

    override suspend fun isEmpty(): Boolean = keyValueStorage.isEmpty()

    override suspend fun contains(key: String): Boolean = keyValueStorage.contains(key)

    override suspend fun <Value : Any> get(
        key: String,
        deserializer: KSerializer<Value>
    ): Value? = keyValueStorage.get(key, deserializer)

    override fun <Value : Any> flow(
        key: String,
        deserializer: KSerializer<Value>
    ): Flow<Value?> = keyValueStorage.flow(key, deserializer)

    override suspend fun <Value : Any> set(
        key: String,
        value: Value?,
        serializer: KSerializer<Value>
    ): Unit = keyValueStorage.set(key, value, serializer)

    override suspend fun remove(key: String): Unit = keyValueStorage.remove(key)

    override suspend fun clear(): Unit = keyValueStorage.clear()
}
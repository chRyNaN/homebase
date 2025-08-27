package codes.chriskeenan.home.client.app.shared.core.data.store

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.KSerializer

internal class DefaultDataStoreProperty<Value : Any> internal constructor(
    private val key: String,
    private val serializer: KSerializer<Value>,
    private val dataStore: DataStore
) : DataStoreProperty<Value> {

    private val mutex = Mutex(locked = false)

    override suspend fun get(): Value? = dataStore.get(key, serializer)

    override fun flow(): Flow<Value?> = dataStore.flow(key, serializer)
        .onStart { emit(dataStore.get(key, serializer)) }

    override suspend fun set(value: Value?) {
        mutex.withLock {
            dataStore.set(key, value, serializer)
        }
    }

    override suspend fun DataStoreProperty<Value>.update(
        block: (current: Value?) -> Value
    ) {
        mutex.withLock {
            val current = dataStore.get(key, serializer)
            val updated = block.invoke(current)
            dataStore.set(key, updated, serializer)
        }
    }

    override suspend fun remove() {
        mutex.withLock {
            dataStore.remove(key)
        }
    }
}
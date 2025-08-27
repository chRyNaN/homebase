package codes.chriskeenan.home.client.app.shared.core.data.store

import kotlinx.serialization.KSerializer
import kotlinx.serialization.serializer
import kotlin.properties.ReadOnlyProperty
import kotlin.reflect.KProperty

/**
 * Creates a read-only property delegate backed by this [DataStore].
 *
 * This function simplifies the creation of [DataStoreProperty] values that are automatically persisted to the
 * underlying key-value storage. It uses Kotlin's property delegation mechanism for convenient access and modification.
 */
public inline fun <reified Value : Any> DataStore.property(
    key: String? = null,
    serializer: KSerializer<Value> = serializer()
): ReadOnlyProperty<Any, DataStoreProperty<Value>> =
    DataStoreDelegate(
        key = key,
        serializer = serializer,
        dataStore = this
    )

@PublishedApi
internal class DataStoreDelegate<Value : Any> @PublishedApi internal constructor(
    private val key: String?,
    private val serializer: KSerializer<Value>,
    private val dataStore: DataStore
) : ReadOnlyProperty<Any, DataStoreProperty<Value>> {

    override fun getValue(thisRef: Any, property: KProperty<*>): DataStoreProperty<Value> =
        DefaultDataStoreProperty(
            key = key ?: property.name,
            serializer = serializer,
            dataStore = dataStore
        )
}
package codes.chriskeenan.home.shared.port.storage.store

import kotlinx.coroutines.flow.Flow
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.serializer
import kotlin.coroutines.cancellation.CancellationException

/**
 * An interface that defines a key-value-based storage mechanism with support for serialization.
 *
 * The [DataStore] API is designed for asynchronous operations for managing data in a persistent storage, such as
 * saving, retrieving, and observing changes to key-value pairs.
 */
public interface DataStore {

    /**
     * Retrieves the amount of key-value pairs stored in the [DataStore].
     */
    public suspend fun count(): Int

    /**
     * Returns `true` if the [DataStore] is empty, `false` otherwise.
     */
    public suspend fun isEmpty(): Boolean =
        count() == 0

    /**
     * Checks if the key-value storage contains a value associated with the given key.
     *
     * This function asynchronously determines whether a specific key exists within the storage. It provides a way to
     * query the storage's contents without retrieving the actual value.
     *
     * @param [key] The key to check for existence within the storage.
     *
     * @throws [IllegalArgumentException] if the [key] is invalid.
     *
     * @throws [CancellationException] If the suspending function was canceled.
     *
     * @return `true` if the storage contains a value associated with the specified key, `false` otherwise.
     */
    @Throws(IllegalArgumentException::class, CancellationException::class)
    public suspend fun contains(key: String): Boolean

    /**
     * Retrieves a value associated with the given key from the storage.
     *
     * This function attempts to retrieve a stored value, deserialize it using the provided [deserializer], and return
     * the resulting object. If no value is found for the given key or if deserialization fails, it returns `null`.
     *
     * @param [key] The key associated with the desired value.
     *
     * @param [deserializer] The [KSerializer] responsible for deserializing the stored value into the expected type
     * [Value].
     *
     * @throws [IllegalArgumentException] if the [key] is invalid.
     *
     * @throws [SerializationException] If a serialization-related issue occurs during deserialization.
     *
     * @throws [CancellationException] If the suspending function was canceled.
     *
     * @return The deserialized value if found, otherwise `null`.
     */
    @Throws(IllegalArgumentException::class, SerializationException::class, CancellationException::class)
    public suspend fun <Value : Any> get(
        key: String,
        deserializer: KSerializer<Value>
    ): Value?

    /**
     * Retrieves a hot [Flow] of [Value]s for the provided [key] that emits whenever a change occurs to the underlying
     * value for that [key]. The resulting [Flow] starts with the current [Value] that is stored for the provided
     * [key].
     *
     * @param [key] The key to associate with the value. Must be a non-empty string.
     *
     * @param [deserializer] The [KSerializer] responsible for deserializing the stored value into the expected type
     * [Value].
     *
     * @throws [UnsupportedOperationException] if the implementation doesn't support this operation.
     *
     * @throws [IllegalArgumentException] if the [key] is invalid.
     *
     * @throws [SerializationException] If a serialization-related issue occurs during deserialization.
     *
     * @throws [CancellationException] If the suspending function was canceled.
     *
     * @return A [Flow] of [Value]s that are emitted when changes occur.
     */
    @Throws(
        UnsupportedOperationException::class,
        IllegalArgumentException::class,
        SerializationException::class,
        CancellationException::class
    )
    public fun <Value : Any> flow(
        key: String,
        deserializer: KSerializer<Value>
    ): Flow<Value?>

    /**
     * Sets a value associated with the given key.
     *
     * This function is used to store a value in a persistent storage. It supports serialization using the provided
     * [serializer]. If the [value] is null, the entry associated with the [key] will be removed from the storage.
     *
     * @param [key] The key to associate with the value. Must be a non-empty string.
     *
     * @param [value] The value to store, or null to remove the entry.
     *
     * @param [serializer] The serializer used to serialize and deserialize the value.
     *
     * @param [Value] The type of the value being stored. Must be a non-null type.
     *
     * @throws [IllegalArgumentException] if the [key] is invalid.
     *
     * @throws [SerializationException] If a serialization-related issue occurs during deserialization.
     *
     * @throws [CancellationException] If the suspending function was canceled.
     */
    @Throws(IllegalArgumentException::class, SerializationException::class, CancellationException::class)
    public suspend fun <Value : Any> set(
        key: String,
        value: Value?,
        serializer: KSerializer<Value>
    )

    /**
     * Removes the value associated with the given [key].
     *
     * If a value is associated with the [key], it will be removed. If no value is associated with the [key], this
     * function does nothing.
     *
     * @param [key] The key associated with the value to be removed.
     *
     * @throws [IllegalArgumentException] if the [key] is invalid.
     *
     * @throws [CancellationException] If the suspending function was canceled.
     */
    @Throws(IllegalArgumentException::class, CancellationException::class)
    public suspend fun remove(key: String)

    /**
     * Clears all data associated with this key-value storage.
     *
     * This function should be used to reset the state or remove any stored information that is no longer needed. After
     * calling [clear], the context should be in a state equivalent to when it was first initialized.
     */
    public suspend fun clear()

    public companion object
}

/**
 * Retrieves a value associated with the given key from the storage.
 *
 * This function attempts to retrieve a stored value, deserialize it, and return the resulting object. If no value is
 * found for the given key or if deserialization fails, it returns `null`.
 *
 * This is a convenience function for invoking the [DataStore.get] function with a deserializer value obtained
 * via the [serializer] inline function.
 *
 * @param [key] The key associated with the desired value.
 *
 * @throws [IllegalArgumentException] if the [key] is invalid.
 *
 * @throws [SerializationException] If a serialization-related issue occurs during deserialization.
 *
 * @throws [CancellationException] If the suspending function was canceled.
 *
 * @return The deserialized value if found, otherwise `null`.
 */
@Throws(IllegalArgumentException::class, SerializationException::class, CancellationException::class)
public suspend inline fun <reified Value : Any> DataStore.get(key: String): Value? =
    this.get(
        key = key,
        deserializer = serializer()
    )

/**
 * Retrieves a hot [Flow] of [Value]s for the provided [key] that emits whenever a change occurs to the underlying
 * value for that [key]. The resulting [Flow] starts with the current [Value] that is stored for the provided
 * [key].
 *
 * This is a convenience function for invoking the [DataStore.flow] function with a serializer value
 * obtained via the [serializer] inline function.
 *
 * @param [key] The key to associate with the value. Must be a non-empty string.
 *
 * @throws [IllegalArgumentException] if the [key] is invalid.
 *
 * @throws [SerializationException] If a serialization-related issue occurs during deserialization.
 *
 * @throws [CancellationException] If the suspending function was canceled.
 *
 * @return A [Flow] of [Value]s that are emitted when changes occur.
 */
@Throws(IllegalArgumentException::class, SerializationException::class, CancellationException::class)
public inline fun <reified Value : Any> DataStore.flow(
    key: String
): Flow<Value?> = this.flow(
    key = key,
    deserializer = serializer()
)

/**
 * Sets a value associated with the given key.
 *
 * This function is used to store a value in a persistent storage. It supports serialization using the obtained
 * [serializer]. If the [value] is null, the entry associated with the [key] will be removed from the storage.
 *
 * This is a convenience function for invoking the [DataStore.set] function with a serializer value
 * obtained via the [serializer] inline function.
 *
 * @param [key] The key to associate with the value. Must be a non-empty string.
 *
 * @param [value] The value to store, or null to remove the entry.
 *
 * @param [Value] The type of the value being stored. Must be a non-null type.
 *
 * @throws [IllegalArgumentException] if the [key] is invalid.
 *
 * @throws [SerializationException] If a serialization-related issue occurs during deserialization.
 *
 * @throws [CancellationException] If the suspending function was canceled.
 */
@Throws(IllegalArgumentException::class, SerializationException::class, CancellationException::class)
public suspend inline fun <reified Value : Any> DataStore.set(
    key: String,
    value: Value?
) {
    this.set(
        key = key,
        value = value,
        serializer = serializer()
    )
}
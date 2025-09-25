package codes.chriskeenan.home.shared.port.storage.store

import kotlinx.coroutines.flow.Flow

/**
 * Represents a property that holds a value associated with a key.
 *
 * @param Value The type of the value held by this property.
 */
public interface DataStoreProperty<Value : Any> {

    /**
     * Retrieves a value.
     *
     * This function attempts to retrieve a value.
     *
     * @return The retrieved value if it exists, or `null` if no value is available.
     */
    public suspend fun get(): Value?

    /**
     * Retrieves a [Flow] of the underlying value changes.
     */
    public fun flow(): Flow<Value?>

    /**
     * Sets the current value.
     *
     * This function allows updating the stored value asynchronously.
     *
     * @param value The new value to set. Can be null.
     */
    public suspend fun set(value: Value?)

    /**
     * A convenience function for updating the current value if it is already present.
     */
    public suspend fun DataStoreProperty<Value>.update(
        block: (current: Value?) -> Value
    )

    /**
     * Removes the current resource or object associated with this instance.
     */
    public suspend fun remove()

    public companion object
}
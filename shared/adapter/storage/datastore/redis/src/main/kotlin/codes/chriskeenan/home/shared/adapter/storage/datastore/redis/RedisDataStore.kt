package codes.chriskeenan.home.shared.adapter.storage.datastore.redis

import codes.chriskeenan.home.shared.port.storage.store.DataStore
import io.lettuce.core.RedisClient
import io.lettuce.core.RedisURI
import io.lettuce.core.ScanArgs
import io.lettuce.core.ScanCursor
import io.lettuce.core.api.StatefulRedisConnection
import io.lettuce.core.api.async.RedisAsyncCommands
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.future.await
import kotlinx.serialization.KSerializer
import kotlinx.serialization.SerializationException
import kotlinx.serialization.StringFormat
import kotlin.coroutines.cancellation.CancellationException

public fun RedisDataStore(
    client: RedisClient,
    uri: RedisURI,
    namespace: String = "datastore:",
    format: StringFormat,
): RedisDataStore = RedisDataStore(
    connection = client.connect(uri),
    namespace = namespace,
    format = format,
)

public class RedisDataStore public constructor(
    private val connection: StatefulRedisConnection<String, String>,
    private val namespace: String = "datastore:",
    private val format: StringFormat,
) : DataStore {

    private val async: RedisAsyncCommands<String, String> by lazy { connection.async() }

    override suspend fun count(): Int {
        // Use SCAN to count namespaced keys (non-blocking async + await).
        var total = 0
        var cursor = ScanCursor.INITIAL
        val scanArgs = ScanArgs.Builder.matches("$namespace*").limit(1000)
        do {
            val res = async.scan(cursor, scanArgs).await()
            total += res.keys.size
            cursor = res
        } while (!cursor.isFinished)
        return total
    }

    override suspend fun contains(key: String): Boolean {
        val k = nsKey(key)
        val exists = async.exists(k).await() // returns Long
        return exists > 0
    }

    override suspend fun <Value : Any> get(
        key: String,
        deserializer: KSerializer<Value>
    ): Value? {
        val raw = async.get(nsKey(key)).await() ?: return null
        return try {
            format.decodeFromString(deserializer, raw)
        } catch (t: Throwable) {
            when (t) {
                is CancellationException -> throw t
                is SerializationException -> throw t
                else -> throw SerializationException("Failed to deserialize value for key=$key", t)
            }
        }

    }

    override fun <Value : Any> flow(
        key: String,
        deserializer: KSerializer<Value>
    ): Flow<Value?> = throw UnsupportedOperationException("Redis does not support flowing values.")

    override suspend fun <Value : Any> set(
        key: String,
        value: Value?,
        serializer: KSerializer<Value>
    ) {
        val k = nsKey(key)
        if (value == null) {
            async.del(k).await()
            return
        }
        val encoded = try {
            format.encodeToString(serializer, value)
        } catch (t: Throwable) {
            when (t) {
                is CancellationException -> throw t
                is SerializationException -> throw t
                else -> throw SerializationException("Failed to serialize value for key=$key", t)
            }
        }
        async.set(k, encoded).await()
    }

    override suspend fun remove(key: String) {
        async.del(nsKey(key)).await()
    }

    override suspend fun clear() {
        // SCAN, batch delete (UNLINK if available, else DEL)
        val batched = mutableListOf<String>()
        var cursor = ScanCursor.INITIAL
        val scanArgs = ScanArgs.Builder.matches("$namespace*").limit(1000)

        suspend fun flush() {
            if (batched.isEmpty()) return
            try {
                // UNLINK is supported by Lettuce
                async.unlink(*batched.toTypedArray()).await()
            } catch (_: Throwable) {
                async.del(*batched.toTypedArray()).await()
            }
            batched.clear()
        }

        do {
            val res = async.scan(cursor, scanArgs).await()
            batched.addAll(res.keys)
            if (batched.size >= 1000) {
                flush()
            }
            cursor = res
        } while (!cursor.isFinished)

        flush()
    }

    private fun nsKey(key: String): String {
        require(key.isNotBlank()) { "Key must be a non-empty string" }
        return namespace + key
    }
}
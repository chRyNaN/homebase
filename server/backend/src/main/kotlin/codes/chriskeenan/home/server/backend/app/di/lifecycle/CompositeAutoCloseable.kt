package codes.chriskeenan.home.server.backend.app.di.lifecycle

// Kotlin
import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.withLock

/**
 * A lifecycle-style registry for AutoCloseables.
 * - Thread-safe.
 * - Reverse-order teardown.
 * - Keyed and unkeyed registrations.
 */
public open class CompositeAutoCloseable public constructor() : AutoCloseable {

    private val lock = ReentrantLock()
    private var closed = false

    // Maintains overall close order (insertion-ordered)
    private val order = LinkedHashSet<AutoCloseable>()

    // Keyed resources (insertion-ordered for determinism)
    private val keyed = LinkedHashMap<String, AutoCloseable>()

    public val isClosed: Boolean
        get() = lock.withLock { closed }

    public val closeableCount: Int
        get() = lock.withLock { order.size }

    protected open fun onClose() {}

    public fun addCloseable(closeable: AutoCloseable) {
        lock.withLock {
            if (closed) {
                safeClose(closeable)
                return
            }

            order.add(closeable)
        }
    }

    public fun addCloseable(key: String, closeable: AutoCloseable) {
        lock.withLock {
            if (closed) {
                safeClose(closeable)
                return
            }

            val existing = keyed.put(key, closeable)
            if (existing != null) {
                // Replace existing; ensure it is removed from order and closed
                order.remove(existing)
                safeClose(existing)
            }

            order.add(closeable)
        }
    }

    public fun getCloseable(key: String): AutoCloseable? = lock.withLock { keyed[key] }

    /**
     * Unregister a keyed resource; optionally close it immediately.
     * Returns the removed instance, if any.
     */
    public fun removeCloseable(key: String, close: Boolean = true): AutoCloseable? {
        val removed: AutoCloseable? = lock.withLock {
            val r = keyed.remove(key) ?: return@withLock null
            order.remove(r)
            r
        }

        if (close && removed != null) {
            safeClose(removed)
        }

        return removed
    }

    final override fun close() {
        val toClose: List<AutoCloseable> = lock.withLock {
            if (closed) return
            closed = true
            // Snapshot and clear
            val list = order.toList()
            order.clear()
            keyed.clear()
            list
        }

        onClose()

        val errors = mutableListOf<Throwable>()
        for (c in toClose.asReversed()) {
            try {
                c.close()
            } catch (t: Throwable) {
                errors += t
            }
        }

        if (errors.isNotEmpty()) {
            throw CompositeCloseException(causes = errors)
        }
    }

    private fun safeClose(c: AutoCloseable) {
        try {
            c.close()
        } catch (_: Throwable) {
        }
    }
}

public operator fun CompositeAutoCloseable.plusAssign(closeable: AutoCloseable) {
    this.addCloseable(closeable)
}

public operator fun CompositeAutoCloseable.set(key: String, closeable: AutoCloseable) {
    this.addCloseable(key, closeable)
}

public class CompositeCloseException public constructor(
    @Suppress("CanBeParameter") public val causes: List<Throwable>
) : RuntimeException(
    causes.firstOrNull()?.message ?: "Multiple exceptions during close",
    causes.firstOrNull()
) {
    init {
        for (i in 1 until causes.size) {
            addSuppressed(causes[i])
        }
    }
}
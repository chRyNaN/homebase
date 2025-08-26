package codes.chriskeenan.home.client.app.shared.util

import java.net.URI as AndroidUri

public actual class Uri private constructor(
    private val delegate: AndroidUri
) {

    public actual val scheme: String? get() = delegate.scheme
    public actual val host: String? get() = delegate.host
    public actual val port: Int? get() = delegate.port.takeIf { it != -1 }
    public actual val path: String get() = delegate.path ?: ""
    public actual val query: String? get() = delegate.query
    public actual val fragment: String? get() = delegate.fragment

    actual override fun toString(): String = delegate.toString()

    override fun equals(other: Any?): Boolean =
        other is Uri && delegate == other.delegate

    override fun hashCode(): Int = delegate.hashCode()

    public actual companion object {

        public actual fun parseOrNull(input: String): Uri? =
            try {
                Uri(delegate = AndroidUri(input))
            } catch (_: Exception) {
                null
            }
    }
}
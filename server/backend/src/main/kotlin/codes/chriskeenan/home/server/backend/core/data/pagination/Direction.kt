package codes.chriskeenan.home.server.backend.core.data.pagination

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Represents the direction to paginate information relative to a [Cursor] from a data source.
 */
@Serializable
public enum class Direction(
    public val serialName: String
) {

    /**
     * Paginate before a provided [Cursor].
     */
    @SerialName(value = "before")
    Before(serialName = "before"),

    /**
     * Paginate after a provided [Cursor].
     */
    @SerialName(value = "after")
    After(serialName = "after");
}
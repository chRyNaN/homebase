package codes.chriskeenan.home.server.backend.core.data.pagination

/**
 * Represents a generic page of data. A [Page] can be a resolved page of data which contains the actual page data, a
 * collection of resolved pages, or a placeholder of data which can be lazily fetched.
 */
public interface Page<Item> {

    /**
     * Retrieves the underlying [List] of data items for this page.
     */
    public suspend fun get(): List<Item>

    public companion object
}
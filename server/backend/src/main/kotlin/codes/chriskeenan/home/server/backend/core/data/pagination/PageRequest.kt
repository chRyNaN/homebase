package codes.chriskeenan.home.server.backend.core.data.pagination

/**
 * Represents a request to a paginated data source.
 *
 * @property [data] The [Data] value provided to the page request. This may not be relevant to
 * the request and therefore may be `null`.
 *
 * @property [direction] The [Direction] requested relative to the [cursor].
 *
 * @property [cursor] The [Cursor] provided to the request.
 *
 * @property [count] The amount of items requested to be loaded.
 *
 * @property [sort] The [SortOptions] defining the order of the results of the pagination request.
 *
 * @property [filters] A model that filters the results of the pagination request.
 */
public interface PageRequest<Data : Any, Sort : Any, Filter : Any> {

    public val data: Data?
    public val direction: Direction
    public val cursor: Cursor?
    public val count: UInt
    public val sort: Sort?
    public val filters: Filter?

    public companion object {

        public const val DEFAULT_COUNT: UInt = 25u
    }
}
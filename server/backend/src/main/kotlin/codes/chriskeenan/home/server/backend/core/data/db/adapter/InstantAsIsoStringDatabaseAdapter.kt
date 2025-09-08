package codes.chriskeenan.home.server.backend.core.data.db.adapter

import app.cash.sqldelight.ColumnAdapter
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

/**
 * A [ColumnAdapter] implementation that stores [Instant] values as ISO-8601 [String] values in the
 * database.
 *
 * @see [DatabaseAdapter.Companion.instantAsIsoString] for accessing this object.
 */
@OptIn(ExperimentalTime::class)
public object InstantAsIsoStringDatabaseAdapter : DatabaseAdapter<Instant, String> {

    override fun decode(databaseValue: String): Instant =
        Instant.parse(databaseValue)

    override fun encode(value: Instant): String =
        value.toString()
}
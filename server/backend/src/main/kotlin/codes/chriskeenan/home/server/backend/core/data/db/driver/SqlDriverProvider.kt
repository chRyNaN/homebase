package codes.chriskeenan.home.server.backend.core.data.db.driver

import app.cash.sqldelight.db.SqlDriver

public fun interface SqlDriverProvider {

    /**
     * Creates and returns a new [SqlDriver] instance.
     *
     * This function is responsible for initializing and configuring a new database driver that can be used to interact
     * with a SQL database.
     *
     * @return A newly created [SqlDriver] instance ready for database operations.
     */
    public fun get(): SqlDriver

    public companion object
}
package codes.chriskeenan.home.server.backend.feature.authentication.data.db

import codes.chriskeenan.home.server.backend.core.data.db.DatabaseManager
import codes.chriskeenan.home.server.backend.core.data.db.driver.SqlDriverManager
import me.tatarka.inject.annotations.Inject

internal class AuthenticationDatabaseManager @Inject internal constructor(
    private val sqlDriverManager: SqlDriverManager,
) : DatabaseManager<AuthenticationDatabase> {

    private var cachedDatabase: AuthenticationDatabase? = null

    override fun get(): AuthenticationDatabase {
        cachedDatabase?.let { return it }

        val database = AuthenticationDatabase(
            driver = sqlDriverManager.get(),
        )

        cachedDatabase = database

        return database
    }

    override fun close() {
        // TODO: IDK about this. Does every database manager handle closing the SqlDriverManager? Or should I lift this up?
        sqlDriverManager.close()
    }
}
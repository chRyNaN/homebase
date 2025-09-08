package codes.chriskeenan.home.server.backend.feature.auth.data.db

import codes.chriskeenan.home.server.backend.core.data.db.DatabaseManager
import codes.chriskeenan.home.server.backend.core.data.db.SqlDriverManager
import me.tatarka.inject.annotations.Inject

internal class AuthDatabaseManager @Inject internal constructor(
    private val sqlDriverManager: SqlDriverManager,
) : DatabaseManager<AuthDatabase> {

    private var cachedDatabase: AuthDatabase? = null

    override fun get(): AuthDatabase {
        cachedDatabase?.let { return it }

        val database = AuthDatabase(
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
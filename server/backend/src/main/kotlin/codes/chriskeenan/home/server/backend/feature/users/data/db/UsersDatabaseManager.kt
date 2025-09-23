package codes.chriskeenan.home.server.backend.feature.users.data.db

import codes.chriskeenan.home.server.backend.app.di.scope.BackendApplicationScoped
import codes.chriskeenan.home.server.backend.core.data.db.DatabaseManager
import codes.chriskeenan.home.server.backend.core.data.db.adapter.DatabaseAdapter
import codes.chriskeenan.home.server.backend.core.data.db.adapter.jsonElementAsString
import codes.chriskeenan.home.server.backend.core.data.db.driver.SqlDriverProvider
import me.tatarka.inject.annotations.Inject

@BackendApplicationScoped
internal class UsersDatabaseManager @Inject internal constructor(
    private val sqlDriverProvider: SqlDriverProvider,
) : DatabaseManager<UsersDatabase> {

    private var cachedDatabase: UsersDatabase? = null

    override fun get(): UsersDatabase {
        cachedDatabase?.let { return it }

        val database = UsersDatabase(
            driver = sqlDriverProvider.get(),
            usersAdapter = Users.Adapter(
                traits_jsonAdapter = DatabaseAdapter.jsonElementAsString()
            )
        )

        cachedDatabase = database

        return database
    }

    override fun close() {
        cachedDatabase = null
    }
}
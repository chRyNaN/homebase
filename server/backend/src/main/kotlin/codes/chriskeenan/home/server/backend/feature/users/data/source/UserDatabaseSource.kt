package codes.chriskeenan.home.server.backend.feature.users.data.source

import codes.chriskeenan.home.server.backend.feature.users.data.db.UsersDatabaseManager
import codes.chriskeenan.home.server.backend.feature.users.domain.model.SearchUsersFilters
import codes.chriskeenan.home.server.backend.feature.users.domain.model.User
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserPage
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UsersSorting
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserRepository
import codes.chriskeenan.home.shared.contract.pagination.Cursor
import codes.chriskeenan.home.shared.contract.pagination.Direction
import me.tatarka.inject.annotations.Inject

internal class UserDatabaseSource @Inject internal constructor(
    private val usersDatabaseManager: UsersDatabaseManager,
) : UserRepository {

    override suspend fun count(): Long {
        TODO("Not yet implemented")
    }

    override suspend fun get(id: String): User? {
        TODO("Not yet implemented")
    }

    override suspend fun getByUsername(username: String): User? {
        TODO("Not yet implemented")
    }

    override suspend fun getByAlias(
        localPart: String,
        host: String?
    ): User? {
        TODO("Not yet implemented")
    }

    override suspend fun getPage(
        sorting: UsersSorting?,
        cursor: Cursor?,
        direction: Direction,
        count: UInt
    ): UserPage {
        TODO("Not yet implemented")
    }

    override suspend fun search(
        query: String,
        filters: SearchUsersFilters?,
        sorting: UsersSorting?,
        cursor: Cursor?,
        direction: Direction,
        count: UInt
    ): UserPage {
        TODO("Not yet implemented")
    }

    override suspend fun create(user: User): User {
        TODO("Not yet implemented")
    }

    override suspend fun update(user: User): User? {
        TODO("Not yet implemented")
    }

    override suspend fun delete(id: String): Boolean {
        TODO("Not yet implemented")
    }
}
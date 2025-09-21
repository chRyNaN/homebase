package codes.chriskeenan.home.server.backend.feature.users.domain.repository

import codes.chriskeenan.home.server.backend.feature.users.domain.model.SearchUsersFilters
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UsersSorting
import codes.chriskeenan.home.server.backend.feature.users.domain.model.User
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserPage
import codes.chriskeenan.home.shared.contract.pagination.Cursor
import codes.chriskeenan.home.shared.contract.pagination.Direction

public interface UserRepository {

    public suspend fun count(): Long

    public suspend fun get(id: String): User?

    public suspend fun getByUsername(
        username: String,
    ): User?

    public suspend fun getByAlias(
        localPart: String,
        host: String? = null
    ): User?

    public suspend fun getPage(
        sorting: UsersSorting? = null,
        cursor: Cursor? = null,
        direction: Direction = Direction.After,
        count: UInt = 25u,
    ): UserPage

    public suspend fun search(
        query: String,
        filters: SearchUsersFilters? = null,
        sorting: UsersSorting? = null,
        cursor: Cursor? = null,
        direction: Direction = Direction.After,
        count: UInt = 25u,
    ): UserPage

    public suspend fun create(user: User): User

    public suspend fun update(user: User): User?

    public suspend fun delete(id: String): Boolean

    public companion object
}
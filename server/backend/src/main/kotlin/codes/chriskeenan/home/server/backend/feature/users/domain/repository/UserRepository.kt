package codes.chriskeenan.home.server.backend.feature.users.domain.repository

import codes.chriskeenan.home.server.backend.feature.users.domain.model.User
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserAlias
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
        cursor: Cursor? = null,
        direction: Direction = Direction.After,
        count: UInt = 25u,
    ): UserPage

    public suspend fun search(
        query: String,
        cursor: Cursor? = null,
        direction: Direction = Direction.After,
        count: UInt = 25u,
    ): UserPage

    public suspend fun getAlias(
        localPart: String,
        host: String? = null
    ): UserAlias?

    public suspend fun getAliases(userId: String): List<UserAlias>

    public suspend fun create(user: User): User

    public suspend fun update(user: User): User?

    public suspend fun delete(id: String): Boolean

    public suspend fun createAlias(alias: UserAlias): UserAlias

    public suspend fun updateAlias(alias: UserAlias): UserAlias?

    public suspend fun deleteAlias(id: String): Boolean

    public companion object
}
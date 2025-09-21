package codes.chriskeenan.home.server.backend.feature.users.domain.repository

import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserAlias

public interface UserAliasRepository {

    public suspend fun get(
        localPart: String,
        host: String? = null
    ): UserAlias?

    public suspend fun getAll(userId: String): List<UserAlias>

    public suspend fun getAll(
        userIds: Set<String>
    ): Map<String, List<UserAlias>>

    public suspend fun create(alias: UserAlias): UserAlias

    public suspend fun update(alias: UserAlias): UserAlias?

    public suspend fun delete(id: String): Boolean

    public companion object
}
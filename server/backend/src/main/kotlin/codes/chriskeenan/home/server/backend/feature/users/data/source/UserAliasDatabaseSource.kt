package codes.chriskeenan.home.server.backend.feature.users.data.source

import codes.chriskeenan.home.server.backend.feature.users.data.db.UsersDatabaseManager
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserAlias
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserAliasRepository
import me.tatarka.inject.annotations.Inject

internal class UserAliasDatabaseSource @Inject internal constructor(
    private val usersDatabaseManager: UsersDatabaseManager,
) : UserAliasRepository {

    override suspend fun get(
        localPart: String,
        host: String?
    ): UserAlias? {
        TODO("Not yet implemented")
    }

    override suspend fun getAll(userId: String): List<UserAlias> {
        TODO("Not yet implemented")
    }

    override suspend fun getAll(userIds: Set<String>): Map<String, List<UserAlias>> {
        TODO("Not yet implemented")
    }

    override suspend fun create(alias: UserAlias): UserAlias {
        TODO("Not yet implemented")
    }

    override suspend fun update(alias: UserAlias): UserAlias? {
        TODO("Not yet implemented")
    }

    override suspend fun delete(id: String): Boolean {
        TODO("Not yet implemented")
    }
}
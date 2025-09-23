package codes.chriskeenan.home.server.backend.feature.users.data.source

import codes.chriskeenan.home.server.backend.feature.users.data.db.UsersDatabaseManager
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserStatus
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserStatusRepository
import me.tatarka.inject.annotations.Inject
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
internal class UserStatusDatabaseSource @Inject internal constructor(
    private val usersDatabaseManager: UsersDatabaseManager,
) : UserStatusRepository {

    override suspend fun get(
        userId: String,
        at: Instant
    ): UserStatus? {
        TODO("Not yet implemented")
    }

    override suspend fun getAll(
        userIds: Set<String>,
        at: Instant
    ): Map<String, UserStatus?> {
        TODO("Not yet implemented")
    }

    override suspend fun set(
        userId: String,
        status: UserStatus?
    ): UserStatus? {
        TODO("Not yet implemented")
    }

    override suspend fun delete(userId: String): Boolean {
        TODO("Not yet implemented")
    }
}
package codes.chriskeenan.home.server.backend.feature.users.data.source

import codes.chriskeenan.home.server.backend.feature.users.data.db.UsersDatabaseManager
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserImportantEvent
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserImportantEventRepository
import me.tatarka.inject.annotations.Inject

internal class UserImportantEventDatabaseSource @Inject internal constructor(
    private val usersDatabaseManager: UsersDatabaseManager,
) : UserImportantEventRepository {

    override suspend fun get(id: String): UserImportantEvent? {
        TODO("Not yet implemented")
    }

    override suspend fun getAll(userId: String): List<UserImportantEvent> {
        TODO("Not yet implemented")
    }

    override suspend fun getAll(userIds: Set<String>): Map<String, List<UserImportantEvent>> {
        TODO("Not yet implemented")
    }

    override suspend fun create(event: UserImportantEvent): UserImportantEvent {
        TODO("Not yet implemented")
    }

    override suspend fun update(event: UserImportantEvent): UserImportantEvent? {
        TODO("Not yet implemented")
    }

    override suspend fun delete(id: String): Boolean {
        TODO("Not yet implemented")
    }
}
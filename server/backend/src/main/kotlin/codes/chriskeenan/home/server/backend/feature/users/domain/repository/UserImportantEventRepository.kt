package codes.chriskeenan.home.server.backend.feature.users.domain.repository

import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserImportantEvent

public interface UserImportantEventRepository {

    public suspend fun get(id: String): UserImportantEvent?

    public suspend fun getAll(
        userId: String
    ): List<UserImportantEvent>

    public suspend fun getAll(
        userIds: Set<String>
    ): Map<String, List<UserImportantEvent>>

    public suspend fun create(event: UserImportantEvent): UserImportantEvent

    public suspend fun update(event: UserImportantEvent): UserImportantEvent?

    public suspend fun delete(id: String): Boolean

    public companion object
}
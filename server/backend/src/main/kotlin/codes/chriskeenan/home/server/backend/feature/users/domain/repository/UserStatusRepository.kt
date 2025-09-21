package codes.chriskeenan.home.server.backend.feature.users.domain.repository

import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserStatus
import kotlin.time.Clock
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

public interface UserStatusRepository {

    @OptIn(ExperimentalTime::class)
    public suspend fun get(
        userId: String,
        at: Instant = Clock.System.now(),
    ): UserStatus?

    @OptIn(ExperimentalTime::class)
    public suspend fun getAll(
        userIds: Set<String>,
        at: Instant = Clock.System.now(),
    ): Map<String, UserStatus?>

    public suspend fun set(
        userId: String,
        status: UserStatus?,
    ): UserStatus?

    public suspend fun delete(userId: String): Boolean

    public companion object
}
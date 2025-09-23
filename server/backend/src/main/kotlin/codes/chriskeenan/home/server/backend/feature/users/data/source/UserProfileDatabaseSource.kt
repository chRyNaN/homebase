package codes.chriskeenan.home.server.backend.feature.users.data.source

import codes.chriskeenan.home.server.backend.feature.users.data.db.UsersDatabaseManager
import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserProfileRepository
import me.tatarka.inject.annotations.Inject

internal class UserProfileDatabaseSource @Inject internal constructor(
    private val usersDatabaseManager: UsersDatabaseManager,
) : UserProfileRepository {
}
package codes.chriskeenan.home.server.backend.feature.users.domain.service

import codes.chriskeenan.home.server.backend.feature.users.domain.model.User
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserInclude

public interface UserService {

    public suspend fun get(
        id: String,
        includes: Set<UserInclude> = emptySet(),
    ): User?

    public companion object
}
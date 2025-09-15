package codes.chriskeenan.home.server.backend.feature.users.domain.repository

import codes.chriskeenan.home.server.backend.feature.users.domain.model.User
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserAlias

public interface UserRepository {

    public suspend fun getUserByUsername(
        username: String,
    ): User?

    public suspend fun getAlias(
        localPart: String,
        host: String? = null
    ): UserAlias?
}
package codes.chriskeenan.home.server.backend.feature.users.data.repository

import codes.chriskeenan.home.server.backend.feature.users.data.model.User
import codes.chriskeenan.home.server.backend.feature.users.data.model.UserAlias

public interface UserRepository {

    public suspend fun getUserByUsername(
        username: String,
    ): User?

    public suspend fun getAlias(
        localPart: String,
        host: String? = null
    ): UserAlias?
}
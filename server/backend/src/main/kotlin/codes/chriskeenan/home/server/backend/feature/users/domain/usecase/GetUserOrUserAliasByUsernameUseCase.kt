package codes.chriskeenan.home.server.backend.feature.users.domain.usecase

import codes.chriskeenan.home.server.backend.feature.users.domain.repository.UserRepository
import codes.chriskeenan.home.server.backend.feature.users.domain.model.UserOrUserAlias
import me.tatarka.inject.annotations.Inject

public class GetUserOrUserAliasByUsernameUseCase @Inject public constructor(
    private val userRepository: UserRepository,
) {

    public suspend operator fun invoke(
        localPart: String,
        host: String? = null,
    ): UserOrUserAlias? {
        userRepository.getByUsername(username = localPart)?.let { user ->
            return UserOrUserAlias.User(user)
        }

        TODO()

        /* FIXME:
        return userRepository.getAlias(localPart = localPart, host = host)?.let { alias ->
            UserOrUserAlias.UserAlias(alias)
        }*/
    }
}
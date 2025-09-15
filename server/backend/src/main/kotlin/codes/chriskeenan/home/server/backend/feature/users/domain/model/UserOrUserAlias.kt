package codes.chriskeenan.home.server.backend.feature.users.domain.model

public sealed interface UserOrUserAlias {

    public val value: Any

    public data class User public constructor(
        override val value: codes.chriskeenan.home.server.backend.feature.users.domain.model.User,
    ) : UserOrUserAlias

    public data class UserAlias public constructor(
        override val value: codes.chriskeenan.home.server.backend.feature.users.domain.model.UserAlias,
    ) : UserOrUserAlias
}
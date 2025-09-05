package codes.chriskeenan.home.server.backend.feature.users.domain.usecase

import me.tatarka.inject.annotations.Inject

public class GetUserProfileLinkUseCase @Inject public constructor() {

    public operator fun invoke(
        hostUri: String,
        username: String
    ): String = "${hostUri.removeSuffix("/")}/@$username"
}
package codes.chriskeenan.home.server.frontend.feature.auth

import codes.chriskeenan.home.server.frontend.navigation.FrontendDestination
import kotlinx.serialization.Serializable

@Serializable
public sealed class AuthDestination : FrontendDestination {

    @Serializable
    public object Graph : AuthDestination()
}

@Serializable
public data object SignInDestination : AuthDestination()

@Serializable
public data object SignUpDestination : AuthDestination()

@Serializable
public data object VerifyDestination : AuthDestination()

@Serializable
public data object ConsentDestination : AuthDestination()
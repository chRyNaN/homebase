package codes.chriskeenan.home.server.frontend.feature.auth

import codes.chriskeenan.home.server.frontend.navigation.FrontendDestination
import kotlinx.serialization.Serializable

@Serializable
public sealed class AuthDestination : FrontendDestination

@Serializable
public data object SignIn : AuthDestination()

@Serializable
public data object SignUp : AuthDestination()

@Serializable
public data object Verify : AuthDestination()
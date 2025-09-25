package codes.chriskeenan.home.server.backend.feature.authentication.api.session

import kotlinx.serialization.Serializable


@Serializable
public sealed class AuthenticationSession {

    public companion object {

        public const val HEADER: String = "AuthenticationSession"
    }
}
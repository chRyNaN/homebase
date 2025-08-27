package codes.chriskeenan.home.client.app.shared.core.data.network

public sealed interface Authorization {

    @JvmInline
    public value class Bearer internal constructor(
        public val value: String
    ) : Authorization

    public companion object {

        @Suppress("ConstPropertyName")
        public const val Header: String = "Authorization"
    }
}

public fun bearerAuth(token: String): Authorization.Bearer {
    require(token.isNotBlank()) { "Token cannot be blank" }
    return Authorization.Bearer(value = "Bearer $token")
}
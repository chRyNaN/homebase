package codes.chriskeenan.home.client.app.shared.core.data.network

public fun interface AuthorizationTokenProvider {

    public suspend fun get(): String?
}
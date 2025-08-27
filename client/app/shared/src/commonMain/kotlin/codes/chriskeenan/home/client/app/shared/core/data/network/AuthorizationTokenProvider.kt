package codes.chriskeenan.home.client.app.shared.core.data.network

import codes.chriskeenan.home.client.app.shared.core.data.store.AuthorizationTokenStore
import me.tatarka.inject.annotations.Inject

public fun interface AuthorizationTokenProvider {

    public suspend fun get(): String?
}

public class DefaultAuthorizationTokenProvider @Inject public constructor(
    private val authorizationTokenStore: AuthorizationTokenStore
) : AuthorizationTokenProvider {

    override suspend fun get(): String? = authorizationTokenStore.authorizationToken.get()
}
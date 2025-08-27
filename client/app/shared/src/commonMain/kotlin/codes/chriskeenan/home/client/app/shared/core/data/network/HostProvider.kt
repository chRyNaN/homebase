package codes.chriskeenan.home.client.app.shared.core.data.network

import codes.chriskeenan.home.client.app.shared.core.data.store.HostStore
import me.tatarka.inject.annotations.Inject

public fun interface HostProvider {
    public suspend fun get(): String
}

// FIXME
public class DefaultHostProvider @Inject public constructor(
    private val hostStore: HostStore
) : HostProvider {

    override suspend fun get(): String = hostStore.host.get() ?: error("No host provided")
}
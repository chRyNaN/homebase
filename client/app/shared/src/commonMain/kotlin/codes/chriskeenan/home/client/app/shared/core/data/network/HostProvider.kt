package codes.chriskeenan.home.client.app.shared.core.data.network

import me.tatarka.inject.annotations.Inject

public fun interface HostProvider {
    public suspend fun get(): String
}

// FIXME
public class DefaultHostProvider @Inject public constructor() : HostProvider {
    override suspend fun get(): String = "home.chriskeenan.codes"
}
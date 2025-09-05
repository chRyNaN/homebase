package codes.chriskeenan.home.server.backend.core.data

import me.tatarka.inject.annotations.Inject

public fun interface HostProvider {

    public suspend fun get(): String

    public companion object
}

internal class DefaultHostProvider @Inject internal constructor() : HostProvider {
    override suspend fun get(): String = "home.example.com"
}
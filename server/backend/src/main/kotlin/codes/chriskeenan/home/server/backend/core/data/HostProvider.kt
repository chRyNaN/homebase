package codes.chriskeenan.home.server.backend.core.data

import me.tatarka.inject.annotations.Inject
import java.net.URI

public fun interface HostProvider {

    public suspend fun get(): URI

    public companion object
}

internal class DefaultHostProvider @Inject internal constructor() : HostProvider {
    override suspend fun get(): URI = URI.create("https://home.example.com")
}
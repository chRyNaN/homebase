package codes.chriskeenan.home.server.backend.core.data

import me.tatarka.inject.annotations.Inject

public interface ServerAppInfoProvider {

    public val id: String

    public val name: String

    public val description: String? get() = null

    public val version: String

    public val protocol: String
}

internal class DefaultServerAppInfoProvider @Inject internal constructor() : ServerAppInfoProvider {
    override val id: String = "codes.chriskeenan.home.server.backend"
    override val name: String = "Home Base"
    override val version: String = "1.0.0"
    override val protocol: String = "homebase"
}
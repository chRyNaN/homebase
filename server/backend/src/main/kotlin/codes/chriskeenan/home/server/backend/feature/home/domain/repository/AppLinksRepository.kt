package codes.chriskeenan.home.server.backend.feature.home.domain.repository

import codes.chriskeenan.home.server.backend.feature.home.domain.model.AppLinks

public interface AppLinksRepository {

    public suspend fun get(): AppLinks?

    public companion object
}
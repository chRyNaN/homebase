package codes.chriskeenan.home.server.backend.feature.home.data.source

import codes.chriskeenan.home.server.backend.app.config.AppConfig
import codes.chriskeenan.home.server.backend.feature.home.domain.model.AppLinks
import codes.chriskeenan.home.server.backend.feature.home.domain.repository.AppLinksRepository
import me.tatarka.inject.annotations.Inject

internal class AppLinksConfigSource @Inject internal constructor(
    private val appConfigLoader: AppConfig.Loader,
) : AppLinksRepository {

    override suspend fun get(): AppLinks? =
        appConfigLoader.load().client?.appLinks
}
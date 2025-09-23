package codes.chriskeenan.home.server.backend.feature.home.data.source

import codes.chriskeenan.home.server.backend.feature.home.domain.model.AppLinks
import codes.chriskeenan.home.server.backend.feature.home.domain.repository.AppLinksRepository
import me.tatarka.inject.annotations.Inject

internal class AppLinksSource @Inject internal constructor(
    private val configSource: AppLinksConfigSource,
    private val defaultsSource: AppLinksDefaultsSource
) : AppLinksRepository {

    override suspend fun get(): AppLinks =
        configSource.get() ?: defaultsSource.get()
}
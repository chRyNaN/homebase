package codes.chriskeenan.home.server.backend.feature.home.di

import codes.chriskeenan.home.server.backend.app.di.dependency.BackendApplicationDependencies
import codes.chriskeenan.home.server.backend.app.di.component.BackendFeatureComponent
import codes.chriskeenan.home.server.backend.app.plugin.applicationDependencies
import codes.chriskeenan.home.server.backend.feature.home.HomeFeature
import codes.chriskeenan.home.server.backend.feature.home.create
import codes.chriskeenan.home.server.backend.feature.home.data.source.AppLinksSource
import codes.chriskeenan.home.server.backend.feature.home.domain.repository.AppLinksRepository
import io.ktor.server.application.Application
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@Component
@HomeFeatureScoped
internal abstract class HomeFeatureComponent internal constructor(
    @Component internal val applicationDependencies: BackendApplicationDependencies
) : BackendFeatureComponent<HomeFeature>() {

    abstract override val feature: HomeFeature

    @Provides
    @HomeFeatureScoped
    internal fun provideAppLinksRepository(source: AppLinksSource): AppLinksRepository = source

    internal companion object
}

internal fun HomeFeatureComponent.Companion.create(
    application: Application
): HomeFeatureComponent = HomeFeatureComponent::class.create(
    applicationDependencies = application.applicationDependencies
)
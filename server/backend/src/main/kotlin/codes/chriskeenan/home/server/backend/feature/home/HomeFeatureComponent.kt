package codes.chriskeenan.home.server.backend.feature.home

import codes.chriskeenan.home.server.backend.app.di.dependency.ApplicationDependencies
import codes.chriskeenan.home.server.backend.app.di.component.FeatureComponent
import codes.chriskeenan.home.server.backend.app.di.scope.FeatureScoped
import codes.chriskeenan.home.server.backend.app.plugin.applicationDependencies
import codes.chriskeenan.home.server.backend.feature.home.data.source.AppLinksSource
import codes.chriskeenan.home.server.backend.feature.home.domain.repository.AppLinksRepository
import io.ktor.server.application.Application
import me.tatarka.inject.annotations.Component
import me.tatarka.inject.annotations.Provides

@Component
@FeatureScoped
internal abstract class HomeFeatureComponent internal constructor(
    @Component internal val applicationDependencies: ApplicationDependencies
) : FeatureComponent<HomeFeature>() {

    abstract override val feature: HomeFeature

    @Provides
    @FeatureScoped
    internal fun provideAppLinksRepository(source: AppLinksSource): AppLinksRepository = source

    internal companion object
}

internal fun HomeFeatureComponent.Companion.create(
    application: Application
): HomeFeatureComponent = HomeFeatureComponent::class.create(
    applicationDependencies = application.applicationDependencies
)
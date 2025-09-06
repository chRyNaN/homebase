package codes.chriskeenan.home.server.backend.feature.home

import codes.chriskeenan.home.server.backend.app.di.ApplicationDependencies
import codes.chriskeenan.home.server.backend.app.di.FeatureComponent
import codes.chriskeenan.home.server.backend.app.di.FeatureScoped
import codes.chriskeenan.home.server.backend.feature.auth.create
import codes.chriskeenan.home.server.backend.app.plugin.applicationDependencies
import io.ktor.server.application.Application
import me.tatarka.inject.annotations.Component

@Component
@FeatureScoped
internal abstract class HomeFeatureComponent internal constructor(
    @Component internal val applicationDependencies: ApplicationDependencies
) : FeatureComponent<HomeFeature>() {

    abstract override val feature: HomeFeature

    internal companion object
}

internal fun HomeFeatureComponent.Companion.create(
    application: Application
): HomeFeatureComponent = HomeFeatureComponent::class.create(
    applicationDependencies = application.applicationDependencies
)
package codes.chriskeenan.home.server.backend.app.di.component

import codes.chriskeenan.home.server.backend.app.di.dependency.FeatureDependencies
import codes.chriskeenan.home.server.backend.app.di.scope.FeatureScoped

@FeatureScoped
internal abstract class FeatureComponent<Feature> : BaseComponent(),
    FeatureDependencies<Feature> {

    companion object
}
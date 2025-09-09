package codes.chriskeenan.home.server.backend.app.di.component

import codes.chriskeenan.home.server.backend.app.di.dependency.FeatureDependencies
import codes.chriskeenan.home.server.backend.app.di.scope.FeatureScoped

@FeatureScoped
public abstract class FeatureComponent<Feature> : FeatureDependencies<Feature> {

    public companion object
}
package codes.chriskeenan.home.server.backend.app.di.component

import codes.chriskeenan.home.server.backend.app.di.dependency.BackendFeatureDependencies
import codes.chriskeenan.home.server.backend.app.di.scope.BackendFeatureScoped

@BackendFeatureScoped
internal abstract class BackendFeatureComponent<Feature> : BaseBackendComponent(),
    BackendFeatureDependencies<Feature> {

    companion object
}
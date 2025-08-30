package codes.chriskeenan.home.server.backend.di

@FeatureScoped
public abstract class FeatureComponent<Feature> : FeatureDependencies<Feature> {

    public companion object
}
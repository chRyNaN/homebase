package codes.chriskeenan.home.server.backend.app.di.dependency

public interface FeatureDependencies<Feature> : Dependencies {

    public val feature: Feature

    public companion object
}
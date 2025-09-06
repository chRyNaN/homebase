package codes.chriskeenan.home.server.backend.app.di

public interface FeatureDependencies<Feature> : Dependencies {

    public val feature: Feature

    public companion object
}
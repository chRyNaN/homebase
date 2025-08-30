package codes.chriskeenan.home.server.backend.di

public interface FeatureDependencies<Feature> : Dependencies {

    public val feature: Feature

    public companion object
}
package codes.chriskeenan.home.app.server.di

public interface FeatureDependencies<Feature> : Dependencies {

    public val feature: Feature

    public companion object
}
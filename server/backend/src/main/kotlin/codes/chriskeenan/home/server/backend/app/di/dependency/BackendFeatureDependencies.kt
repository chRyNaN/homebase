package codes.chriskeenan.home.server.backend.app.di.dependency

public interface BackendFeatureDependencies<Feature> : BackendDependencies {

    public val feature: Feature

    public companion object
}
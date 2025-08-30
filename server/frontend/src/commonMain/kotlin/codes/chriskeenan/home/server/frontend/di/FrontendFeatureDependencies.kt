package codes.chriskeenan.home.server.frontend.di

public interface FrontendFeatureDependencies<ViewModelFactory> : FrontendDependencies {

    public val viewModelFactory: ViewModelFactory

    public companion object
}
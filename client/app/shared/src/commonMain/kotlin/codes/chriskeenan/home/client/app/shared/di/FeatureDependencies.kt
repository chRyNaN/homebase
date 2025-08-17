package codes.chriskeenan.home.client.app.shared.di

public interface FeatureDependencies<ViewModelFactory> : Dependencies {

    public val viewModelFactory: ViewModelFactory

    public companion object
}
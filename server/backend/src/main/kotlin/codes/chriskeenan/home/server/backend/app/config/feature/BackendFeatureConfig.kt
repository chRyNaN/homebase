package codes.chriskeenan.home.server.backend.app.config.feature

@Suppress("RedundantVisibilityModifier")
public sealed class BackendFeatureConfig private constructor() {

    public sealed class Required protected constructor() : BackendFeatureConfig()

    public sealed class Optional protected constructor() : BackendFeatureConfig() {

        public abstract val enabled: Boolean
    }
}
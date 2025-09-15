package codes.chriskeenan.home.server.backend.app.config.feature

@Suppress("RedundantVisibilityModifier")
public sealed class FeatureConfig private constructor() {

    public sealed class Required protected constructor() : FeatureConfig()

    public sealed class Optional protected constructor() : FeatureConfig() {

        public abstract val enabled: Boolean
    }
}
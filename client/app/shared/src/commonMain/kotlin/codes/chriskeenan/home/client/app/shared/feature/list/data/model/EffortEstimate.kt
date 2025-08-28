package codes.chriskeenan.home.client.app.shared.feature.list.data.model

import kotlin.time.Duration

public sealed interface EffortEstimate {

    // Optional confidence from 0.0 to 1.0; null if not provided.
    public val confidence: Double?
    public val note: String?

    public data class PointsEstimate(
        override val confidence: Double? = null,
        override val note: String? = null,
        public val points: Double,
    ) : EffortEstimate


    public data class TimeEstimate(
        override val confidence: Double? = null,
        override val note: String? = null,
        public val duration: Duration,
    ) : EffortEstimate

    public data class TierEstimate(
        override val confidence: Double? = null,
        override val note: String? = null,
        public val tier: EffortTier,
    ) : EffortEstimate
}
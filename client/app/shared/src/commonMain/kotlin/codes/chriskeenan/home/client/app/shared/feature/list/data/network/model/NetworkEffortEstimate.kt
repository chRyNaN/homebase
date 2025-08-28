package codes.chriskeenan.home.client.app.shared.feature.list.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.time.Duration

@Serializable
public sealed interface NetworkEffortEstimate {

    // Optional confidence from 0.0 to 1.0; null if not provided.
    public val confidence: Double?
    public val note: String?

    @Serializable
    @SerialName("points")
    public data class PointsEstimate(
        @SerialName("confidence") override val confidence: Double? = null,
        @SerialName("note") override val note: String? = null,
        @SerialName("points") public val points: Double,
    ) : NetworkEffortEstimate

    @Serializable
    @SerialName("time")
    public data class TimeEstimate(
        @SerialName("confidence") override val confidence: Double? = null,
        @SerialName("note") override val note: String? = null,
        @SerialName("duration") public val duration: Duration,
    ) : NetworkEffortEstimate

    @Serializable
    @SerialName("tier")
    public data class TierEstimate(
        @SerialName("confidence") override val confidence: Double? = null,
        @SerialName("note") override val note: String? = null,
        @SerialName("tier") public val tier: NetworkEffortTier,
    ) : NetworkEffortEstimate
}
package codes.chriskeenan.home.server.backend.integration.adguard.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * The single interval within a day.  It begins at the `start` and ends before the `end`.
 *
 * @param [start] The number of milliseconds elapsed from the start of a day. It must be less than `end` and is expected to be rounded to minutes. So the maximum value is `86340000` (23 hours and 59 minutes).
 *
 * @param [end] The number of milliseconds elapsed from the start of a day. It is expected to be rounded to minutes. The maximum value is `86400000` (24 hours).
 */
@Serializable
public data class DayRange public constructor(
    @SerialName(value = "start") public val start: Double? = null,
    @SerialName(value = "end") public val end: Double? = null
)
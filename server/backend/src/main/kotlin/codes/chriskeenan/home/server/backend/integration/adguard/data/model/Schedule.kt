package codes.chriskeenan.home.server.backend.integration.adguard.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public data class Schedule public constructor(
    /* Time zone name according to IANA time zone database.  For example `Europe/Brussels`.  `Local` represents the system's local time zone.  */
    @SerialName(value = "time_zone") public val timeZone: String? = null,
    @SerialName(value = "sun") public val sun: codes.chriskeenan.home.server.backend.integration.adguard.data.model.DayRange? = null,
    @SerialName(value = "mon") public val mon: codes.chriskeenan.home.server.backend.integration.adguard.data.model.DayRange? = null,
    @SerialName(value = "tue") public val tue: codes.chriskeenan.home.server.backend.integration.adguard.data.model.DayRange? = null,
    @SerialName(value = "wed") public val wed: codes.chriskeenan.home.server.backend.integration.adguard.data.model.DayRange? = null,
    @SerialName(value = "thu") public val thu: codes.chriskeenan.home.server.backend.integration.adguard.data.model.DayRange? = null,
    @SerialName(value = "fri") public val fri: codes.chriskeenan.home.server.backend.integration.adguard.data.model.DayRange? = null,
    @SerialName(value = "sat") public val sat: codes.chriskeenan.home.server.backend.integration.adguard.data.model.DayRange? = null
)
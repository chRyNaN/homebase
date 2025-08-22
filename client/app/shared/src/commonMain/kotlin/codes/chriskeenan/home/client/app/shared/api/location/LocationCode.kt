package codes.chriskeenan.home.client.app.shared.api.location

import kotlinx.serialization.Serializable
import kotlin.jvm.JvmInline

/**
 * Represents an [ISO 3166-1 Alpha 2](https://en.wikipedia.org/wiki/ISO_3166-1) country code value or an
 * [ISO 3166-2](https://en.wikipedia.org/wiki/ISO_3166-2) region (ex: US State) code value.
 *
 * @property [value] The actual [String] ISO 3166-1 Alpha 2 or ISO 3166-2 code [String] value.
 */
@JvmInline
@Serializable
public value class LocationCode(
    public val value: String
)
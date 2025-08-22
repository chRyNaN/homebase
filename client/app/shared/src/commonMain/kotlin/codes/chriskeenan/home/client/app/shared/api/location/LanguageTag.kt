package codes.chriskeenan.home.client.app.shared.api.location

import kotlinx.serialization.Serializable
import kotlin.jvm.JvmInline

/**
 * Represents an IETF BCP 47 language tag.
 *
 * @property [value] The actual [String] IETF BCP 47 language tag value. Note that this can be a
 * subtag like "en", or the full tag like "en-US".
 *
 * @see [IETF BCP 47 language tags](https://en.wikipedia.org/wiki/IETF_language_tag)
 */
@JvmInline
@Serializable
public value class LanguageTag public constructor(
    public val value: String
)
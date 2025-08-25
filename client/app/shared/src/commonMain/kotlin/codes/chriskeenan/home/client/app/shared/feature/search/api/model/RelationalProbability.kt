package codes.chriskeenan.home.client.app.shared.feature.search.api.model

import kotlinx.serialization.Serializable
import kotlin.jvm.JvmInline

/**
 * The probability value that this relates to the query that was entered.
 */
@JvmInline
@Serializable
public value class RelationalProbability public constructor(
    public val value: Float
)
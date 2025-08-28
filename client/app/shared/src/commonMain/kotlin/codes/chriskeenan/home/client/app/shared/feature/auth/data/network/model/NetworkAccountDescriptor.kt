package codes.chriskeenan.home.client.app.shared.feature.auth.data.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * An account identifier that is used during the authentication process, for example, an email,
 * phone number, or username. This component distinguishes the account that is to be used for
 * authentication.
 */
@Serializable
public sealed interface AccountDescriptor {

    public val value: String

    @JvmInline
    @Serializable
    @SerialName(value = "email")
    public value class Email public constructor(
        @SerialName(value = "value") public override val value: String
    ) : AccountDescriptor

    @JvmInline
    @Serializable
    @SerialName(value = "username")
    public value class Username public constructor(
        @SerialName(value = "value") public override val value: String
    ) : AccountDescriptor
}
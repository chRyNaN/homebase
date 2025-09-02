package codes.chriskeenan.home.server.backend.feature.auth.data

import com.yubico.webauthn.CredentialRepository
import com.yubico.webauthn.RegisteredCredential
import com.yubico.webauthn.data.ByteArray
import com.yubico.webauthn.data.PublicKeyCredentialDescriptor
import me.tatarka.inject.annotations.Inject
import java.util.Optional

internal class DefaultWebAuthnCredentialRepository @Inject internal constructor(

) : CredentialRepository {
    override fun getCredentialIdsForUsername(username: String): Set<PublicKeyCredentialDescriptor> {
        TODO("Not yet implemented")
    }

    override fun getUserHandleForUsername(username: String): Optional<ByteArray> {
        TODO("Not yet implemented")
    }

    override fun getUsernameForUserHandle(userHandle: ByteArray): Optional<String> {
        TODO("Not yet implemented")
    }

    override fun lookup(
        credentialId: ByteArray,
        userHandle: ByteArray
    ): Optional<RegisteredCredential> {
        TODO("Not yet implemented")
    }

    override fun lookupAll(credentialId: ByteArray): Set<RegisteredCredential> {
        TODO("Not yet implemented")
    }
}
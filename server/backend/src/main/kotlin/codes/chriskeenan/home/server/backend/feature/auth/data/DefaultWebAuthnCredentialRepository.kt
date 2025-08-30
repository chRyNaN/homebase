package codes.chriskeenan.home.server.backend.feature.auth.data

import com.yubico.webauthn.CredentialRepository
import com.yubico.webauthn.RegisteredCredential
import com.yubico.webauthn.data.ByteArray
import com.yubico.webauthn.data.PublicKeyCredentialDescriptor
import me.tatarka.inject.annotations.Inject
import java.util.Optional

internal class DefaultWebAuthnCredentialRepository @Inject internal constructor(

) : CredentialRepository {
    override fun getCredentialIdsForUsername(p0: String?): Set<PublicKeyCredentialDescriptor?>? {
        TODO("Not yet implemented")
    }

    override fun getUserHandleForUsername(p0: String?): Optional<ByteArray?> {
        TODO("Not yet implemented")
    }

    override fun getUsernameForUserHandle(p0: ByteArray?): Optional<String?> {
        TODO("Not yet implemented")
    }

    override fun lookup(
        p0: ByteArray?,
        p1: ByteArray?
    ): Optional<RegisteredCredential?>? {
        TODO("Not yet implemented")
    }

    override fun lookupAll(p0: ByteArray?): Set<RegisteredCredential?> {
        TODO("Not yet implemented")
    }
}
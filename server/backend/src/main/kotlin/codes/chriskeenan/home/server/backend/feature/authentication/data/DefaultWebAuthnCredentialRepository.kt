package codes.chriskeenan.home.server.backend.feature.authentication.data

import codes.chriskeenan.home.server.backend.feature.authentication.domain.model.WebAuthnCredential
import codes.chriskeenan.home.server.backend.feature.authentication.domain.repository.WebAuthnCredentialRepository
import codes.chriskeenan.home.shared.port.runtime.fromByteArrayOrNull
import com.yubico.webauthn.CredentialRepository
import com.yubico.webauthn.RegisteredCredential
import com.yubico.webauthn.data.AuthenticatorTransport
import com.yubico.webauthn.data.ByteArray
import com.yubico.webauthn.data.PublicKeyCredentialDescriptor
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import me.tatarka.inject.annotations.Inject
import java.util.Optional
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
internal class DefaultWebAuthnCredentialRepository @Inject internal constructor(
    private val repository: WebAuthnCredentialRepository,
    private val dispatcher: CoroutineDispatcher = Dispatchers.Default,
) : CredentialRepository {

    override fun getCredentialIdsForUsername(username: String): Set<PublicKeyCredentialDescriptor> =
        runBlocking(dispatcher) {
            repository.getCredentialIdsForUsername(username).map { row ->
                PublicKeyCredentialDescriptor.builder()
                    .id(ByteArray(row.credentialId))
                    .transports(Optional.of(row.transports.toTransportSet()))
                    .build()
            }.toSet()
        }

    override fun getUserHandleForUsername(username: String): Optional<ByteArray> =
        runBlocking(dispatcher) {
            val userId = repository.getUserIdByUsername(username) ?: return@runBlocking Optional.empty()
            Optional.of(ByteArray(Uuid.parse(userId).toByteArray()))
        }

    override fun getUsernameForUserHandle(userHandle: ByteArray): Optional<String> =
        runBlocking(dispatcher) {
            val userId = Uuid.fromByteArrayOrNull(userHandle.bytes) ?: return@runBlocking Optional.empty()
            Optional.ofNullable(repository.getUsernameByUserId(userId.toHexString()))
        }

    override fun lookup(
        credentialId: ByteArray,
        userHandle: ByteArray
    ): Optional<RegisteredCredential> =
        runBlocking(dispatcher) {
            val userId = Uuid.fromByteArrayOrNull(userHandle.bytes) ?: return@runBlocking Optional.empty()
            val credential = repository.getByCredentialIdAndUserId(
                credentialId = credentialId.bytes,
                userId = userId.toHexString()
            ) ?: return@runBlocking Optional.empty()
            Optional.of(credential.toRegisteredCredential())
        }

    override fun lookupAll(credentialId: ByteArray): Set<RegisteredCredential> = runBlocking(dispatcher) {
        repository.getByCredentialId(credentialId.bytes).map {
            it.toRegisteredCredential()
        }.toSet()
    }

    private fun WebAuthnCredential.toRegisteredCredential(): RegisteredCredential =
        RegisteredCredential.builder()
            .credentialId(ByteArray(this.credentialId))
            .userHandle(ByteArray(Uuid.parse(this.userId).toByteArray()))
            .publicKeyCose(ByteArray(this.publicKey))
            .signatureCount(this.signatureCount)
            .build()

    private fun Collection<String>.toTransportSet(): Set<AuthenticatorTransport> =
        this.mapNotNull {
            AuthenticatorTransport.of(it)
        }.toSet()
}
package codes.chriskeenan.home.server.backend.feature.authentication.data.source

import codes.chriskeenan.home.server.backend.feature.authentication.data.db.AuthenticationDatabase
import codes.chriskeenan.home.server.backend.feature.authentication.data.db.Webauthn_credentials
import codes.chriskeenan.home.server.backend.feature.authentication.domain.model.WebAuthnCredential
import codes.chriskeenan.home.server.backend.feature.authentication.domain.model.WebAuthnCredentialIdAndTransports
import codes.chriskeenan.home.server.backend.feature.authentication.domain.repository.WebAuthnCredentialRepository
import me.tatarka.inject.annotations.Inject
import java.time.OffsetDateTime
import java.time.ZoneOffset
import java.util.UUID
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

@OptIn(ExperimentalTime::class)
internal class WebAuthnCredentialDatabaseSource @Inject constructor(
    private val db: AuthenticationDatabase,
) : WebAuthnCredentialRepository {

    private fun OffsetDateTime.toKInstant(): Instant = Instant.fromEpochMilliseconds(this.toInstant().toEpochMilli())
    private fun Instant.toOffsetDateTime(): OffsetDateTime = OffsetDateTime.ofInstant(java.time.Instant.ofEpochMilli(this.toEpochMilliseconds()), ZoneOffset.UTC)

    override suspend fun insert(credential: WebAuthnCredential) {
        db.webAuthnCredentialsQueries.insertCredential(
            id = UUID.fromString(credential.id),
            rpId = credential.rpId,
            credentialId = credential.credentialId,
            userId = UUID.fromString(credential.userId),
            publicKeyCose = credential.publicKey,
            signatureCount = credential.signatureCount,
            aaguid = credential.aaguid?.let { UUID.fromString(it) },
            transports = credential.transports.toTypedArray(),
            displayName = credential.displayName,
            backupEligible = credential.backupEligible,
            backupState = credential.backupState,
        )
    }

    override suspend fun get(id: String): WebAuthnCredential? =
        db.webAuthnCredentialsQueries.getCredentialById(UUID.fromString(id)).executeAsOneOrNull()?.toModel()

    override suspend fun getAll(userId: String): List<WebAuthnCredential> =
        db.webAuthnCredentialsQueries.getCredentialsByUserId(UUID.fromString(userId)).executeAsList().map { it.toModel() }

    override suspend fun delete(id: String) {
        db.webAuthnCredentialsQueries.deleteCredentialById(UUID.fromString(id))
    }

    override suspend fun getCredentialIdsForUsername(username: String): List<WebAuthnCredentialIdAndTransports> = TODO()
        /*FIXME: db.webAuthnCredentialsQueries.getCredentialIdsForUsername(username).executeAsList().map {
            WebAuthnCredentialIdAndTransports(credentialId = it.credential_id, transports = it.transports.toSet())
        }*/

    override suspend fun getByCredentialId(credentialId: ByteArray, rpId: String?): List<WebAuthnCredential> {
        val all = db.webAuthnCredentialsQueries.getCredentialsByCredentialId(credentialId).executeAsList().map { it.toModel() }
        return if (rpId == null) all else all.filter { it.rpId == rpId }
    }

    override suspend fun getByCredentialIdAndUserId(credentialId: ByteArray, userId: String, rpId: String?): WebAuthnCredential? {
        val res = db.webAuthnCredentialsQueries.getCredentialByCredentialIdAndUserId(
            credentialId = credentialId,
            userId = UUID.fromString(userId)
        ).executeAsOneOrNull()?.toModel()
        return if (rpId == null) res else res?.takeIf { it.rpId == rpId }
    }

    override suspend fun updateSignatureCountIfGreater(credentialId: ByteArray, newSignatureCount: Long, rpId: String?): Boolean {
        // rpId is ignored at DB level since credential_id is globally unique per schema
        val before = db.webAuthnCredentialsQueries.getCredentialsByCredentialId(credentialId).executeAsList()
        if (before.isEmpty()) return false
        // FIXME: db.webAuthnCredentialsQueries.updateSignatureCountIfGreater(signature_count = newSignatureCount, credential_id = credentialId)
        return true
    }

    override suspend fun getUserIdByUsername(username: String): String? = TODO()
        // FIXME: db.usersQueries.getUserIdByUsername(username).executeAsOneOrNull()?.toString()

    override suspend fun getUsernameByUserId(userId: String): String? = TODO()
        // FIXME: db.usersQueries.getUsernameById(UUID.fromString(userId)).executeAsOneOrNull()

    private fun Webauthn_credentials.toModel(): WebAuthnCredential =
        WebAuthnCredential(
            id = this.id.toString(),
            rpId = this.rp_id,
            credentialId = this.credential_id,
            userId = this.user_id.toString(),
            publicKey = this.public_key_cose,
            signatureCount = this.signature_count,
            createdAt = this.created_at.toKInstant(),
            updatedAt = this.updated_at.toKInstant(),
            lastUsedAt = this.last_used_at?.toKInstant(),
            aaguid = this.aaguid?.toString(),
            transports = this.transports.toList(),
            displayName = this.display_name,
            backupEligible = this.backup_eligible,
            backupState = this.backup_state,
        )
}
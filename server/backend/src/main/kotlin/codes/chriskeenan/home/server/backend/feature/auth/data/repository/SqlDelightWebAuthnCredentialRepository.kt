package codes.chriskeenan.home.server.backend.feature.auth.data.repository

import codes.chriskeenan.home.server.backend.feature.auth.data.model.WebAuthnCredential
import codes.chriskeenan.home.server.backend.feature.auth.data.model.WebAuthnCredentialIdAndTransports
import codes.chriskeenan.home.server.backend.feature.users.data.db.UsersDatabase
import java.time.OffsetDateTime
import java.util.UUID
import kotlin.time.ExperimentalTime
import kotlin.time.Instant
import me.tatarka.inject.annotations.Inject

@OptIn(ExperimentalTime::class)
internal class SqlDelightWebAuthnCredentialRepository @Inject constructor(
    private val db: UsersDatabase,
) : WebAuthnCredentialRepository {

    private fun OffsetDateTime.toKInstant(): Instant = Instant.fromEpochMilliseconds(this.toInstant().toEpochMilli())
    private fun Instant.toOffsetDateTime(): OffsetDateTime = OffsetDateTime.ofInstant(java.time.Instant.ofEpochMilli(this.toEpochMilliseconds()), java.time.ZoneOffset.UTC)

    override suspend fun insert(credential: WebAuthnCredential) {
        db.webAuthnCredentialsQueries.insertCredential(
            id = UUID.fromString(credential.id),
            rp_id = credential.rpId,
            credential_id = credential.credentialId,
            user_id = UUID.fromString(credential.userId),
            public_key_cose = credential.publicKey,
            signature_count = credential.signatureCount,
            aaguid = credential.aaguid?.let { UUID.fromString(it) },
            transports = credential.transports.toTypedArray(),
            display_name = credential.displayName,
            backup_eligible = credential.backupEligible,
            backup_state = credential.backupState,
        )
    }

    override suspend fun get(id: String): WebAuthnCredential? =
        db.webAuthnCredentialsQueries.getCredentialById(UUID.fromString(id)).executeAsOneOrNull()?.toModel()

    override suspend fun getAll(userId: String): List<WebAuthnCredential> =
        db.webAuthnCredentialsQueries.getCredentialsByUserId(UUID.fromString(userId)).executeAsList().map { it.toModel() }

    override suspend fun delete(id: String) {
        db.webAuthnCredentialsQueries.deleteCredentialById(UUID.fromString(id))
    }

    override suspend fun getCredentialIdsForUsername(username: String): List<WebAuthnCredentialIdAndTransports> =
        db.webAuthnCredentialsQueries.getCredentialIdsForUsername(username).executeAsList().map {
            WebAuthnCredentialIdAndTransports(credentialId = it.credential_id, transports = it.transports.toSet())
        }

    override suspend fun getByCredentialId(credentialId: ByteArray, rpId: String?): List<WebAuthnCredential> {
        val all = db.webAuthnCredentialsQueries.getCredentialsByCredentialId(credentialId).executeAsList().map { it.toModel() }
        return if (rpId == null) all else all.filter { it.rpId == rpId }
    }

    override suspend fun getByCredentialIdAndUserId(credentialId: ByteArray, userId: String, rpId: String?): WebAuthnCredential? {
        val res = db.webAuthnCredentialsQueries.getCredentialByCredentialIdAndUserId(
            credential_id = credentialId,
            user_id = UUID.fromString(userId)
        ).executeAsOneOrNull()?.toModel()
        return if (rpId == null) res else res?.takeIf { it.rpId == rpId }
    }

    override suspend fun updateSignatureCountIfGreater(credentialId: ByteArray, newSignatureCount: Long, rpId: String?): Boolean {
        // rpId is ignored at DB level since credential_id is globally unique per schema
        val before = db.webAuthnCredentialsQueries.getCredentialsByCredentialId(credentialId).executeAsList()
        if (before.isEmpty()) return false
        db.webAuthnCredentialsQueries.updateSignatureCountIfGreater(signature_count = newSignatureCount, credential_id = credentialId)
        return true
    }

    override suspend fun getUserIdByUsername(username: String): String? =
        db.usersQueries.getUserIdByUsername(username).executeAsOneOrNull()?.toString()

    override suspend fun getUsernameByUserId(userId: String): String? =
        db.usersQueries.getUsernameById(UUID.fromString(userId)).executeAsOneOrNull()

    private fun codes.chriskeenan.home.server.backend.feature.users.data.db.Webauthn_credentials.toModel(): WebAuthnCredential =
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

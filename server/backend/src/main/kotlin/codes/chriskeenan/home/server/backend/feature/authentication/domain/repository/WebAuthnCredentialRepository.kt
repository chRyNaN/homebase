package codes.chriskeenan.home.server.backend.feature.authentication.domain.repository

import codes.chriskeenan.home.server.backend.feature.authentication.domain.model.WebAuthnCredential
import codes.chriskeenan.home.server.backend.feature.authentication.domain.model.WebAuthnCredentialIdAndTransports

public interface WebAuthnCredentialRepository {

    public suspend fun insert(credential: WebAuthnCredential)

    public suspend fun get(id: String): WebAuthnCredential?

    public suspend fun getAll(userId: String): List<WebAuthnCredential>

    public suspend fun delete(id: String)

    public suspend fun getCredentialIdsForUsername(username: String): List<WebAuthnCredentialIdAndTransports>

    public suspend fun getByCredentialId(credentialId: ByteArray, rpId: String? = null): List<WebAuthnCredential>

    public suspend fun getByCredentialIdAndUserId(
        credentialId: ByteArray,
        userId: String,
        rpId: String? = null
    ): WebAuthnCredential?

    public suspend fun updateSignatureCountIfGreater(
        credentialId: ByteArray,
        newSignatureCount: Long,
        rpId: String? = null
    ): Boolean

    public suspend fun getUserIdByUsername(username: String): String?
    public suspend fun getUsernameByUserId(userId: String): String?
}
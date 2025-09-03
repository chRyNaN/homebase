package codes.chriskeenan.home.server.frontend.feature.auth.ui.consent.model

import androidx.compose.runtime.Immutable

@Immutable
internal data class RegisteredValue<Value>(
    val value: Value,
    val title: String? = null,
    val description: String? = null,
    val logoUri: String? = null,
    val published: Boolean = false
)
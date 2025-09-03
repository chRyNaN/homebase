package codes.chriskeenan.home.server.frontend.feature.auth.ui.consent.model

import androidx.compose.runtime.Immutable

@Immutable
internal data class DescribedValueSet<Value>(
    val values: Set<RegisteredValue<Value>> = emptySet(),
    val language: String? = null
)
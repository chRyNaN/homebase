package codes.chriskeenan.home.server.frontend.feature.auth.ui.consent.model

import androidx.compose.runtime.Immutable

@Immutable
internal data class MultipleAuthorizedChoiceStateModel<Value>(
    val requested: DescribedValueSet<Value> = DescribedValueSet(),
    val permitted: DescribedValueSet<Value> = DescribedValueSet(),
    val error: String? = null
)
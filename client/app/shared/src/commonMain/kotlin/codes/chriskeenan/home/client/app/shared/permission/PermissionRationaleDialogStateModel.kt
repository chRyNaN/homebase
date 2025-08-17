package codes.chriskeenan.home.client.app.shared.permission

import androidx.compose.runtime.Immutable

@Immutable
public data class PermissionRationaleDialogStateModel public constructor(
    public val title: String,
    public val message: String,
    public val permanentlyDeclined: Boolean = false,
    public val tips: List<String> = emptyList(),
)
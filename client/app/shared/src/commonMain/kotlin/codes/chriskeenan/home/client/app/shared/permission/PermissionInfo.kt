package codes.chriskeenan.home.client.app.shared.permission

/**
 * Represents information about a specific permission and its current state.
 *
 * @property permission The specific permission being represented.
 * @property granted Indicates whether the permission has been granted by the user. Note that this
 * is derived from available stored data and might not be accurate.
 * @property previouslyRequested Indicates whether the permission has been requested previously.
 * @property shouldShowRationale Indicates whether the application should provide the user with an
 * additional rationale for the request.
 * @property permanentlyDeclined Indicates if the user has permanently declined the permission,
 * such as by selecting "Don't ask again". Note that this is derived from available stored data and
 * might not be accurate.
 */
public class PermissionInfo public constructor(
    public val permission: Permission,
    public val granted: Boolean = false,
    public val previouslyRequested: Boolean = false,
    public val shouldShowRationale: Boolean = false,
    public val permanentlyDeclined: Boolean = false,
)
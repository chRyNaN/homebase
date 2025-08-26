package codes.chriskeenan.home.client.app.shared.feature.users.data.model

/**
 * Represents a link, or URI, and information about the link.
 *
 * @property [uri] The URI [String].
 *
 * @property [title] An optional title value that should be displayed in the UI, instead of the [uri] value. Defaults
 * to `null`.
 *
 * @property [description] An optional description value, that should be displayed in the UI, that provides extra
 * context about the link. Defaults to `null`.
 *
 * @property [icon] An optional URI [String] pointing to an icon to display for this link in the UI. Defaults to
 * `null`.
 */
public data class UserLink public constructor(
    public val uri: String,
    public val title: String? = null,
    public val description: String? = null,
    public val icon: String? = null
)
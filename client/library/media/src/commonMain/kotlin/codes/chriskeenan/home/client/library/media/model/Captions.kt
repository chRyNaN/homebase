package codes.chriskeenan.home.client.library.media.model

import androidx.compose.ui.text.TextStyle

/**
 * Represents the current captions state values.
 *
 * @property [cues] The current [List] of [Cue]s for the current media content.
 *
 * @property [enabled] Determines whether captions should be displayed or not if they are
 * available. Defaults to `false`.
 */
public data class Captions public constructor(
    public val cues: List<Cue> = emptyList(),
    public val enabled: Boolean = false,
    public val textStyle: TextStyle = TextStyle.Default // TODO: Replace with size? Want to provide a way to override the size of all the cues, but still each cue have its own individual styling
)

// Captions:
// - enabled
// - text style
// - language
// - variants
// - sound (dubbed)
// - current cues
// - available
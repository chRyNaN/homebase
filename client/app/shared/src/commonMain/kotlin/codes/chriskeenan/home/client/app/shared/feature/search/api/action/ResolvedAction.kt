package codes.chriskeenan.home.client.app.shared.feature.search.api.action

import codes.chriskeenan.home.client.app.shared.feature.search.api.result.SearchResultItem

/**
 * Represents the action to perform when the user selects the "search" action. The text input is analyzed to determine
 * whether it is a search query, a URI, a shortcut, etc. and from that type of input, the appropriate action is
 * performed. This model class enumerates the possible derived actions that can be performed.
 */
public sealed interface ResolvedAction {

    /**
     * A search action should be performed.
     *
     * Differs from a "web" search in that it will also search the home server.
     */
    public data class PerformSearch public constructor(
        public val query: String,
    ) : ResolvedAction

    /**
     * A search action should be performed.
     */
    public data class PerformWebSearch public constructor(
        public val query: String,
    ) : ResolvedAction

    /**
     * A feed list should be displayed.
     */
    public data class DisplayResults public constructor(
        public val results: List<SearchResultItem> = emptyList(),
    ) : ResolvedAction

    /**
     * A URI should be opened.
     */
    public data class OpenUri public constructor(
        public val uri: String,
    ) : ResolvedAction

    /**
     * A shortcut should be opened.
     *
     * Ex: placing " !g" at the end of the search will open Google with your search query (or whatever override the
     * user provided).
     */
    public data class OpenShortcut public constructor(
        public val uri: String,
    ) : ResolvedAction

    /**
     * A prompt should be passed to the AI service.
     */
    public data class TriggerAI public constructor(
        public val prompt: String,
    ) : ResolvedAction
}
package codes.chriskeenan.home.client.app.shared.feature.search.api.action

/**
 * Resolves a user-provided input string into a [ResolvedAction] based on its context.
 *
 * This interface defines the contract for analyzing a user’s input (e.g., a search query, URI, shortcut, or AI prompt)
 * and determining the appropriate action to perform. Implementations should interpret the input and return a
 * [ResolvedAction] that represents the intended action, such as performing a search, opening a URI, or sending a prompt
 * to an AI service.
 *
 * @see ResolvedAction
 */
public fun interface ActionResolver {

    /**
     * Resolves the provided input into a [ResolvedAction].
     *
     * @param [input] The user-provided input string to analyze, or null if no input is provided.
     *
     * @return A [ResolvedAction] representing the action to perform based on the input’s context.
     */
    public suspend fun resolve(input: String?): ResolvedAction

    public companion object
}
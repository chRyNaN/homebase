package codes.chriskeenan.home.client.app.shared.feature.search.api.action

/**
 * Executes a [ResolvedAction] by performing the corresponding operation.
 *
 * This interface defines the contract for carrying out actions determined by an [ActionResolver]. Implementations
 * should handle each [ResolvedAction] subclass (e.g., [ResolvedAction.PerformSearch], [ResolvedAction.TriggerAI]) by
 * invoking the appropriate service or system call, such as performing a search, opening a URI, or sending a prompt to
 * an AI service. The [invoke] operator function allows the executor to be called as if it were a function.
 *
 * @see ResolvedAction
 * @see ActionResultModel
 */
public interface ActionExecutor {

    /**
     * Executes the provided [ResolvedAction] and returns a [Result] of [ActionResultModel] representing the outcome.
     *
     * @param [action] The [ResolvedAction] to perform.
     *
     * @return An [ActionResultModel] encapsulating the result of the action, such as search results, opened URI status,
     * or AI response.
     */
    public suspend fun perform(action: ResolvedAction): Result<ActionResultModel>

    public companion object
}
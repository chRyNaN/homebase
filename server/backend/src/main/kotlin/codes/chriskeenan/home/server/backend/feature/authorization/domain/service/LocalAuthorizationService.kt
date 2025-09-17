package codes.chriskeenan.home.server.backend.feature.authorization.domain.service

import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.Decision
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.Namespace
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.NamespaceDefinition
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.ObjectRef
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.PermissionQuery
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.RewriteExpression
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.Subject
import codes.chriskeenan.home.server.backend.feature.authorization.domain.repository.NamespaceRegistry
import codes.chriskeenan.home.server.backend.feature.authorization.domain.repository.RelationTupleRepository

/**
 * Default, local implementation of [AuthorizationService] that:
 * - Loads the [NamespaceDefinition] for the object's [Namespace].
 * - Retrieves the permission's [RewriteExpression].
 * - Recursively evaluates the expression using [RelationTupleRepository].
 *
 * A recursion guard ([maxDepth]) prevents infinite loops on cyclic graphs.
 */
internal class LocalAuthorizationService internal constructor(
    private val tuples: RelationTupleRepository,
    private val namespaces: NamespaceRegistry,
    private val maxDepth: Int = 8,
) : AuthorizationService {

    override suspend fun check(query: PermissionQuery): Decision {
        val namespace = namespaces.get(query.reference.namespace)
            ?: return Decision(
                allowed = false,
                reason = "Unknown namespace '${query.reference.namespace.value}'."
            )

        val expression = namespace.permissions[query.permission]
            ?: return Decision(
                allowed = false,
                reason = "Unknown permission '${query.permission.value}' for '${namespace.namespace.value}'."
            )

        val allowed = evaluate(
            expression = expression,
            subject = query.subject,
            reference = query.reference,
            depth = 0
        )

        return Decision(
            allowed = allowed,
            reason = if (!allowed) {
                "Not permitted"
            } else {
                null
            }
        )
    }

    /**
     * Recursive evaluator for [RewriteExpression].
     *
     * - [RewriteExpression.This]: direct tuple membership via [RelationTupleRepository.contains].
     * - [RewriteExpression.TupleToUserset]: traverse parent objects via [RelationTupleRepository.relatedObjects],
     *   then test membership in the specified userset relation on each parent.
     * - [RewriteExpression.Union]/[Intersection]/[Exclusion]: boolean composition of child results.
     */
    private suspend fun evaluate(
        expression: RewriteExpression,
        subject: Subject,
        reference: ObjectRef,
        depth: Int
    ): Boolean {
        if (depth > maxDepth) return false

        return when (expression) {
            is RewriteExpression.This -> tuples.contains(
                reference = reference,
                relation = expression.relation,
                subject = subject
            )

            is RewriteExpression.TupleToUserset -> {
                val parents = tuples.relatedObjects(
                    reference = reference,
                    tuple = expression.tuple
                )

                if (parents.isEmpty()) {
                    false
                } else {
                    parents.any { parent ->
                        evaluate(
                            expression = RewriteExpression.This(expression.userset),
                            subject = subject,
                            reference = parent,
                            depth = depth + 1
                        )
                    }
                }
            }

            is RewriteExpression.Union -> expression.children.any { child ->
                evaluate(
                    expression = child,
                    subject = subject,
                    reference = reference,
                    depth = depth + 1
                )
            }

            is RewriteExpression.Intersection -> expression.children.all { child ->
                evaluate(
                    expression = child,
                    subject = subject,
                    reference = reference,
                    depth = depth + 1
                )
            }

            is RewriteExpression.Exclusion -> {
                evaluate(
                    expression = expression.base,
                    subject = subject,
                    reference = reference,
                    depth = depth + 1
                ) && !evaluate(
                    expression = expression.subtract,
                    subject = subject,
                    reference = reference,
                    depth = depth + 1
                )
            }
        }
    }
}
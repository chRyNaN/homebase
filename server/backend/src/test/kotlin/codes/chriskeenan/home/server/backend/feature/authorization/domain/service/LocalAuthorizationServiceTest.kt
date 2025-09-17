package codes.chriskeenan.home.server.backend.feature.authorization.domain.service

import codes.chriskeenan.home.server.backend.feature.authorization.domain.exception.UnauthorizedException
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.Namespace
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.NamespaceDefinition
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.ObjectId
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.ObjectRef
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.Permission
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.Relation
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.RelationTuple
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.RewriteExpression
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.Subject
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.UserSet
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.can
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.on
import codes.chriskeenan.home.server.backend.feature.authorization.domain.repository.NamespaceRegistry
import codes.chriskeenan.home.server.backend.feature.authorization.domain.repository.RelationTupleRepository
import kotlinx.coroutines.test.runTest
import kotlin.test.*

/**
 * Fakes and helpers for testing LocalAuthorizationService.
 */

// Simple in-memory namespace registry
private class FakeNamespaceRegistry(
    private val defs: MutableMap<Namespace, NamespaceDefinition> = mutableMapOf()
) : NamespaceRegistry {
    override suspend fun get(namespace: Namespace): NamespaceDefinition? = defs[namespace]
    fun put(def: NamespaceDefinition) {
        defs[def.namespace] = def
    }
}

// In-memory relation tuples and edges
private class FakeRelationTupleRepository : RelationTupleRepository {
    private val tuples = mutableSetOf<RelationTuple>()

    // child (ns,id, relation) -> set of parent ObjectRef
    private val edges = mutableMapOf<Triple<Namespace, ObjectId, Relation>, MutableSet<ObjectRef>>()

    fun addTuple(reference: ObjectRef, relation: Relation, subject: Subject) {
        tuples.add(RelationTuple(reference = reference, relation = relation, subject = subject))
    }

    fun removeTuple(reference: ObjectRef, relation: Relation, subject: Subject) {
        tuples.remove(RelationTuple(reference = reference, relation = relation, subject = subject))
    }

    fun addEdge(child: ObjectRef, relation: Relation, parent: ObjectRef) {
        edges.getOrPut(Triple(child.namespace, child.objectId, relation)) { mutableSetOf() }
            .add(parent)
    }

    fun removeEdge(child: ObjectRef, relation: Relation, parent: ObjectRef) {
        edges[Triple(child.namespace, child.objectId, relation)]?.remove(parent)
    }

    override suspend fun contains(reference: ObjectRef, relation: Relation, subject: Subject): Boolean {
        // Exact match including userset subject details
        return tuples.contains(RelationTuple(reference = reference, relation = relation, subject = subject))
    }

    override suspend fun relatedObjects(reference: ObjectRef, tuple: Relation): List<ObjectRef> {
        return edges[Triple(reference.namespace, reference.objectId, tuple)]?.toList().orEmpty()
    }
}

// Typed helpers
private fun ns(v: String) = Namespace(v)
private fun oid(v: String) = ObjectId(v)
private fun rel(v: String) = Relation(v)
private fun perm(v: String) = Permission(v)
private fun obj(ns: String, id: String) = ObjectRef(ns(ns), oid(id))
private fun user(id: String) = Subject(ns("user"), oid(id))
private fun userset(ns: String, id: String, relation: String) = UserSet(ns(ns), oid(id), rel(relation))

/**
 * Test suite for LocalAuthorizationService.
 */
class LocalAuthorizationServiceTest {

    @Test
    fun this_allows_on_direct_tuple() = runTest {
        // Arrange
        val repo = FakeRelationTupleRepository()
        val registry = FakeNamespaceRegistry()
        val svc = LocalAuthorizationService(tuples = repo, namespaces = registry, maxDepth = 8)

        val noteNs = ns("sticky_note")
        val owner = rel("owner")
        val edit = perm("edit")

        // permission: edit = owner
        val nsDef = NamespaceDefinition(
            namespace = noteNs,
            relations = setOf(owner),
            permissions = mapOf(edit to RewriteExpression.This(owner))
        )
        registry.put(nsDef)

        val note = obj("sticky_note", "n1")
        val alice = user("alice")
        repo.addTuple(note, owner, alice)

        val q = (alice can edit) on note

        // Act
        val decision = svc.check(q)

        // Assert
        assertTrue(decision.allowed, "Expected direct tuple membership to allow")
        assertNull(decision.reason)
        assertTrue(svc.allowed(q))
    }

    @Test
    fun union_allows_if_any_child_true() = runTest {
        val repo = FakeRelationTupleRepository()
        val registry = FakeNamespaceRegistry()
        val svc = LocalAuthorizationService(repo, registry, 8)

        val nsId = ns("repo")
        val owner = rel("owner")
        val writer = rel("writer")
        val edit = perm("edit")

        val nsDef = NamespaceDefinition(
            namespace = nsId,
            relations = setOf(owner, writer),
            permissions = mapOf(
                edit to RewriteExpression.Union(
                    listOf(
                        RewriteExpression.This(owner),
                        RewriteExpression.This(writer)
                    )
                )
            )
        )
        registry.put(nsDef)

        val repo1 = obj("repo", "r1")
        val bob = user("bob")
        // Bob is not owner but is writer
        repo.addTuple(repo1, writer, bob)

        val q = (bob can edit) on repo1

        val d = svc.check(q)
        assertTrue(d.allowed, "Union should allow if any child allows")
    }

    @Test
    fun intersection_denies_if_any_child_false() = runTest {
        val repo = FakeRelationTupleRepository()
        val registry = FakeNamespaceRegistry()
        val svc = LocalAuthorizationService(repo, registry, 8)

        val nsId = ns("doc")
        val owner = rel("owner")
        val notSuspended = rel("not_suspended")
        val edit = perm("edit")

        val nsDef = NamespaceDefinition(
            namespace = nsId,
            relations = setOf(owner, notSuspended),
            permissions = mapOf(
                edit to RewriteExpression.Intersection(
                    listOf(
                        RewriteExpression.This(owner),
                        RewriteExpression.This(notSuspended)
                    )
                )
            )
        )
        registry.put(nsDef)

        val d1 = obj("doc", "d1")
        val carol = user("carol")
        // carol is owner but missing not_suspended
        repo.addTuple(d1, owner, carol)

        val q = (carol can edit) on d1
        val d = svc.check(q)
        assertFalse(d.allowed, "Intersection must deny if any operand is false")
        assertEquals("Not permitted", d.reason)
    }

    @Test
    fun exclusion_denies_when_subtract_applies() = runTest {
        val repo = FakeRelationTupleRepository()
        val registry = FakeNamespaceRegistry()
        val svc = LocalAuthorizationService(repo, registry, 8)

        val nsId = ns("pkg")
        val maintainer = rel("maintainer")
        val banned = rel("banned")
        val publish = perm("publish")

        val nsDef = NamespaceDefinition(
            namespace = nsId,
            relations = setOf(maintainer, banned),
            permissions = mapOf(
                publish to RewriteExpression.Exclusion(
                    base = RewriteExpression.This(maintainer),
                    subtract = RewriteExpression.This(banned)
                )
            )
        )
        registry.put(nsDef)

        val p = obj("pkg", "p1")
        val dan = user("dan")
        repo.addTuple(p, maintainer, dan)
        repo.addTuple(p, banned, dan) // subtract applies

        val q = (dan can publish) on p
        val d = svc.check(q)
        assertFalse(d.allowed, "Exclusion should deny if subtract holds")
    }

    @Test
    fun tuple_to_userset_traversal_allows_via_parent_membership() = runTest {
        val repo = FakeRelationTupleRepository()
        val registry = FakeNamespaceRegistry()
        val svc = LocalAuthorizationService(repo, registry, 8)

        val noteNs = ns("note")
        val containerNs = ns("container")

        val parent = rel("parent")
        val member = rel("member")
        val viewer = rel("viewer")
        val view = perm("view")

        // note namespace: view = viewer ∪ (parent -> member)
        val noteDef = NamespaceDefinition(
            namespace = noteNs,
            relations = setOf(viewer, parent),
            permissions = mapOf(
                view to RewriteExpression.Union(
                    listOf(
                        RewriteExpression.This(viewer),
                        RewriteExpression.TupleToUserset(tuple = parent, userset = member)
                    )
                )
            )
        )
        registry.put(noteDef)

        // container namespace (relations declared only for validation in other logic, not used here)
        registry.put(
            NamespaceDefinition(
                namespace = containerNs,
                relations = setOf(member),
                permissions = emptyMap()
            )
        )

        val note = obj("note", "n1")
        val cont = ObjectRef(containerNs, oid("c1"))
        val eve = user("eve")

        // link note -parent-> container
        repo.addEdge(note, parent, cont)
        // user is a member of the container
        repo.addTuple(cont, member, eve)

        val q = (eve can view) on note
        val d = svc.check(q)
        assertTrue(d.allowed, "TupleToUserset should allow via parent membership path")
    }

    @Test
    fun unknown_namespace_is_denied_with_reason() = runTest {
        val repo = FakeRelationTupleRepository()
        val registry = FakeNamespaceRegistry()
        val svc = LocalAuthorizationService(repo, registry, 8)

        val some = obj("missing_ns", "x")
        val alice = user("alice")
        val read = perm("read")

        val d = svc.check((alice can read) on some)
        assertFalse(d.allowed)
        assertTrue(d.reason?.contains("Unknown namespace") == true)
    }

    @Test
    fun unknown_permission_is_denied_with_reason() = runTest {
        val repo = FakeRelationTupleRepository()
        val registry = FakeNamespaceRegistry()
        val svc = LocalAuthorizationService(repo, registry, 8)

        val nsId = ns("file")
        registry.put(
            NamespaceDefinition(
                namespace = nsId,
                relations = setOf(rel("owner")),
                permissions = emptyMap()
            )
        )

        val f = ObjectRef(nsId, oid("f1"))
        val alice = user("alice")
        val write = perm("write")

        val d = svc.check((alice can write) on f)
        assertFalse(d.allowed)
        assertTrue(d.reason?.contains("Unknown permission") == true)
    }

    @Test
    fun recursion_depth_guard_denies_on_cycle() = runTest {
        val repo = FakeRelationTupleRepository()
        val registry = FakeNamespaceRegistry()
        // Force small depth to trigger guard
        val svc = LocalAuthorizationService(repo, registry, maxDepth = 1)

        val nsId = ns("node")
        val up = rel("up")
        val can = perm("can")

        // permission: can = TupleToUserset(up, up)  (nonsensical but creates recursion if edges cycle)
        registry.put(
            NamespaceDefinition(
                namespace = nsId,
                relations = setOf(up),
                permissions = mapOf(
                    can to RewriteExpression.TupleToUserset(tuple = up, userset = up)
                )
            )
        )

        val a = ObjectRef(nsId, oid("a"))
        val b = ObjectRef(nsId, oid("b"))
        val s = user("s")

        // Create a cycle: a -up-> b, b -up-> a
        repo.addEdge(a, up, b)
        repo.addEdge(b, up, a)

        val d = svc.check((s can can) on a)
        assertFalse(d.allowed, "Depth guard should deny on excessive recursion")
    }

    @Test
    fun require_throws_on_denial_and_allows_on_success() = runTest {
        val repo = FakeRelationTupleRepository()
        val registry = FakeNamespaceRegistry()
        val svc = LocalAuthorizationService(repo, registry, 8)

        val nsId = ns("photo")
        val view = perm("view")
        val viewer = rel("viewer")

        registry.put(
            NamespaceDefinition(
                namespace = nsId,
                relations = setOf(viewer),
                permissions = mapOf(view to RewriteExpression.This(viewer))
            )
        )

        val pic = ObjectRef(nsId, oid("p1"))
        val frank = user("frank")

        // Denial
        val denyQuery = (frank can view) on pic
        val ex = assertFailsWith<UnauthorizedException> {
            svc.require(denyQuery)
        }
        assertTrue(ex.message?.contains("Forbidden") == true || ex.message?.contains("Not permitted") == true)

        // Allow
        repo.addTuple(pic, viewer, frank)
        svc.require(denyQuery) // should not throw
    }

    @Test
    fun checkAll_returns_expected_decisions() = runTest {
        val repo = FakeRelationTupleRepository()
        val registry = FakeNamespaceRegistry()
        val svc = LocalAuthorizationService(repo, registry, 8)

        val nsId = ns("board")
        val read = perm("read")
        val write = perm("write")
        val reader = rel("reader")
        val writer = rel("writer")

        registry.put(
            NamespaceDefinition(
                namespace = nsId,
                relations = setOf(reader, writer),
                permissions = mapOf(
                    read to RewriteExpression.This(reader),
                    write to RewriteExpression.This(writer)
                )
            )
        )

        val board = ObjectRef(nsId, oid("b1"))
        val gina = user("gina")

        // grant reader only
        repo.addTuple(board, reader, gina)

        val qRead = (gina can read) on board
        val qWrite = (gina can write) on board

        val set = svc.checkAll(listOf(qRead, qWrite))
        assertEquals(2, set.size)
        assertTrue(set[qRead]?.allowed == true)
        assertTrue(set[qWrite]?.allowed == false)
    }
}
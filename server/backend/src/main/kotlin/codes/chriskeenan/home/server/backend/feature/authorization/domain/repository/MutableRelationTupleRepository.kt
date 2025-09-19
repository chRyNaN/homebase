package codes.chriskeenan.home.server.backend.feature.authorization.domain.repository

import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.ObjectRef
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.Relation
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.Subject

public interface MutableRelationTupleRepository : RelationTupleRepository {

    // Tuples: reference#relation contains subject
    public suspend fun addTuple(
        reference: ObjectRef,
        relation: Relation,
        subject: Subject
    )

    public suspend fun removeTuple(
        reference: ObjectRef,
        relation: Relation,
        subject: Subject
    )

    // Replace the full membership set for a relation on an object (diff internally).
    public suspend fun setTuples(
        reference: ObjectRef,
        relation: Relation,
        subjects: Iterable<Subject>
    )

    // Clear all tuples for a relation on an object.
    public suspend fun clearTuples(
        reference: ObjectRef,
        relation: Relation
    )

    // Object→Object edges for TupleToUserset traversal (child#tupleRel -> parent)
    public suspend fun addEdge(
        child: ObjectRef,
        tupleRel: Relation,
        parent: ObjectRef
    )

    public suspend fun removeEdge(
        child: ObjectRef,
        tupleRel: Relation,
        parent: ObjectRef
    )

    // Replace the full parent set reachable via tupleRel for an object (diff internally).
    public suspend fun setEdges(
        child: ObjectRef,
        tupleRel: Relation,
        parents: Iterable<ObjectRef>
    )

    // Clear all edges for a given tupleRel on an object.
    public suspend fun clearEdges(
        child: ObjectRef,
        tupleRel: Relation
    )

    public companion object
}
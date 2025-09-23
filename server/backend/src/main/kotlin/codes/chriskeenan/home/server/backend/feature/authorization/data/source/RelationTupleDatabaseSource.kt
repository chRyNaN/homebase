package codes.chriskeenan.home.server.backend.feature.authorization.data.source

import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.ObjectRef
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.Relation
import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.Subject
import codes.chriskeenan.home.server.backend.feature.authorization.domain.repository.MutableRelationTupleRepository
import me.tatarka.inject.annotations.Inject

internal class RelationTupleDatabaseSource @Inject internal constructor(

) : MutableRelationTupleRepository {

    override suspend fun addTuple(
        reference: ObjectRef,
        relation: Relation,
        subject: Subject
    ) {
        TODO("Not yet implemented")
    }

    override suspend fun removeTuple(
        reference: ObjectRef,
        relation: Relation,
        subject: Subject
    ) {
        TODO("Not yet implemented")
    }

    override suspend fun setTuples(
        reference: ObjectRef,
        relation: Relation,
        subjects: Iterable<Subject>
    ) {
        TODO("Not yet implemented")
    }

    override suspend fun clearTuples(
        reference: ObjectRef,
        relation: Relation
    ) {
        TODO("Not yet implemented")
    }

    override suspend fun addEdge(
        child: ObjectRef,
        tupleRel: Relation,
        parent: ObjectRef
    ) {
        TODO("Not yet implemented")
    }

    override suspend fun removeEdge(
        child: ObjectRef,
        tupleRel: Relation,
        parent: ObjectRef
    ) {
        TODO("Not yet implemented")
    }

    override suspend fun setEdges(
        child: ObjectRef,
        tupleRel: Relation,
        parents: Iterable<ObjectRef>
    ) {
        TODO("Not yet implemented")
    }

    override suspend fun clearEdges(
        child: ObjectRef,
        tupleRel: Relation
    ) {
        TODO("Not yet implemented")
    }

    override suspend fun contains(
        reference: ObjectRef,
        relation: Relation,
        subject: Subject
    ): Boolean {
        TODO("Not yet implemented")
    }

    override suspend fun relatedObjects(
        reference: ObjectRef,
        tuple: Relation
    ): List<ObjectRef> {
        TODO("Not yet implemented")
    }
}
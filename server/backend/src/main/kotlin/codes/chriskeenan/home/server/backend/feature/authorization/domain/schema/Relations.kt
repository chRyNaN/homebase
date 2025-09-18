package codes.chriskeenan.home.server.backend.feature.authorization.domain.schema

import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.Relation

// Ownership and administration
public val Owner: Relation = Relation(value = "owner")
public val Admin: Relation = Relation(value = "admin")

// Collaboration (read/write)
public val Viewer: Relation = Relation(value = "viewer")
public val Editor: Relation = Relation(value = "editor")

// Membership and grouping
public val Member: Relation = Relation(value = "member")
public val Guest: Relation = Relation(value = "guest")
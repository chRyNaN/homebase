package codes.chriskeenan.home.server.backend.feature.authorization.domain.schema

import codes.chriskeenan.home.server.backend.feature.authorization.domain.model.Permission

public val view: Permission = Permission(value = "view")
public val create: Permission = Permission(value = "create")
public val edit: Permission = Permission(value = "edit")
public val delete: Permission = Permission(value = "delete")

public val share: Permission = Permission(value = "share")
public val invite: Permission = Permission(value = "invite")
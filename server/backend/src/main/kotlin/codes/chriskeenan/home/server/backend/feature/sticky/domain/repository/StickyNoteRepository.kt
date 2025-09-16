package codes.chriskeenan.home.server.backend.feature.sticky.domain.repository

import codes.chriskeenan.home.server.backend.feature.sticky.domain.model.StickyNote
import codes.chriskeenan.home.shared.contract.pagination.Cursor
import codes.chriskeenan.home.shared.contract.pagination.Direction
import codes.chriskeenan.home.shared.contract.pagination.Page

public interface StickyNoteRepository {

    public suspend fun get(id: String): StickyNote?

    public suspend fun getAll(): List<StickyNote>

    public suspend fun getPage(
        cursor: Cursor? = null,
        direction: Direction = Direction.After,
        count: UInt = 10u,
    ): Page<StickyNote>

    public suspend fun add(note: StickyNote)

    public suspend fun update(note: StickyNote)

    public suspend fun upsert(note: StickyNote)

    public suspend fun remove(id: String)
}
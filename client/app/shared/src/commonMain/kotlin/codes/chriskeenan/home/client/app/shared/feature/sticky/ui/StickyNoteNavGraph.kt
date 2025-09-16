package codes.chriskeenan.home.client.app.shared.feature.sticky.ui

import androidx.navigation.NavGraphBuilder
import codes.chriskeenan.home.client.app.shared.feature.sticky.ui.create.createStickyNote
import codes.chriskeenan.home.client.app.shared.feature.sticky.ui.detail.stickyNoteDetail
import codes.chriskeenan.home.client.app.shared.feature.sticky.ui.list.stickyNoteList

public fun NavGraphBuilder.stickyNote() {
    createStickyNote()
    stickyNoteDetail()
    stickyNoteList()
}
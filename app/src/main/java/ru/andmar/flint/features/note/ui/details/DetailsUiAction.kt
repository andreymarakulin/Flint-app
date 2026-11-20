package ru.andmar.flint.features.note.ui.details

import ru.andmar.flint.features.note.domain.model.NoteDetails
import ru.andmar.flint.features.note.ui.home.NoteUiAction

sealed interface DetailsUiAction {
    object None: DetailsUiAction
    object ChoiceLabelSheet: DetailsUiAction
    data class EditNote(val noteId: String): DetailsUiAction
    data class EditTodo(val todoId: String): DetailsUiAction
    data class ShowDeleteSnackbar(val noteDetails: NoteDetails): DetailsUiAction
}
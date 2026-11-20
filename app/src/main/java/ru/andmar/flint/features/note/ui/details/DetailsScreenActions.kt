package ru.andmar.flint.features.note.ui.details

import ru.andmar.flint.features.label.domain.model.LabelDetails
import ru.andmar.flint.features.note.domain.model.NoteDetails
import ru.andmar.flint.features.note.ui.components.NoteAction
import ru.andmar.flint.features.note.ui.home.NoteScreenActions
import ru.andmar.flint.features.todo.domain.model.TodoDetails
import ru.andmar.flint.features.todo.ui.components.TodoAction


sealed interface DetailsScreenActions {
    data class NoteActions(val noteAction: NoteAction): DetailsScreenActions
    data class DeleteNoteLabel(val noteDetails: NoteDetails): DetailsScreenActions
    data class UnfixNote(val noteDetails: NoteDetails): DetailsScreenActions
    data class EditLabel(val labelDetails: LabelDetails): DetailsScreenActions
    data class TodoActions(val todoAction: TodoAction): DetailsScreenActions
    data class DoneTodo(val todoDetails: TodoDetails): DetailsScreenActions
    object DismissError: DetailsScreenActions
}
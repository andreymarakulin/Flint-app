package ru.andmar.flint.features.archive.ui

import ru.andmar.flint.features.basket.ui.BasketScreenActions
import ru.andmar.flint.features.category.domain.model.CategoryDetails
import ru.andmar.flint.features.category.ui.components.CategoryAction
import ru.andmar.flint.features.label.domain.model.LabelDetails
import ru.andmar.flint.features.label.ui.components.LabelAction
import ru.andmar.flint.features.note.domain.model.NoteDetails
import ru.andmar.flint.features.note.ui.components.NoteAction
import ru.andmar.flint.features.reminder.domain.model.ReminderDetails
import ru.andmar.flint.features.reminder.ui.components.ReminderAction
import ru.andmar.flint.features.todo.domain.model.TodoDetails
import ru.andmar.flint.features.todo.ui.components.TodoAction

sealed interface ArchiveScreenActions {
    data class UnarchiveCategory(val categoryDetails: CategoryDetails): ArchiveScreenActions
    data class UnarchiveNote(val noteDetails: NoteDetails): ArchiveScreenActions
    data class UnarchiveTodo(val todoDetails: TodoDetails): ArchiveScreenActions
    data class UnarchiveLabel(val labelDetails: LabelDetails): ArchiveScreenActions
    data class UnarchiveReminders(val reminderDetails: ReminderDetails): ArchiveScreenActions

    data class CategoryActions(val categoryAction: CategoryAction): ArchiveScreenActions
    data class NoteActions(val noteAction: NoteAction): ArchiveScreenActions
    data class TodoActions(val todoAction: TodoAction): ArchiveScreenActions
    data class LabelActions(val labelAction: LabelAction): ArchiveScreenActions
    data class ReminderActions(val reminderAction: ReminderAction): ArchiveScreenActions

    object UnarchiveAll: ArchiveScreenActions
}
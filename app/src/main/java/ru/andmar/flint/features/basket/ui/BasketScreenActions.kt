package ru.andmar.flint.features.basket.ui

import ru.andmar.flint.features.archive.ui.ArchiveScreenActions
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

sealed interface BasketScreenActions {
    data class RestoreFromBasketCategory(val categoryDetails: CategoryDetails): BasketScreenActions
    data class RestoreFromBasketNote(val noteDetails: NoteDetails): BasketScreenActions
    data class RestoreFromBasketTodo(val todoDetails: TodoDetails): BasketScreenActions
    data class RestoreFromBasketLabel(val labelDetails: LabelDetails): BasketScreenActions
    data class RestoreFromBasketReminders(val reminderDetails: ReminderDetails): BasketScreenActions

    data class CategoryActions(val categoryAction: CategoryAction): BasketScreenActions
    data class NoteActions(val noteAction: NoteAction): BasketScreenActions
    data class TodoActions(val todoAction: TodoAction): BasketScreenActions
    data class LabelActions(val labelAction: LabelAction): BasketScreenActions
    data class ReminderActions(val reminderAction: ReminderAction): BasketScreenActions
    object DeleteAll: BasketScreenActions
}
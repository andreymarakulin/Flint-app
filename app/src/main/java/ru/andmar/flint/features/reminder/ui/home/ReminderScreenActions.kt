package ru.andmar.flint.features.reminder.ui.home

import ru.andmar.flint.features.label.domain.model.LabelDetails
import ru.andmar.flint.features.note.ui.home.NoteScreenActions
import ru.andmar.flint.features.reminder.domain.model.ReminderDetails
import ru.andmar.flint.features.reminder.ui.components.ReminderAction

sealed interface ReminderScreenActions {
    data class UpdateSelectedReminderDetails(val reminderDetails: ReminderDetails): ReminderScreenActions
    data class ReminderActions(val reminderAction: ReminderAction): ReminderScreenActions
    data class EditLabel(val labelDetails: LabelDetails): ReminderScreenActions
    object DismissError: ReminderScreenActions
}
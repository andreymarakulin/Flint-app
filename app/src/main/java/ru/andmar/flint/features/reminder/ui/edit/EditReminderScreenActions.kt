package ru.andmar.flint.features.reminder.ui.edit

import ru.andmar.flint.features.reminder.domain.model.ReminderDetails
import ru.andmar.flint.features.reminder.ui.entry.EntryReminderScreenActions

sealed interface EditReminderScreenActions {
    data class UpdateReminderScreenDetails(val reminderDetails: ReminderDetails): EditReminderScreenActions
    data class UpdateIsRepeat(val isRepeat: Boolean): EditReminderScreenActions
    data class UpdateRepeatInterval(val repeatInterval: String): EditReminderScreenActions
    object EditReminderScreen: EditReminderScreenActions
    object DismissError: EditReminderScreenActions
}
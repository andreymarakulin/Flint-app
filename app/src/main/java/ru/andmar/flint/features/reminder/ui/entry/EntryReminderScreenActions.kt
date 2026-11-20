package ru.andmar.flint.features.reminder.ui.entry

import ru.andmar.flint.features.reminder.domain.model.ReminderDetails

sealed interface EntryReminderScreenActions {
    data class UpdateReminderScreenDetails(val reminderDetails: ReminderDetails): EntryReminderScreenActions
    data class UpdateIsRepeat(val isRepeat: Boolean): EntryReminderScreenActions
    data class UpdateRepeatInterval(val repeatInterval: String): EntryReminderScreenActions
    object CreateReminderScreen: EntryReminderScreenActions
    object DismissError: EntryReminderScreenActions
}

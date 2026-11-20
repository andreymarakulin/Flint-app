package ru.andmar.flint.features.reminder.ui.edit

import ru.andmar.flint.core.ui.FlintActions
import ru.andmar.flint.features.reminder.domain.model.ReminderDetails

data class EditReminderUiState(
    val reminderDetails: ReminderDetails = ReminderDetails(),
    val cancelReminderDetails: ReminderDetails = ReminderDetails(),
    val flintActions: FlintActions = FlintActions.Default,
    val repeatInterval: String = "Каждый час",
    val isRepeat: Boolean = false,
    val isAction: Boolean = false
)
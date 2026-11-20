package ru.andmar.flint.features.reminder.data.repository

import androidx.compose.ui.text.style.TextDecoration.Companion.combine
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import ru.andmar.flint.core.data.DefaultFirestoreClient
import ru.andmar.flint.features.label.data.model.LabelItem
import ru.andmar.flint.features.label.data.toLabelDetails
import ru.andmar.flint.features.label.domain.model.LabelDetails
import ru.andmar.flint.features.reminder.data.toReminderDetails
import ru.andmar.flint.features.reminder.data.toReminderItem
import ru.andmar.flint.features.reminder.domain.model.ReminderDetails

class ReminderRepository(
    private val firestoreClient: DefaultFirestoreClient
) {

    suspend fun createReminder(reminderDetails: ReminderDetails) {
        firestoreClient.setReminderItem(reminderDetails.toReminderItem())
    }
    suspend fun editReminder(reminderDetails: ReminderDetails) {
        firestoreClient.setReminderItem(reminderDetails.toReminderItem())
    }
    suspend fun deleteReminder(reminderDetails: ReminderDetails) {
        firestoreClient.deleteReminderItem(reminderDetails.id)
    }

    suspend fun updateReminderDoneState(reminderId: String) {
        firestoreClient.updateReminderDoneState(reminderId)
    }
    suspend fun getReminderByIdOnce(reminderId: String): ReminderDetails {
        val reminderItem = firestoreClient.getReminderItemOnce(reminderId)
        val labelItem: LabelItem? = if (reminderItem.labelId.isNotBlank()) {
            firestoreClient.getLabelItemOnce(reminderItem.labelId)
        } else null

        return reminderItem.toReminderDetails { labelItem?.toLabelDetails() ?: LabelDetails() }
    }

    fun getReminderById(reminderId: String): Flow<ReminderDetails> = combine(
        firestoreClient.getReminderItem(reminderId),
        firestoreClient.getLabelItems()
    ) { reminder, labels ->
        val labelsMap = labels.associateBy { it.id }

        reminder.toReminderDetails { labelId -> labelsMap[labelId]?.toLabelDetails() ?: LabelDetails() }
    }
    fun getReminders(): Flow<List<ReminderDetails>> = combine(
        firestoreClient.getReminderItems(),
        firestoreClient.getLabelItems()
    ) { reminders, labels ->
        val labelsMap = labels.associateBy { it.id }

        reminders.map { reminderItem ->
            reminderItem.toReminderDetails { labelId -> labelsMap[labelId]?.toLabelDetails() ?: LabelDetails() }
        }
    }
}
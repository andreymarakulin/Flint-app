package ru.andmar.flint.features.reminder.ui.entry

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.andmar.flint.core.ui.FlintActions
import ru.andmar.flint.features.reminder.domain.model.combineDateAndTime
import ru.andmar.flint.features.reminder.domain.model.isReminderAction
import ru.andmar.flint.features.reminder.domain.usecase.EntryReminderUseCase
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.hours

class EntryReminderViewModel(
    private val entryReminderUseCase: EntryReminderUseCase
): ViewModel() {

    private val _entryReminderUiState = MutableStateFlow(EntryReminderUiState())
    val entryReminderUiState: StateFlow<EntryReminderUiState> = _entryReminderUiState

    fun onActions(entryReminderScreenActions: EntryReminderScreenActions) {
        when(entryReminderScreenActions) {
            is EntryReminderScreenActions.UpdateReminderScreenDetails -> {
                val reminderDetails = entryReminderScreenActions.reminderDetails
                val reminderDate = combineDateAndTime(
                    reminderDetails.date,
                    reminderDetails.hours,
                    reminderDetails.minutes
                )
                _entryReminderUiState.update {
                    it.copy(
                        reminderDetails = entryReminderScreenActions
                            .reminderDetails.copy(reminderDate = reminderDate),
                        isAction = isReminderAction(reminderDetails)
                    )
                }
            }
            is EntryReminderScreenActions.UpdateIsRepeat -> {
                _entryReminderUiState.update {
                    it.copy(isRepeat = entryReminderScreenActions.isRepeat)
                }
            }
            is EntryReminderScreenActions.UpdateRepeatInterval -> {
                _entryReminderUiState.update {
                    it.copy(repeatInterval = entryReminderScreenActions.repeatInterval)
                }
            }
            is EntryReminderScreenActions.CreateReminderScreen -> {
                val uiState = _entryReminderUiState.value
                flintActions {
                    entryReminderUseCase.createReminder(
                        _entryReminderUiState.value
                            .reminderDetails
                            .copy(
                                repeat = uiState.isRepeat,
                                repeatInterval = when(uiState.repeatInterval) {
                                    "Каждый час" -> 1.hours.inWholeMilliseconds
                                    "Каждый день" -> 1.days.inWholeMilliseconds
                                    "Каждую неделю" -> 7.days.inWholeMilliseconds
                                    "Каждый месяц" -> 30.days.inWholeMilliseconds
                                    else -> 365.days.inWholeMilliseconds
                                }
                            )
                    )
                }
            }
            is EntryReminderScreenActions.DismissError -> {
                _entryReminderUiState.update {
                    it.copy(flintActions = FlintActions.Default)
                }
            }
        }
    }

   private fun flintActions(action: suspend () -> Result<Unit>) {
       viewModelScope.launch {
           _entryReminderUiState.update {
               it.copy(flintActions = FlintActions.Loading)
           }
           action().onSuccess {
               _entryReminderUiState.update {
                   it.copy(flintActions = FlintActions.Success)
               }
           }.onFailure { e ->
               _entryReminderUiState.update {
                   it.copy(flintActions = FlintActions.Error(e.message ?: "Error"))
               }
           }
       }
   }
}
package ru.andmar.flint.features.reminder.ui.edit

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.andmar.flint.core.ui.FlintActions
import ru.andmar.flint.features.reminder.domain.model.combineDateAndTime
import ru.andmar.flint.features.reminder.domain.model.isReminderAction
import ru.andmar.flint.features.reminder.domain.usecase.EditReminderUseCase
import ru.andmar.flint.navigation.NavigationRoutes
import kotlin.time.Duration.Companion.days
import kotlin.time.Duration.Companion.hours

class EditReminderViewModel(
    private val editReminderUseCase: EditReminderUseCase,
    savedStateHandle: SavedStateHandle
): ViewModel() {

    private val reminderId: String = savedStateHandle.toRoute<NavigationRoutes.EditReminderScreenRoute>().reminderId

    private val _editReminderUiState = MutableStateFlow(EditReminderUiState())
    val editReminderUiState: StateFlow<EditReminderUiState> = _editReminderUiState

    init {
        viewModelScope.launch {
            val reminderDetails = editReminderUseCase.getReminderById(reminderId)
            _editReminderUiState.update {
                it.copy(
                    reminderDetails = reminderDetails,
                    cancelReminderDetails = reminderDetails
                )
            }
        }
    }

    fun onActions(editReminderScreenActions: EditReminderScreenActions) {
        when(editReminderScreenActions) {
            is EditReminderScreenActions.UpdateReminderScreenDetails -> {
                val reminderDetails = editReminderScreenActions.reminderDetails
                val reminderDate = combineDateAndTime(
                    reminderDetails.date,
                    reminderDetails.hours,
                    reminderDetails.minutes
                )
                _editReminderUiState.update {
                    it.copy(
                        reminderDetails = editReminderScreenActions.reminderDetails.copy(
                            reminderDate = reminderDate,
                            done = false
                        ),
                        isAction = isReminderAction(editReminderScreenActions.reminderDetails)
                    )
                }
            }
            is EditReminderScreenActions.UpdateIsRepeat -> {
                _editReminderUiState.update {
                    it.copy(isRepeat = editReminderScreenActions.isRepeat)
                }
            }
            is EditReminderScreenActions.UpdateRepeatInterval -> {
                _editReminderUiState.update {
                    it.copy(repeatInterval = editReminderScreenActions.repeatInterval)
                }
            }
            is EditReminderScreenActions.EditReminderScreen -> {
                val uiState = _editReminderUiState.value
                flintActions {
                    editReminderUseCase.editReminder(
                        reminderDetails = _editReminderUiState.value
                            .reminderDetails
                            .copy(
                                repeat = uiState.isRepeat,
                                repeatInterval = when (uiState.repeatInterval) {
                                    "Каждый час" -> 1.hours.inWholeMilliseconds
                                    "Каждый день" -> 1.days.inWholeMilliseconds
                                    "Каждую неделю" -> 7.days.inWholeMilliseconds
                                    "Каждый месяц" -> 30.days.inWholeMilliseconds
                                    else -> 365.days.inWholeMilliseconds
                                }
                            ),
                        cancelReminderDetails = _editReminderUiState.value.cancelReminderDetails
                    )
                }
            }
            is EditReminderScreenActions.DismissError -> {
                _editReminderUiState.update {
                    it.copy(flintActions = FlintActions.Default)
                }
            }
        }
    }

    private fun flintActions(action: suspend () -> Result<Unit>) {
        viewModelScope.launch {
            _editReminderUiState.update {
                it.copy(flintActions = FlintActions.Loading)
            }
            action().onSuccess {
                _editReminderUiState.update {
                    it.copy(flintActions = FlintActions.Success)
                }
            }.onFailure { e ->
                _editReminderUiState.update {
                    it.copy(flintActions = FlintActions.Error(e.message ?: "Error"))
                }
            }
        }
    }
}
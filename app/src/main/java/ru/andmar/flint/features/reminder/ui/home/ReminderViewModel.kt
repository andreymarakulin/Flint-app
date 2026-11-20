package ru.andmar.flint.features.reminder.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.andmar.flint.core.ui.FlintActions
import ru.andmar.flint.features.label.domain.model.LabelDetails
import ru.andmar.flint.features.label.domain.usecase.LabelUseCase
import ru.andmar.flint.features.label.ui.home.LabelDetailsListState
import ru.andmar.flint.features.reminder.domain.model.ReminderDetails
import ru.andmar.flint.features.reminder.domain.usecase.ReminderActionsUseCase
import ru.andmar.flint.features.reminder.domain.usecase.ReminderUseCase
import ru.andmar.flint.features.reminder.ui.components.ReminderAction
import kotlin.collections.emptyList

class ReminderViewModel(
    private val reminderUseCase: ReminderUseCase,
    private val reminderActionsUseCase: ReminderActionsUseCase,
    private val labelUseCase: LabelUseCase
): ViewModel() {

    private val _reminderUiState = MutableStateFlow(ReminderUiState())
    val reminderUiState: StateFlow<ReminderUiState> = _reminderUiState
    private val _reminderUiAction = Channel<ReminderUiAction>()
    val reminderUiAction = _reminderUiAction.receiveAsFlow()

    val choiceLabelDetailsList: StateFlow<List<LabelDetails>> =
        labelUseCase.getLabels().map { labelDetails ->
            labelDetails.filter { it.choice }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = emptyList()
        )

    val reminderDetailsList: StateFlow<List<ReminderDetails>> =
        reminderUseCase.getReminders().map { reminderDetails ->
            reminderDetails.filter { !it.archive }.filter{ !it.deleted }.filter { !it.security }.sortedWith(
                compareByDescending<ReminderDetails> { it.fix }
                    .thenByDescending { it.updateTime }
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val reminderDetailsListState: StateFlow<ReminderDetailsListState> = combine(
        choiceLabelDetailsList,
        reminderDetailsList
    ) { labels, reminders ->
        val filteredReminderByLabel = if (labels.isNotEmpty()) {
            val labelIds = labels.map { it.id }.toSet()
            reminders.filter { it.labelDetails.id in labelIds }
        } else reminders

        val (done, active) = filteredReminderByLabel.partition { it.done }
        ReminderDetailsListState(
            reminderDetailsList = active,
            reminderDetailsDoneList = done
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ReminderDetailsListState()
    )

    val labelDetailsListState: StateFlow<LabelDetailsListState> =
        labelUseCase.getLabels().map { labelDetails ->
            LabelDetailsListState(
                labelDetails.filter { !it.archive }.filter{ !it.deleted }.filter { !it.security }.sortedWith(
                    compareByDescending<LabelDetails> { it.fix }
                        .thenByDescending { it.updateTime }
                )
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = LabelDetailsListState()
        )


    fun onActions(reminderScreenActions: ReminderScreenActions) {
        when(reminderScreenActions) {
            is ReminderScreenActions.UpdateSelectedReminderDetails -> {
                _reminderUiState.update {
                    it.copy(selelctedReminderDetails = reminderScreenActions.reminderDetails)
                }
            }
            is ReminderScreenActions.ReminderActions -> {
                when(val reminderAction = reminderScreenActions.reminderAction) {
                    is ReminderAction.FixReminder -> {

                    }
                    is ReminderAction.DoneReminder -> {
                        flintAction {
                            reminderActionsUseCase.fixReminder(reminderAction.reminderDetails)
                        }
                    }
                    is ReminderAction.HighlightReminder -> {
                        flintAction {
                            reminderActionsUseCase.highlightReminder(reminderAction.reminderDetails)
                        }
                    }
                    is ReminderAction.ArchiveReminder -> {
                        flintAction {
                            reminderActionsUseCase.archiveReminder(reminderAction.reminderDetails)
                        }
                    }
                    is ReminderAction.SecurityReminder -> {
                        flintAction {
                            reminderActionsUseCase.securityReminder(reminderAction.reminderDetails)
                        }
                    }
                    is ReminderAction.EditLabel -> {
                        viewModelScope.launch {
                            _reminderUiAction.send(ReminderUiAction.ChoiceLabelSheet)
                        }
                    }
                    is ReminderAction.EditReminder -> {
                        viewModelScope.launch {
                            _reminderUiAction.send(
                                ReminderUiAction.EditReminder(
                                    reminderAction.reminderId
                                )
                            )
                        }
                    }
                    is ReminderAction.DeleteReminder -> {
                        flintAction {
                            reminderActionsUseCase.deleteReminder(reminderAction.reminderDetails)
                        }
                        viewModelScope.launch {
                            _reminderUiAction.send(
                                ReminderUiAction
                                    .ShowDeleteSnackbar(reminderAction.reminderDetails)
                            )
                        }
                    }
                    is ReminderAction.RestoreReminder -> {
                        flintAction {
                            reminderActionsUseCase.deleteReminder(reminderAction.reminderDetails)
                        }
                    }
                }
            }
            is ReminderScreenActions.EditLabel -> {
                flintAction {
                    reminderActionsUseCase.editLabel(
                        _reminderUiState.value.selelctedReminderDetails,
                        reminderScreenActions.labelDetails
                    )
                }
            }
            is ReminderScreenActions.DismissError -> {
                _reminderUiState.update {
                    it.copy(flintActions = FlintActions.Default)
                }
            }
        }
    }

    private fun flintAction(action: suspend () -> Result<Unit>) {
        viewModelScope.launch {
            _reminderUiState.update {
                it.copy(flintActions = FlintActions.Loading)
            }
            action().onSuccess {
                _reminderUiState.update {
                    it.copy(flintActions = FlintActions.Success)
                }
            }.onFailure { e ->
                _reminderUiState.update {
                    it.copy(flintActions = FlintActions.Error(e.message ?: "Error"))
                }
            }
        }
    }
}
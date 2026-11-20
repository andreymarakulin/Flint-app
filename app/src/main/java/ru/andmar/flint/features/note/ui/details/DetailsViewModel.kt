package ru.andmar.flint.features.note.ui.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.andmar.flint.core.ui.FlintActions
import ru.andmar.flint.features.category.domain.model.CategoryDetails
import ru.andmar.flint.features.label.domain.model.LabelDetails
import ru.andmar.flint.features.label.domain.usecase.LabelUseCase
import ru.andmar.flint.features.label.ui.home.LabelDetailsListState
import ru.andmar.flint.features.note.domain.usecase.DetailsUseCase
import ru.andmar.flint.features.note.domain.usecase.NoteActionsUseCase
import ru.andmar.flint.features.note.ui.components.NoteAction
import ru.andmar.flint.features.note.ui.home.NoteScreenActions
import ru.andmar.flint.features.note.ui.home.NoteUiAction
import ru.andmar.flint.features.todo.domain.model.TodoDetails
import ru.andmar.flint.features.todo.domain.usecase.TodoActionsUseCase
import ru.andmar.flint.features.todo.ui.components.TodoAction
import ru.andmar.flint.features.todo.ui.home.TodoDetailsState
import ru.andmar.flint.navigation.NavigationRoutes
import kotlin.collections.map
import kotlin.collections.toSet

class DetailsViewModel(
    private val detailsUseCase: DetailsUseCase,
    private val noteActionsUseCase: NoteActionsUseCase,
    private val todoActionsUseCase: TodoActionsUseCase,
    private val labelUseCase: LabelUseCase,
    savedStateHandle: SavedStateHandle
): ViewModel() {

    private val noteId: String = savedStateHandle.toRoute<NavigationRoutes.DetailsScreenRoute>().noteId

    val labelDetailsListState: StateFlow<LabelDetailsListState> =
        labelUseCase.getLabels().map { labelDetails ->
            LabelDetailsListState(
                labelDetails.filter { !it.archive }.filter { !it.deleted }.sortedWith(
                    compareByDescending<LabelDetails> { it.fix }
                        .thenByDescending { it.updateTime }
                )
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = LabelDetailsListState()
        )

    val detailsState: StateFlow<DetailsState> =
        detailsUseCase.getNoteById(noteId).map { noteDetails ->
            DetailsState(noteDetails)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DetailsState()
        )

    val todoDetailsState: StateFlow<TodoDetailsState> =
        detailsUseCase.getTodos().map { todoItems ->
            //.filter { it.noteId == noteId }
            val filteredList = todoItems.asSequence().filter { it.noteId == noteId }.filter { !it.archive }
                .filter { !it.deleted }.filter { !it.security }.sortedWith(
                    compareByDescending<TodoDetails> { it.fix }
                        .thenByDescending { it.updateTime }
                ).toList()
            val (done, active) = filteredList.partition { it.done }

            val whoDoneProCent = if(filteredList.isNotEmpty()) {
                (done.size * 100) / filteredList.size
            } else 0

            TodoDetailsState(
                todoDetailsList = active,
                todoDetailsDoneList = done,
                whoDoneProCent = whoDoneProCent
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(),
            initialValue = TodoDetailsState()
        )


    private val _detailsUiState = MutableStateFlow(DetailsUiState())
    val detailsUiState: StateFlow<DetailsUiState> = _detailsUiState

    private val _detailsUiAction = Channel<DetailsUiAction>()
    val detailsUiAction = _detailsUiAction.receiveAsFlow()


    fun onActions(detailsScreenActions: DetailsScreenActions) {
        when(detailsScreenActions) {
            is DetailsScreenActions.NoteActions -> {
                when(val noteAction = detailsScreenActions.noteAction) {
                    is NoteAction.FixNote -> {
                        flintAction {
                            noteActionsUseCase.fixNote(noteAction.noteDetails)
                        }
                    }
                    is NoteAction.DoneNote -> {
                        flintAction {
                            noteActionsUseCase.doneNote(noteAction.noteDetails)
                        }
                    }
                    is NoteAction.HighlightNote -> {
                        flintAction {
                            noteActionsUseCase.highlightNote(noteAction.noteDetails)
                        }
                    }
                    is NoteAction.ArchiveNote -> {
                        flintAction {
                            noteActionsUseCase.archiveNote(noteAction.noteDetails)
                        }
                    }
                    is NoteAction.SecurityNote -> {
                        flintAction {
                            noteActionsUseCase.securityNote(noteAction.noteDetails)
                        }
                    }
                    is NoteAction.EditLabel -> {
                        viewModelScope.launch {
                            _detailsUiAction.send(DetailsUiAction.ChoiceLabelSheet)
                        }
                    }
                    is NoteAction.EditNote -> {
                        viewModelScope.launch {
                            _detailsUiAction.send(
                                DetailsUiAction.EditNote(noteAction.noteId)
                            )
                        }
                    }
                    is NoteAction.DeleteNote -> {
                        flintAction {
                            noteActionsUseCase.deleteNote(noteAction.noteDetails)
                        }
                    }
                    is NoteAction.RestoreNote -> {

                    }
                }
            }
            is DetailsScreenActions.EditLabel -> {
                flintAction {
                    noteActionsUseCase.editLabel(
                        detailsState.value.noteDetails,
                        detailsScreenActions.labelDetails
                    )
                }
            }
            is DetailsScreenActions.DeleteNoteLabel -> {
                flintAction {
                    noteActionsUseCase.editLabel(detailsScreenActions.noteDetails, LabelDetails())
                }
            }
            is DetailsScreenActions.UnfixNote -> {
                flintAction {
                    noteActionsUseCase.fixNote(detailsScreenActions.noteDetails)
                }
            }
            is DetailsScreenActions.TodoActions -> {
                when(val todoAction = detailsScreenActions.todoAction) {
                    is TodoAction.FixTodo -> {
                        flintAction {
                            todoActionsUseCase.fixTodo(todoAction.todoDetails)
                        }
                    }
                    is TodoAction.DoneTodo -> {
                        flintAction {
                            todoActionsUseCase.doneTodo(todoAction.todoDetails)
                        }
                    }
                    is TodoAction.HighlightTodo -> {
                        flintAction {
                            todoActionsUseCase.highlightTodo(todoAction.todoDetails)
                        }
                    }
                    is TodoAction.ArchiveTodo -> {
                        flintAction {
                            todoActionsUseCase.archiveTodo(todoAction.todoDetails)
                        }
                    }
                    is TodoAction.SecurityTodo -> {
                        flintAction {
                            todoActionsUseCase.securityTodo(todoAction.todoDetails)
                        }
                    }
                    is TodoAction.EditTodo -> {
                        viewModelScope.launch {
                            _detailsUiAction.send(
                                DetailsUiAction.EditTodo(todoAction.todoId)
                            )
                        }
                    }
                    is TodoAction.DeleteTodo -> {
                        flintAction {
                            todoActionsUseCase.deleteTodo(todoAction.todoDetails)
                        }
                    }
                }
            }
            is DetailsScreenActions.DoneTodo -> {
                flintAction {
                    todoActionsUseCase.doneTodo(detailsScreenActions.todoDetails)
                }
            }
            is DetailsScreenActions.DismissError -> {
                _detailsUiState.update {
                    it.copy(flintActions = FlintActions.Default)
                }
            }
        }
    }

    private fun flintAction(action: suspend () -> Result<Unit>) {
        viewModelScope.launch {
            _detailsUiState.update { uiState ->
                uiState.copy(flintActions = FlintActions.Loading)
            }
            action().onSuccess {
                _detailsUiState.update { it.copy(flintActions = FlintActions.Success) }
            }.onFailure { e ->
                _detailsUiState.update { it.copy(flintActions = FlintActions.Error(e.message ?:"Error")) }
            }
        }
    }
}
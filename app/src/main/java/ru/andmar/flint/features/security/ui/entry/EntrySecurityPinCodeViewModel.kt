package ru.andmar.flint.features.security.ui.entry

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.andmar.flint.core.ui.FlintActions
import ru.andmar.flint.features.security.domain.usecase.EntrySecurityPinCodeUseCase

class EntrySecurityPinCodeViewModel(
    private val entrySecurityPinCodeUseCase: EntrySecurityPinCodeUseCase
): ViewModel() {

    private val _entrySecurityPinCodeUiState = MutableStateFlow(EntrySecurityPinCodeUiState())
    val entrySecurityPinCodeUiState: StateFlow<EntrySecurityPinCodeUiState> = _entrySecurityPinCodeUiState

    private val _entrySecurityPinCodeUiActions = Channel<EntrySecurityPinCodeUiActions>()
    val entrySecurityPinCodeUiActions = _entrySecurityPinCodeUiActions.receiveAsFlow()

    fun onActions(entrySecurityPinCodeScreenActions: EntrySecurityPinCodeScreenActions) {
        when(entrySecurityPinCodeScreenActions) {
            is EntrySecurityPinCodeScreenActions.UpdateSecurityPinCode -> {
                _entrySecurityPinCodeUiState.update {
                    it.copy(securityPinCode = entrySecurityPinCodeScreenActions.securityPinCode)
                }
            }
            is EntrySecurityPinCodeScreenActions.EntrySecurityPinCode -> {
                viewModelScope.launch {
                    if (_entrySecurityPinCodeUiState.value.securityPinCode ==
                        entrySecurityPinCodeUseCase.getSecurityPinCode()
                    ) {
                        _entrySecurityPinCodeUiActions.send(EntrySecurityPinCodeUiActions.SecurityScreen)
                    } else if(entrySecurityPinCodeUseCase.getSecurityPinCode() == "") {
                        _entrySecurityPinCodeUiActions.send(EntrySecurityPinCodeUiActions.EmptySecurityPinCode)
                    } else {
                        _entrySecurityPinCodeUiActions.send(EntrySecurityPinCodeUiActions.WrongSecurityPinCode)
                    }
                }
            }
        }
    }

    //задумка, убрать flintActions и сделать через UiAction диалоги загрузки и тд

    private fun flintAction(action: suspend () -> Result<Unit>) {
        viewModelScope.launch {
            _entrySecurityPinCodeUiState.update {
                it.copy(flintActions = FlintActions.Loading)
            }
            action().onSuccess {
                _entrySecurityPinCodeUiState.update {
                    it.copy(flintActions = FlintActions.Success)
                }
            }.onFailure { e ->
                _entrySecurityPinCodeUiState.update {
                    it.copy(flintActions = FlintActions.Error(e.message ?: "Error"))
                }
            }
        }
    }
}
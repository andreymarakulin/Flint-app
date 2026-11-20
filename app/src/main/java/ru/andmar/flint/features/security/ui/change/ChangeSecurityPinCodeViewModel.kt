package ru.andmar.flint.features.security.ui.change

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.andmar.flint.features.security.domain.usecase.ChangeSecurityPinCodeUseCase

class ChangeSecurityPinCodeViewModel(
    private val changeSecurityPinCodeUseCase: ChangeSecurityPinCodeUseCase
): ViewModel() {
    private val _changeSecurityPinCodeUiState = MutableStateFlow(ChangeSecurityPinCodeUiState())
    val changeSecurityPinCodeUiState: StateFlow<ChangeSecurityPinCodeUiState> = _changeSecurityPinCodeUiState

    init {
        viewModelScope.launch {
            _changeSecurityPinCodeUiState.update {
                it.copy(isSecurityPinCodeEmpty = changeSecurityPinCodeUseCase.getSecurityPinCode() == "")
            }
        }
    }

    fun onActions(changeSecurityPinCodeScreenActions: ChangeSecurityPinCodeScreenActions) {
        when(changeSecurityPinCodeScreenActions) {
            is ChangeSecurityPinCodeScreenActions.UpdateSecurityPinCode -> {
                _changeSecurityPinCodeUiState.update {
                    it.copy(securityPinCode = changeSecurityPinCodeScreenActions.securityPinCode)
                }
            }
            is ChangeSecurityPinCodeScreenActions.ChangeSecurityPinCode -> {
                flintAction {
                    changeSecurityPinCodeUseCase.createSecurityPinCode(_changeSecurityPinCodeUiState.value.securityPinCode)
                }
            }
        }
    }

    private fun flintAction(action: suspend () -> Result<Unit>) {
        viewModelScope.launch {
            _changeSecurityPinCodeUiState.update {
                it.copy()
            }
            action()
        }
    }
}
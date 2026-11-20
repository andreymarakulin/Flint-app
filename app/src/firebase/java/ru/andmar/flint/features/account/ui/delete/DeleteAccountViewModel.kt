package ru.andmar.flint.features.account.ui.delete

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.andmar.flint.core.ui.FlintActions
import ru.andmar.flint.features.account.domain.model.AuthDetails
import ru.andmar.flint.features.account.domain.usecase.DeleteAccountUseCase

class DeleteAccountViewModel(
    private val deleteAccountUseCase: DeleteAccountUseCase
): ViewModel() {

    private val _deleteAccountUiState = MutableStateFlow(DeleteAccountUiState())
    val deleteAccountUiState: StateFlow<DeleteAccountUiState> = _deleteAccountUiState

    fun onActions(deleteAccountScreenActions: DeleteAccountScreenActions) {
        when(deleteAccountScreenActions) {
            is DeleteAccountScreenActions.UpdateAuthDetails -> {
                _deleteAccountUiState.update {
                    it.copy(
                        authDetails = deleteAccountScreenActions.authDetails,
                        isAction = deleteAccountAction(deleteAccountScreenActions.authDetails)
                    )
                }
            }
            is DeleteAccountScreenActions.DeleteAccount -> {
                flintAction {
                    deleteAccountUseCase.deleteAccount(
                        _deleteAccountUiState.value.authDetails
                    )
                }
            }
        }
    }

    fun flintAction(action: suspend () -> Result<Unit>) {
        viewModelScope.launch {
            _deleteAccountUiState.update {
                it.copy(flintActions = FlintActions.Loading)
            }
            action().onSuccess {
                _deleteAccountUiState.update {
                    it.copy(flintActions = FlintActions.Success)
                }
            }.onFailure { e ->
                _deleteAccountUiState.update {
                    it.copy(flintActions = FlintActions.Error(e.message ?: "Error"))
                }
            }
        }
    }
}

fun deleteAccountAction(authDetails: AuthDetails): Boolean {
    return with(authDetails) {
        email.isNotBlank() && password.isNotBlank()
    }
}
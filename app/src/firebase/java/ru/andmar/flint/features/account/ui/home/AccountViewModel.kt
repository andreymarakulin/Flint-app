package ru.andmar.flint.features.account.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.andmar.flint.core.ui.FlintActions
import ru.andmar.flint.features.account.data.repository.AccountRepository
import ru.andmar.flint.features.account.domain.usecase.AccountUseCase

class AccountViewModel(
    private val accountUseCase: AccountUseCase
): ViewModel() {

    private val _accountUiState = MutableStateFlow(AccountUiState())
    val accountUiState: StateFlow<AccountUiState> = _accountUiState

    private val _accountUiActions = Channel<AccountUiActions>()
    val accountUiActions = _accountUiActions.receiveAsFlow()

    init {
        viewModelScope.launch {
            _accountUiState.update {
                it.copy(userDetails = accountUseCase.getUserDetails())
            }
        }
    }

    fun onActions(accountScreenActions: AccountScreenActions) {
        when(accountScreenActions) {
            is AccountScreenActions.EditEmail -> {
                viewModelScope.launch {
                    _accountUiActions.send(AccountUiActions.UpdateEmail)
                }
            }
            is AccountScreenActions.EditPassword -> {
                viewModelScope.launch {
                    _accountUiActions.send(AccountUiActions.UpdatePassword)
                }
            }
            is AccountScreenActions.SignOutDialog -> {
                viewModelScope.launch {
                    _accountUiActions.send(AccountUiActions.SignOutDialog)
                }
            }
            is AccountScreenActions.SignOut -> {
                flintAction {
                    accountUseCase.signOut()
                }
            }
            is AccountScreenActions.DeleteAccount -> {
                flintAction {
                    accountUseCase.deleteAccount()
                }
            }
        }
    }

    private fun flintAction(action: suspend () -> Result<Unit>) {
        viewModelScope.launch {
            _accountUiState.update { it.copy(flintActions = FlintActions.Loading) }
            action().onSuccess { _accountUiState.update { it.copy(flintActions = FlintActions.Loading) } }
                .onFailure { e -> _accountUiState.update { it.copy(flintActions = FlintActions.Error(e.message ?: "Error")) } }
        }
    }
}
package ru.andmar.flint.features.security.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.andmar.flint.features.note.domain.model.NoteDetails
import ru.andmar.flint.features.note.domain.usecase.NoteUseCase
import ru.andmar.flint.features.security.domain.usecase.SecurityUseCase

class SecurityViewModel(
    private val noteUseCase: NoteUseCase,
    private val securityUseCase: SecurityUseCase
): ViewModel() {

    private val _securityUiState = MutableStateFlow(SecurityUiState())
    val securityUiState: StateFlow<SecurityUiState> = _securityUiState

    init {
        viewModelScope.launch {
            _securityUiState.update {
                it.copy(securityPinCode = securityUseCase.getUserDetails().securityPinCode)
            }
        }
    }

    val securityContentState: StateFlow<SecurityContentState> =
        noteUseCase.getNoteDetailsList().map { noteDetails ->
            val noteDetailsList = noteDetails.filter { it.security }.sortedWith(
                compareByDescending<NoteDetails> { it.fix }
                    .thenByDescending { it.updateTime }
            )
            val (done, active) = noteDetailsList.partition { it.done }
            SecurityContentState(
                noteDetailsList = active,
                noteDetailsListWhoDone = done
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = SecurityContentState()
        )

    fun onActions(securityScreenActions: SecurityScreenActions) {
        when(securityScreenActions) {
            is SecurityScreenActions.UpdatePinCode -> {
                _securityUiState.update {
                    it.copy(entrySecurityPinCode = securityScreenActions.pinCode)
                }
            }
            is SecurityScreenActions.CreatePinCode -> {
                flintAction {
                    securityUseCase.updatePinCode(_securityUiState.value.entrySecurityPinCode)
                }
            }
            is SecurityScreenActions.EntryPinCode -> {
                _securityUiState.update {
                    it.copy(
                        isOpen = _securityUiState.value.securityPinCode ==
                                _securityUiState.value.entrySecurityPinCode
                    )
                }
            }
        }
    }

    private fun flintAction(action: suspend () -> Result<Unit>) {

    }
}
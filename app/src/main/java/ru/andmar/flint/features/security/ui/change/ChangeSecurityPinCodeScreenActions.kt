package ru.andmar.flint.features.security.ui.change

import ru.andmar.flint.features.security.ui.entry.EntrySecurityPinCodeScreenActions

sealed interface ChangeSecurityPinCodeScreenActions {
    data class UpdateSecurityPinCode(val securityPinCode: String): ChangeSecurityPinCodeScreenActions
    object ChangeSecurityPinCode: ChangeSecurityPinCodeScreenActions
}
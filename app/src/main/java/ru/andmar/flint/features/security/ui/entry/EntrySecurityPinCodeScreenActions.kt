package ru.andmar.flint.features.security.ui.entry

sealed interface EntrySecurityPinCodeScreenActions {
    data class UpdateSecurityPinCode(val securityPinCode: String): EntrySecurityPinCodeScreenActions
    object EntrySecurityPinCode: EntrySecurityPinCodeScreenActions
}
package ru.andmar.flint.features.security.ui.home

sealed interface SecurityScreenActions {
    data class UpdatePinCode(val pinCode: String): SecurityScreenActions
    object CreatePinCode: SecurityScreenActions
    object EntryPinCode: SecurityScreenActions
}
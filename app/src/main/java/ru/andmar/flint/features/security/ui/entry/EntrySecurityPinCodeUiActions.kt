package ru.andmar.flint.features.security.ui.entry

sealed interface EntrySecurityPinCodeUiActions {
    object SecurityScreen: EntrySecurityPinCodeUiActions
    object EmptySecurityPinCode: EntrySecurityPinCodeUiActions
    object WrongSecurityPinCode: EntrySecurityPinCodeUiActions
}
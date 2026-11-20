package ru.andmar.flint.features.account.ui.home

sealed interface AccountUiActions {
    object UpdateEmail: AccountUiActions
    object UpdatePassword: AccountUiActions
    object SignOutDialog: AccountUiActions
}
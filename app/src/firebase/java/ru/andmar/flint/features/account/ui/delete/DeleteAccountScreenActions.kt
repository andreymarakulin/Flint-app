package ru.andmar.flint.features.account.ui.delete

import ru.andmar.flint.features.account.domain.model.AuthDetails

sealed interface DeleteAccountScreenActions {
    data class UpdateAuthDetails(val authDetails: AuthDetails): DeleteAccountScreenActions
    object DeleteAccount: DeleteAccountScreenActions
}
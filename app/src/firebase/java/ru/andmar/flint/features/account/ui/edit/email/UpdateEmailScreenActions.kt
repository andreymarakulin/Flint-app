package ru.andmar.flint.features.account.ui.edit.email

import ru.andmar.flint.features.account.domain.model.AuthDetails

sealed interface UpdateEmailScreenActions {
    data class UpdateEmail(val email: String): UpdateEmailScreenActions
    data class UpdateAuthDetails(val authDetails: AuthDetails): UpdateEmailScreenActions
    object ChangeEmail: UpdateEmailScreenActions
}
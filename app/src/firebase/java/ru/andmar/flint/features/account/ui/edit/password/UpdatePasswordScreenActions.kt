package ru.andmar.flint.features.account.ui.edit.password

import ru.andmar.flint.features.account.domain.model.AuthDetails
import ru.andmar.flint.features.account.ui.edit.email.UpdateEmailScreenActions

sealed interface UpdatePasswordScreenActions {
    data class UpdatePassword(val password: String): UpdatePasswordScreenActions
    data class UpdateAuthDetails(val authDetails: AuthDetails): UpdatePasswordScreenActions
    object EditPassword: UpdatePasswordScreenActions
}
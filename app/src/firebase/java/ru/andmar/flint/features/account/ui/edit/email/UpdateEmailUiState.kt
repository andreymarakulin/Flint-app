package ru.andmar.flint.features.account.ui.edit.email

import ru.andmar.flint.core.ui.FlintActions
import ru.andmar.flint.features.account.domain.model.AuthDetails

data class UpdateEmailUiState(
    val email: String = "",
    val authDetails: AuthDetails = AuthDetails(),
    val flintActions: FlintActions = FlintActions.Default,
    val isChangeEmailAction: Boolean = false
)
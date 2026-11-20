package ru.andmar.flint.features.account.ui.edit.password

import ru.andmar.flint.core.ui.FlintActions
import ru.andmar.flint.features.account.domain.model.AuthDetails

data class UpdatePasswordUiState(
    val password: String = "",
    val authDetails: AuthDetails = AuthDetails(),
    val flintActions: FlintActions = FlintActions.Default,
    val isEditPasswordAction: Boolean = false
)
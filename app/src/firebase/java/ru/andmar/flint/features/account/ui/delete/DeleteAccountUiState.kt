package ru.andmar.flint.features.account.ui.delete

import ru.andmar.flint.core.ui.FlintActions
import ru.andmar.flint.features.account.domain.model.AuthDetails

data class DeleteAccountUiState(
    val authDetails: AuthDetails = AuthDetails(),
    val isAction: Boolean = false,
    val flintActions: FlintActions = FlintActions.Default
)
package ru.andmar.flint.features.security.ui.entry

import ru.andmar.flint.core.ui.FlintActions

data class EntrySecurityPinCodeUiState(
    val securityPinCode: String = "",
    val flintActions: FlintActions = FlintActions.Default
)
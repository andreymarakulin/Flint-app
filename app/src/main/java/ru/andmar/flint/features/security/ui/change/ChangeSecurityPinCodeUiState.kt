package ru.andmar.flint.features.security.ui.change

import ru.andmar.flint.core.ui.FlintActions

data class ChangeSecurityPinCodeUiState(
    val securityPinCode: String = "",
    val isSecurityPinCodeEmpty: Boolean = false,
    val flintActions: FlintActions = FlintActions.Default
)
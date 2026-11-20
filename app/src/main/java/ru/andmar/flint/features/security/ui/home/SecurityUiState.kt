package ru.andmar.flint.features.security.ui.home

data class SecurityUiState(
    val entrySecurityPinCode: String = "",
    val securityPinCode: String = "",
    val isOpen: Boolean = false
)
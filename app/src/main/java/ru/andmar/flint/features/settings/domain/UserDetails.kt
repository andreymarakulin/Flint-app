package ru.andmar.flint.features.settings.domain

data class UserDetails(
    val uid: String = "",
    val email: String = "",
    val securityPinCode: String = "",
    val andmarCoins: Int = 0,
    val improveCategory: Int = 3,
    val improveLabel: Int = 3,
    val removeAdsDays: Int = 0
)

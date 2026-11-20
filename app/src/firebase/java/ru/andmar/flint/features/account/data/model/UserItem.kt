package ru.andmar.flint.features.account.data.model

data class UserItem(
    val uid: String = "",
    val email: String = "",
    val createTime: Long = 0,
    val securityPinCode: String = "",
    val andmarCoins: Int = 0,
    val improveCategory: Int = 3,
    val improveLabel: Int = 3,
    val removeAdsDays: Int = 0
)
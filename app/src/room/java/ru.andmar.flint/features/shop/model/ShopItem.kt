package ru.andmar.flint.features.shop.model

import androidx.annotation.Keep

@Keep
data class ShopItem(
    val title: String = "",
    val category: String, //например улучшение категорий или удаление рекламы
    val cost: Int = 0
) {
    @Keep
    constructor() : this(
        title = "",
        category = "",
        cost = 0
    )
}
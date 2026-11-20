package ru.andmar.flint.features.shop.domain.model

data class ShopDetails(
    val title: String,
    val category: String, //например улучшение категорий или удаление рекламы
    val cost: Int
)
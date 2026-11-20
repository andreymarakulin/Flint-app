package ru.andmar.flint.features.shop.ui.home

interface ShopScreenActions {
    object ImproveLimitCategory: ShopScreenActions
    object ImproveLimitLabel: ShopScreenActions
    data class RemoveAds(val days: Int, val cost: Int): ShopScreenActions
}
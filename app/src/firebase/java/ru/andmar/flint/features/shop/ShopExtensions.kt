package ru.andmar.flint.features.shop

import ru.andmar.flint.features.shop.domain.model.ShopDetails
import ru.andmar.flint.features.shop.model.ShopItem

fun ShopDetails.toShopItem(): ShopItem = ShopItem(
    title = title,
    category = category,
    cost = cost
)

fun ShopItem.toShopDetails(): ShopDetails = ShopDetails(
    title = title,
    category = category,
    cost = cost
)
package ru.andmar.flint.features.shop.ui.home

import ru.andmar.flint.features.shop.domain.model.ShopDetails

data class ShopDetailsListState(
    val shopImproveList: List<ShopDetails> = emptyList(),
    val shopRemoveAdsList: List<ShopDetails> = emptyList()
)
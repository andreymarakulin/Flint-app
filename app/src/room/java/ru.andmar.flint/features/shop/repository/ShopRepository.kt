package ru.andmar.flint.features.shop.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import ru.andmar.flint.features.shop.domain.model.ShopDetails

class ShopRepository() {

    fun getShopDetails(): Flow<List<ShopDetails>> {
        return flow {  }
    }
}
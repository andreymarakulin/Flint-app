package ru.andmar.flint.features.shop.domain.usecase

import kotlinx.coroutines.flow.Flow
import ru.andmar.flint.features.shop.domain.model.ShopDetails
import ru.andmar.flint.features.shop.repository.ShopRepository

class ShopUseCase(private val shopRepository: ShopRepository) {

    fun getShopItems(): Flow<List<ShopDetails>> {
        return shopRepository.getShopDetails()
    }
}
package ru.andmar.flint.features.shop.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.andmar.flint.core.data.DefaultFirestoreClient
import ru.andmar.flint.features.shop.domain.model.ShopDetails
import ru.andmar.flint.features.shop.toShopDetails

class ShopRepository(private val firestoreClient: DefaultFirestoreClient) {

    fun getShopDetails(): Flow<List<ShopDetails>> {
        return firestoreClient.getShopItems().map { shopItems ->
            shopItems.map { shopItem ->
                shopItem.toShopDetails()
            }
        }
    }
}
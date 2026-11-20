package ru.andmar.flint.features.shop.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import ru.andmar.flint.features.settings.model.SettingsDetails
import ru.andmar.flint.features.shop.domain.usecase.GetUserDetailsUseCase
import ru.andmar.flint.features.shop.domain.usecase.ShopUseCase
import ru.andmar.flint.features.todo.ui.home.TodoDetailsState
import kotlin.collections.map
import kotlin.collections.toSet

class ShopViewModel(
    private val shopUseCase: ShopUseCase,
    private val getUserDetailsUseCase: GetUserDetailsUseCase
): ViewModel() {

    private val _shopUiState = MutableStateFlow(ShopUiState())
    val shopUiState: StateFlow<ShopUiState> = _shopUiState

    val userDetailsState: StateFlow<UserDetailsState> =
        getUserDetailsUseCase.getUserDetails().map {
            UserDetailsState(it)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = UserDetailsState()
        )

    val shopDetailsListState: StateFlow<ShopDetailsListState> =
        shopUseCase.getShopItems().map { shopDetails ->
            val filterShopDetailsByCategory = if (shopDetails.isNotEmpty()) {
                shopDetails.filter { it.category == "Улучшения" || it.category == "Отключить рекламу"}
            } else shopDetails

            val (improve, removeAds) = filterShopDetailsByCategory.partition { true }
            ShopDetailsListState(improve, removeAds)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = ShopDetailsListState()
        )

    fun onActions(shopScreenActions: ShopScreenActions) {
        when(shopScreenActions) {
            is ShopScreenActions.ImproveLimitCategory -> {}
            is ShopScreenActions.ImproveLimitLabel -> {}
        }
    }
}
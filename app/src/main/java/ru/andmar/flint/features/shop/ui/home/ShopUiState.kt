package ru.andmar.flint.features.shop.ui.home

import ru.andmar.flint.core.ui.FlintActions
import ru.andmar.flint.features.settings.model.SettingsDetails

data class ShopUiState(
    val flintActions: FlintActions = FlintActions.Default,
    val settingsDetails: SettingsDetails = SettingsDetails()
)
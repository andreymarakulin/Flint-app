package ru.andmar.flint.features.settings.data

import ru.andmar.flint.features.settings.data.model.SettingsItem
import ru.andmar.flint.features.settings.model.SettingsDetails

fun SettingsDetails.toSettingsItem(): SettingsItem = SettingsItem(
    id = id,
)

fun SettingsItem.toSettingsDetails(): SettingsDetails = SettingsDetails(
    id = id,
)
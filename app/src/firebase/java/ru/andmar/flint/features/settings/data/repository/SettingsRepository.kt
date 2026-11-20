package ru.andmar.flint.features.settings.data.repository

import ru.andmar.flint.core.data.DefaultFirestoreClient
import ru.andmar.flint.features.settings.data.model.SettingsItem
import ru.andmar.flint.features.settings.data.toSettingsDetails
import ru.andmar.flint.features.settings.data.toSettingsItem
import ru.andmar.flint.features.settings.model.SettingsDetails

class SettingsRepository(private val firestoreClient: DefaultFirestoreClient) {

    suspend fun createSettings(settingsDetails: SettingsDetails) = firestoreClient.setSettingsItem(settingsDetails.toSettingsItem())

    suspend fun editSettings(settingsDetails: SettingsDetails) = firestoreClient.setSettingsItem(settingsDetails.toSettingsItem())
}
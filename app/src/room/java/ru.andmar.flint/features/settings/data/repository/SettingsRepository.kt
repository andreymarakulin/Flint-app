package ru.andmar.flint.features.settings.data.repository

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import ru.andmar.flint.core.data.FlintDao
import ru.andmar.flint.features.settings.data.model.SettingsItem
import ru.andmar.flint.features.settings.data.toSettingsDetails
import ru.andmar.flint.features.settings.data.toSettingsItem
import ru.andmar.flint.features.settings.model.SettingsDetails

class SettingsRepository(private val flintDao: FlintDao) {

    suspend fun createSettings(settingsDetails: SettingsDetails) = flintDao.insertSettingsItem(settingsDetails.toSettingsItem())

    suspend fun editSettings(settingsDetails: SettingsDetails) = flintDao.updateSettingsItem(settingsDetails.toSettingsItem())
    suspend fun updatePinCode(settingsId: String, pinCode: String) = flintDao.updatePinCode(settingsId, pinCode)
    suspend fun getSettingsItemOnce(settingsId: String): SettingsDetails =
        flintDao.getSettingsItemById(settingsId)
            .map { settingsItem ->
                val settingsDetails = if (settingsItem == null) {
                    flintDao.insertSettingsItem(SettingsItem(id = "default"))
                    SettingsDetails()
                } else {
                    settingsItem.toSettingsDetails()
                }
                settingsDetails
            }.first()
}
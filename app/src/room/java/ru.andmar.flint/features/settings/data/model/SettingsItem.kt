package ru.andmar.flint.features.settings.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "settings_item")
data class SettingsItem(
    @PrimaryKey
    val  id: String = "default",
    val securityPinCode: String = ""
)
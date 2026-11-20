package ru.andmar.flint.features.reminder.data.model

import androidx.annotation.Keep

@Keep
data class ReminderItem(
    val id: String = "",
    val labelId: String = "",
    val title: String = "",
    val text: String = "",
    val color: String = "",
    val fix: Boolean = false,
    val done: Boolean = false,
    val highlight: Boolean = false,
    val deleted: Boolean = false,
    val archive: Boolean = false,
    val security: Boolean = false,
    val devicesName: List<String> = emptyList(),
    val reminderDate: Long = 0L,
    val repeatInterval: Long = 0L,
    val createTime: Long = 0L,
    val updateTime: Long = 0L
) {

    @Keep
    constructor() : this(
        id = "",
        labelId = "",
        title = "",
        text = "",
        color = "",
        fix = false,
        done = false,
        highlight = false,
        deleted = false,
        archive = false,
        security = false,
        devicesName = emptyList(),
        reminderDate = 0L,
        repeatInterval = 0L,
        createTime = 0L,
        updateTime = 0L
    )
}
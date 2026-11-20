package ru.andmar.flint.features.reminder.data

import ru.andmar.flint.features.label.domain.model.LabelDetails
import ru.andmar.flint.features.reminder.data.model.ReminderItem
import ru.andmar.flint.features.reminder.domain.model.ReminderDetails

fun ReminderDetails.toReminderItem(): ReminderItem = ReminderItem(
    id = id,
    labelId = this.labelDetails.id,
    title = title,
    text = text,
    color = color,
    fix = fix,
    done = done,
    highlight = highlight,
    deleted = deleted,
    archive = archive,
    security = security,
    devicesName = devicesName,
    reminderDate = reminderDate,
    repeatInterval = repeatInterval,
    createTime = createTime,
    updateTime = System.currentTimeMillis()
)

suspend fun ReminderItem.toReminderDetails(
    getLabel: suspend (String) -> LabelDetails
): ReminderDetails = ReminderDetails(
    id = id,
    labelDetails = getLabel(this.labelId),
    title = title,
    text = text,
    color = color,
    fix = fix,
    done = done,
    highlight = highlight,
    deleted = deleted,
    archive = archive,
    security = security,
    devicesName = devicesName,
    reminderDate = reminderDate,
    repeatInterval = repeatInterval,
    createTime = createTime,
    updateTime = updateTime
)
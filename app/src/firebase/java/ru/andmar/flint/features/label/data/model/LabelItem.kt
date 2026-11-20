package ru.andmar.flint.features.label.data.model

import androidx.annotation.Keep

@Keep
data class LabelItem(
    val id: String = "",
    val title: String = "",
    val text: String = "",
    val color: String = "",
    val fix: Boolean = false,
    val done: Boolean = false,
    val highlight: Boolean = false,
    val deleted: Boolean = false,
    val archive: Boolean = false,
    val security: Boolean = false,
    val choice: Boolean = false,
    val createTime: Long = 0L,
    val updateTime: Long = 0L
) {

    @Keep
    constructor() : this(
        id = "",
        title = "",
        text = "",
        color = "",
        fix = false,
        done = false,
        highlight = false,
        deleted = false,
        archive = false,
        security = false,
        choice = false,
        createTime = 0L,
        updateTime = 0L
    )
}
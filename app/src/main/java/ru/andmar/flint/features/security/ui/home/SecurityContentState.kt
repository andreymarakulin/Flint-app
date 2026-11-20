package ru.andmar.flint.features.security.ui.home

import ru.andmar.flint.features.note.domain.model.NoteDetails

data class SecurityContentState(
    val noteDetailsList: List<NoteDetails> = emptyList(),
    val noteDetailsListWhoDone: List<NoteDetails> = emptyList(),
)
package ru.andmar.flint.features.archive.ui

import ru.andmar.flint.core.ui.FlintActions
import ru.andmar.flint.features.category.domain.model.CategoryDetails
import ru.andmar.flint.features.label.domain.model.LabelDetails
import ru.andmar.flint.features.note.domain.model.NoteDetails
import ru.andmar.flint.features.reminder.domain.model.ReminderDetails
import ru.andmar.flint.features.todo.domain.model.TodoDetails

data class ArchiveUiState(
    val flintActions: FlintActions = FlintActions.Default,
    val selectedCategoryDetails: CategoryDetails = CategoryDetails(),
    val selectedNoteDetails: NoteDetails = NoteDetails(),
    val selectedTodoDetails: TodoDetails = TodoDetails(),
    val selectedLabelDetails: LabelDetails = LabelDetails(),
    val selectedReminderDetails: ReminderDetails = ReminderDetails()
)
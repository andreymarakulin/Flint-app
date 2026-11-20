package ru.andmar.flint.core.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import ru.andmar.flint.features.category.data.model.CategoryItem
import ru.andmar.flint.features.label.data.model.LabelItem
import ru.andmar.flint.features.note.data.model.NoteItem
import ru.andmar.flint.features.reminder.data.model.ReminderItem
import ru.andmar.flint.features.settings.data.model.SettingsItem
import ru.andmar.flint.features.todo.data.model.TodoItem


@Dao
interface FlintDao {

    //Category
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCategoryItem(categoryItem: CategoryItem)
    @Update
    suspend fun updateCategoryItem(categoryItem: CategoryItem)
    @Delete
    suspend fun deleteCategoryItem(categoryItem: CategoryItem)
    @Query("SELECT * FROM category_item WHERE id = :categoryId")
    fun getCategoryItemById(categoryId: String): Flow<CategoryItem>
    @Query("SELECT * FROM category_item")
    fun getCategoryItems(): Flow<List<CategoryItem>>

    //Note
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNoteItem(noteItem: NoteItem)
    @Update
    suspend fun updateNoteItem(noteItem: NoteItem)
    @Delete
    suspend fun deleteNoteItem(noteItem: NoteItem)
    @Query("SELECT * FROM note_item WHERE id = :noteId")
    fun getNoteItemById(noteId: String): Flow<NoteItem>
    @Query("SELECT * FROM note_item")
    fun getNoteItems(): Flow<List<NoteItem>>

    //Todo
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTodoItem(todoItem: TodoItem)
    @Update
    suspend fun updateTodoItem(todoItem: TodoItem)
    @Delete
    suspend fun deleteTodoItem(todoItem: TodoItem)
    @Query("SELECT * FROM todo_item WHERE id = :todoId")
    fun getTodoItemById(todoId: String): Flow<TodoItem>
    @Query("SELECT * FROM todo_item")
    fun getTodoItems(): Flow<List<TodoItem>>

    //Label
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLabelItem(labelItem: LabelItem)
    @Update
    suspend fun updateLabelItem(labelItem: LabelItem)
    @Delete
    suspend fun deleteLabelItem(labelItem: LabelItem)
    @Query("SELECT * FROM label_item WHERE id = :labelId")
    fun getLabelItemById(labelId: String): Flow<LabelItem>
    @Query("SELECT * FROM label_item")
    fun getLabelItems(): Flow<List<LabelItem>>

    //Reminder
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReminderItem(reminderItem: ReminderItem)
    @Update
    suspend fun updateReminderItem(reminderItem: ReminderItem)
    @Delete
    suspend fun deleteReminderItem(reminderItem: ReminderItem)
    @Query("SELECT * FROM reminder_item WHERE id = :reminderId")
    fun getReminderItemById(reminderId: String): Flow<ReminderItem>
    @Query("SELECT * FROM reminder_item")
    fun getReminderItems(): Flow<List<ReminderItem>>

    //Settings
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSettingsItem(settingsItem: SettingsItem)
    @Update
    suspend fun updateSettingsItem(settingsItem: SettingsItem)
    @Delete
    suspend fun deleteSettingsItem(settingsItem: SettingsItem)
    @Query("UPDATE settings_item SET securityPinCode = :pinCode WHERE id = :settingsId")
    suspend fun updatePinCode(settingsId: String, pinCode: String)
    @Query("SELECT * FROM settings_item WHERE id = :settingsId")
    fun getSettingsItemById(settingsId: String): Flow<SettingsItem?>
}
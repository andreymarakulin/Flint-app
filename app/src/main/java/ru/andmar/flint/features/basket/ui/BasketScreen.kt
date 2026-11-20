package ru.andmar.flint.features.basket.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SheetState
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel
import ru.andmar.flint.R
import ru.andmar.flint.core.ui.components.DefaultTopAppBar
import ru.andmar.flint.features.category.ui.components.CategoryActionsSheet
import ru.andmar.flint.features.category.ui.components.cards.BasketCategoryDetailsCard
import ru.andmar.flint.features.category.ui.home.CategoryScreenActions
import ru.andmar.flint.features.label.ui.components.LabelActionsSheet
import ru.andmar.flint.features.label.ui.components.cards.BasketLabelDetailsCard
import ru.andmar.flint.features.label.ui.home.LabelScreenActions
import ru.andmar.flint.features.note.ui.components.NoteActionsSheet
import ru.andmar.flint.features.note.ui.components.cards.BasketNoteDetailsCard
import ru.andmar.flint.features.note.ui.home.NoteScreenActions
import ru.andmar.flint.features.reminder.ui.components.ReminderActionSheet
import ru.andmar.flint.features.reminder.ui.components.cards.BasketReminderDetailsCard
import ru.andmar.flint.features.reminder.ui.home.ReminderScreenActions
import ru.andmar.flint.features.todo.ui.components.TodoActionsSheet
import ru.andmar.flint.features.todo.ui.components.cards.BasketTodoDetailsCard
import ru.andmar.flint.features.todo.ui.home.TodoScreenActions

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BasketScreen(
    viewModel: BasketViewModel = koinViewModel(),
    onNavBack: () -> Unit
) {

    val basketContentState = viewModel.basketContentState.collectAsStateWithLifecycle()
    val basketUiState = viewModel.basketUiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            DefaultTopAppBar(
                title = stringResource(R.string.basket_title),
                navIcon = R.drawable.arrow_back,
                onNavIcon = onNavBack,
                actionsIcon = R.drawable.delete,
                onActions = { viewModel.onActions(BasketScreenActions.DeleteAll) }
            )
        }
    ) { contentPadding ->
        BasketBody(
            contentPadding = contentPadding,
            contentState = basketContentState.value,
            basketUiState = basketUiState.value
        ) { viewModel.onActions(it) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BasketBody(
    contentPadding: PaddingValues,
    contentState: BasketContentState,
    basketUiState: BasketUiState,
    onActions: (BasketScreenActions) -> Unit
) {

    val scope = rememberCoroutineScope()
    val tabRowList = listOf("Category", "Notes", "Todos", "Labels", "Reminders")

    val pagerState = rememberPagerState() { tabRowList.size }

    val categoryActionsSheetState: SheetState = rememberModalBottomSheetState()
    var showCategoryActionsSheet by rememberSaveable { mutableStateOf(false) }

    val noteActionsSheetState: SheetState = rememberModalBottomSheetState()
    var showNoteActionsSheet by rememberSaveable { mutableStateOf(false) }

    val todoActionsSheetState: SheetState = rememberModalBottomSheetState()
    var showTodoActionsSheet by rememberSaveable { mutableStateOf(false) }

    val labelActionsSheetState: SheetState = rememberModalBottomSheetState()
    var showLabelActionsSheet by rememberSaveable { mutableStateOf(false) }

    val reminderActionsSheetState: SheetState = rememberModalBottomSheetState()
    var showReminderActionsSheet by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize()
            .padding(contentPadding)
    ) {
        PrimaryScrollableTabRow(selectedTabIndex = pagerState.currentPage) {
            tabRowList.forEachIndexed { index, title ->
                Tab(
                    selected = pagerState.currentPage == index,
                    onClick = { scope.launch { pagerState.animateScrollToPage(index) } },
                    text = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = title
                            )
                        }
                    },
                    modifier = Modifier.clip(RoundedCornerShape(20.dp))
                )
            }
        }
        HorizontalPager(
            state = pagerState,
            verticalAlignment = Alignment.Top,
            modifier = Modifier
                .fillMaxSize()
        ) { pager ->
            when(pager) {
                0 -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(
                            key = { it.lazyKey },
                            items = contentState.categories
                        ) { categoryDetails ->
                            BasketCategoryDetailsCard(
                                modifier = Modifier.animateItem(),
                                categoryDetails = categoryDetails
                            ) { showCategoryActionsSheet = true }
                        }
                        item {
                            Box(
                                modifier = Modifier.height(60.dp)
                            )
                        }
                    }
                }
                1 -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(
                            key = { it.lazyKey },
                            items = contentState.notes
                        ) { noteDetails ->
                            BasketNoteDetailsCard(
                                modifier = Modifier.animateItem(),
                                noteDetails = noteDetails
                            ) { showNoteActionsSheet = true }
                        }
                        item {
                            Box(
                                modifier = Modifier.height(60.dp)
                            )
                        }
                    }
                }
                2 -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(
                            key = { it.lazyKey },
                            items = contentState.todos
                        ) { todoDetails ->
                            BasketTodoDetailsCard(
                                modifier = Modifier.animateItem(),
                                todoDetails = todoDetails
                            ) { showTodoActionsSheet = true }
                        }
                        item {
                            Box(
                                modifier = Modifier.height(60.dp)
                            )
                        }
                    }
                }
                3 -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(
                            key = { it.lazyKey },
                            items = contentState.labels
                        ) { labelDetails ->
                            BasketLabelDetailsCard(
                                modifier = Modifier.animateItem(),
                                labelDetails = labelDetails
                            ) { showLabelActionsSheet = true }
                        }
                        item {
                            Box(
                                modifier = Modifier.height(60.dp)
                            )
                        }
                    }
                }
                4 -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(
                            key = { it.lazyKey },
                            items = contentState.reminders
                        ) { reminderDetails ->
                            BasketReminderDetailsCard(
                                modifier = Modifier.animateItem(),
                                reminderDetails = reminderDetails
                            ) { showReminderActionsSheet = true }
                        }
                        item {
                            Box(
                                modifier = Modifier.height(60.dp)
                            )
                        }
                    }
                }
            }
        }
    }

    if (showCategoryActionsSheet) {
        CategoryActionsSheet(
            sheetState = categoryActionsSheetState,
            categoryDetails = basketUiState.selectedCategoryDetails,
            onActions = { onActions(BasketScreenActions.CategoryActions(it)) }
        ) {
            scope.launch { categoryActionsSheetState.hide() }.invokeOnCompletion {
                showCategoryActionsSheet = false
            }
        }
    }
    if (showNoteActionsSheet) {
        NoteActionsSheet(
            sheetState = noteActionsSheetState,
            noteDetails = basketUiState.selectedNoteDetails,
            onActions = { onActions(BasketScreenActions.NoteActions(it)) }
        ) {
            scope.launch { noteActionsSheetState.hide() }.invokeOnCompletion {
                showNoteActionsSheet = false
            }
        }
    }
    if (showTodoActionsSheet) {
        TodoActionsSheet(
            sheetState = todoActionsSheetState,
            todoDetails = basketUiState.selectedTodoDetails,
            onActions = { onActions(BasketScreenActions.TodoActions(it)) }
        ) {
            scope.launch { todoActionsSheetState.hide() }.invokeOnCompletion {
                showTodoActionsSheet = false
            }
        }
    }
    if (showLabelActionsSheet) {
        LabelActionsSheet(
            sheetState = labelActionsSheetState,
            labelDetails = basketUiState.selectedLabelDetails,
            onActions = { onActions(BasketScreenActions.LabelActions(it)) }
        ) {
            scope.launch { labelActionsSheetState.hide() }.invokeOnCompletion {
                showLabelActionsSheet = false
            }
        }
    }
    if (showReminderActionsSheet) {
        ReminderActionSheet(
            sheetState = reminderActionsSheetState,
            reminderDetails = basketUiState.selectedReminderDetails,
            onActions = { onActions(BasketScreenActions.ReminderActions(it)) }
        ) {
            scope.launch { reminderActionsSheetState.hide() }.invokeOnCompletion {
                showReminderActionsSheet = false
            }
        }
    }
}
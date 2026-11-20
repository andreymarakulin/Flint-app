package ru.andmar.flint.features.security.ui.entry

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel
import ru.andmar.flint.R
import ru.andmar.flint.core.ui.FlintActions
import ru.andmar.flint.core.ui.components.DefaultModalSheetItem
import ru.andmar.flint.core.ui.components.DefaultTextField
import ru.andmar.flint.core.ui.components.DefaultTopAppBar
import ru.andmar.flint.core.ui.components.PasswordTextField
import ru.andmar.flint.core.ui.components.button.DefaultButton
import ru.andmar.flint.core.ui.components.dialog.DefaultLoadingDialog
import ru.andmar.flint.core.ui.components.dialog.ErrorDialog
import ru.andmar.flint.core.ui.components.dialog.WarningDialog
import ru.andmar.flint.core.ui.components.text.DefaultScreenText
import ru.andmar.flint.navigation.NavigationRoutes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntrySecurityPinCodeScreen(
    viewModel: EntrySecurityPinCodeViewModel = koinViewModel(),
    onNavigationRoutes: (NavigationRoutes) -> Unit,
    onNavBack: () -> Unit
) {

    val entrySecurityPinCodeUiState = viewModel.entrySecurityPinCodeUiState.collectAsStateWithLifecycle()
    var isShowWrongPinCodeDialog by rememberSaveable { mutableStateOf(false) }
    var isShowEmptyPinCodeDialog by rememberSaveable { mutableStateOf(false) }

    val scope = rememberCoroutineScope()
    val changeSecurityPinCodeSheetState = rememberModalBottomSheetState()
    var isShowChangeSecurityPinCodeSheet by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        topBar = {
            DefaultTopAppBar(
                title = "Security",
                navIcon = R.drawable.arrow_back,
                navDes = "back",
                onNavIcon = onNavBack,
                actionsIcon = R.drawable.more_vert,
                actionsDes = null,
                onActions = { isShowChangeSecurityPinCodeSheet = true }
            )
        }
    ) { contentPadding ->
        EntrySecurityPinCodeBody(
            contentPaddingValues = contentPadding,
            entrySecurityPinCodeUiState = entrySecurityPinCodeUiState.value
        ) { viewModel.onActions(it) }
    }

    LaunchedEffect(viewModel.entrySecurityPinCodeUiActions) {
        viewModel.entrySecurityPinCodeUiActions.collect { navigationEffect ->
            when(navigationEffect) {
                is EntrySecurityPinCodeUiActions.SecurityScreen -> {
                    onNavigationRoutes(NavigationRoutes.SecurityScreenRoute)
                }
                is EntrySecurityPinCodeUiActions.EmptySecurityPinCode -> {
                    isShowEmptyPinCodeDialog = true
                }
                is EntrySecurityPinCodeUiActions.WrongSecurityPinCode -> {
                    isShowWrongPinCodeDialog = true
                }
            }
        }
    }

    if (isShowEmptyPinCodeDialog) {
        WarningDialog(
            message = "Видимо, Вы не создавали код, нажмине чтобы это сделать",
            onConfirm = { onNavigationRoutes(NavigationRoutes.ChangeSecurityPinCodeScreenRoute) }
        ) { isShowEmptyPinCodeDialog = false }
    }

    if (isShowWrongPinCodeDialog) {
        WarningDialog(
            message = "Вы ввели не правильный код",
            onConfirm = {}
        ) { isShowWrongPinCodeDialog = false }
    }

    if (isShowChangeSecurityPinCodeSheet) {
        ChangeSecurityPinCodeMenuSheet(
            sheetState = changeSecurityPinCodeSheetState,
            onChangeSecurityPinCode = { onNavigationRoutes(NavigationRoutes.ChangeSecurityPinCodeScreenRoute) }
        ) {
            scope.launch { changeSecurityPinCodeSheetState.hide() }.invokeOnCompletion {
                isShowChangeSecurityPinCodeSheet = false
            }
        }
    }
}

@Composable
fun EntrySecurityPinCodeBody(
    contentPaddingValues: PaddingValues,
    entrySecurityPinCodeUiState: EntrySecurityPinCodeUiState,
    onActions: (EntrySecurityPinCodeScreenActions) -> Unit
) {

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = contentPaddingValues
    ) {
        item {
            DefaultScreenText("Вкддите код")
        }
        item {
            EntrySecurityPinCodeForm(pinCode = entrySecurityPinCodeUiState.securityPinCode) {
                onActions(EntrySecurityPinCodeScreenActions.UpdateSecurityPinCode(it))
            }
        }
        item {
            DefaultButton(
                title = "Продолжить"
            ) { onActions(EntrySecurityPinCodeScreenActions.EntrySecurityPinCode) }
        }
    }
}

@Composable
fun EntrySecurityPinCodeForm(
    pinCode: String,
    updatePinCode: (String) -> Unit
) {
    PasswordTextField(
        value = pinCode,
        maxLiens = 1,
        label = stringResource(R.string.password_label),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword)
    ) { pinCode -> updatePinCode(pinCode) }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChangeSecurityPinCodeMenuSheet(
    sheetState: SheetState,
    onChangeSecurityPinCode: () -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        sheetState = sheetState,
        onDismissRequest = onDismiss
    ) {
        DefaultModalSheetItem(
            title = R.string.app_name,
            icon = R.drawable.edit
        ) {
            onChangeSecurityPinCode()
            onDismiss()
        }
    }
}

@Composable
@Preview(showBackground = true)
fun PreviewSecurityPinCodeForm() {
    EntrySecurityPinCodeForm(
        pinCode = "0843",
        updatePinCode = {}
    )
}
package ru.andmar.flint.features.security.ui.change

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import ru.andmar.flint.R
import ru.andmar.flint.core.ui.components.DefaultTopAppBar
import ru.andmar.flint.core.ui.components.button.DefaultButton
import ru.andmar.flint.core.ui.components.text.DefaultScreenText
import ru.andmar.flint.features.security.ui.entry.EntrySecurityPinCodeForm
import ru.andmar.flint.navigation.NavigationRoutes

@Composable
fun ChangeSecurityPinCodeScreen(
    viewModel: ChangeSecurityPinCodeViewModel = koinViewModel(),
    onNavigationRoutes: (NavigationRoutes) -> Unit,
    onNavBack: () -> Unit
) {

    val changeSecurityPinCodeUiState = viewModel.changeSecurityPinCodeUiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            DefaultTopAppBar(
                title = "Блокнот",
                navIcon = R.drawable.arrow_back,
                navDes = "back",
                onNavIcon = onNavBack
            )
        }
    ) { contentPadding ->
        ChangeSecurityPinCodeBody(
            contentPaddingValues = contentPadding,
            changeSecurityPinCodeUiState = changeSecurityPinCodeUiState.value
        ) { viewModel.onActions(it) }
    }
}

@Composable
fun ChangeSecurityPinCodeBody(
    contentPaddingValues: PaddingValues,
    changeSecurityPinCodeUiState: ChangeSecurityPinCodeUiState,
    onActions: (ChangeSecurityPinCodeScreenActions) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = contentPaddingValues
    ) {
        item {
            DefaultScreenText("Введите код, чтобы создать его")
        }
        item {
            EntrySecurityPinCodeForm(pinCode = changeSecurityPinCodeUiState.securityPinCode) {
                onActions(ChangeSecurityPinCodeScreenActions.UpdateSecurityPinCode(it))
            }
        }
        item {
            DefaultButton(
                title = "Продолжить"
            ) { onActions(ChangeSecurityPinCodeScreenActions.ChangeSecurityPinCode) }
        }
    }
}

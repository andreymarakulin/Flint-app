package ru.andmar.flint.features.account.ui.delete

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel
import ru.andmar.flint.R
import ru.andmar.flint.core.ui.components.DefaultTopAppBar

@Composable
fun DeleteAccountScreen(
    viewModel: DeleteAccountViewModel = koinViewModel(),
    onNavBack: () -> Unit
) {
    val deleteAccountUiState = viewModel.deleteAccountUiState.collectAsStateWithLifecycle()
    Scaffold(
        topBar = {
            DefaultTopAppBar(
                title = stringResource(R.string.account_title),
                navIcon = R.drawable.arrow_back,
                navDes = null,
                onNavIcon = onNavBack
            )
        }
    ) { contentPadding ->
        DeleteAccountBody(
            contentPaddingValues = contentPadding,
            deleteAccountUiState = deleteAccountUiState.value
        )
    }
}

@Composable
fun DeleteAccountBody(
    contentPaddingValues: PaddingValues,
    deleteAccountUiState: DeleteAccountUiState
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = contentPaddingValues
    ) {

    }
}
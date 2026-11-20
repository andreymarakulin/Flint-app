package ru.andmar.flint.features.account.ui.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import ru.andmar.flint.R
import ru.andmar.flint.core.ui.ModalSheetItem
import ru.andmar.flint.core.ui.components.DefaultModalSheetItem
import ru.andmar.flint.core.ui.components.DefaultTopAppBar
import ru.andmar.flint.core.ui.components.dialog.WarningDialog
import ru.andmar.flint.features.account.ui.components.AccountInfoCard
import ru.andmar.flint.features.settings.domain.UserDetails
import ru.andmar.flint.navigation.NavigationRoutes
import kotlin.collections.forEach

@Composable
fun AccountScreen(
    viewModel: AccountViewModel = koinViewModel(),
    onNavigationRoutes: (NavigationRoutes) -> Unit,
    onNavBack: () -> Unit
) {

    val accountUiState = viewModel.accountUiState.collectAsStateWithLifecycle()

    var isShowSignOutWarningDialog by rememberSaveable { mutableStateOf(false) }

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
        AccountBody(
            contentPaddingValues = contentPadding,
            accountUiState = accountUiState.value
        ) { viewModel.onActions(it) }
    }

    LaunchedEffect(viewModel.accountUiActions) {
        viewModel.accountUiActions.collect { accountUiActions ->
            when(accountUiActions) {
                is AccountUiActions.UpdateEmail -> {
                    onNavigationRoutes(NavigationRoutes.UpdateEmailScreenRoute)
                }
                is AccountUiActions.UpdatePassword -> {
                    onNavigationRoutes(NavigationRoutes.UpdatePasswordScreenRoute)
                }
                is AccountUiActions.SignOutDialog -> {
                    isShowSignOutWarningDialog = true
                }
            }
        }
    }

    if (isShowSignOutWarningDialog) {
        WarningDialog(
            message = "Вы действительно хотите выйти из аккаунта?",
            isOnlyDismiss = false,
            onConfirm = { viewModel.onActions(AccountScreenActions.SignOut) },
            onDismiss = { isShowSignOutWarningDialog = false }
        )
    }
}

@Composable
fun AccountBody(
    contentPaddingValues: PaddingValues,
    accountUiState: AccountUiState,
    onActions: (AccountScreenActions) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = contentPaddingValues
    ) {
        item {
            AccountInfoCard(accountUiState.userDetails)
        }
        item {
            AccountActions(accountUiState.userDetails) {
                onActions(it)
            }
        }
    }
}

@Composable
fun AccountActions(
    userDetails: UserDetails,
    onActions: (AccountScreenActions) -> Unit
) {
    Column() {
        Text(
            text = "Actions",
            modifier = Modifier.padding(10.dp)
        )
        accountActionsItems(userDetails) { onActions(it) }.forEach { item ->
            DefaultModalSheetItem(
                title = item.title,
                icon = item.icon,
                description = item.description
            ) { item.onClick() }
        }
    }
}

fun accountActionsItems(
    userDetails: UserDetails,
    onActions: (AccountScreenActions) -> Unit
): List<ModalSheetItem> = listOf(
    ModalSheetItem(
        title = R.string.edit_email_title,
        icon = R.drawable.edit,
        description = null
    ) { onActions(AccountScreenActions.EditEmail) },
    ModalSheetItem(
        title = R.string.edit_password_title,
        icon = R.drawable.edit,
        description = null
    ) { onActions(AccountScreenActions.EditPassword) },
    ModalSheetItem(
        title = R.string.sign_out_title,
        icon = R.drawable.logout,
        description = null
    ) {onActions(AccountScreenActions.SignOutDialog) },
    ModalSheetItem(
        title = R.string.delete_account_title,
        icon = R.drawable.delete,
        description = null
    ) { onActions(AccountScreenActions.DeleteAccount) }
)

@Composable
@Preview(showBackground = true)
fun PreviewAccountScreen() {
    AccountInfoCard(
        userDetails = UserDetails(
            uid = "dskcnsdlncsncsc",
            email = "anjnjcbsdcbhd@dsj.com"
        )
    )
}
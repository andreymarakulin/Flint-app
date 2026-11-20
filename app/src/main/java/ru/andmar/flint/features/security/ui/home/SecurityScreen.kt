package ru.andmar.flint.features.security.ui.home

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import ru.andmar.flint.R
import ru.andmar.flint.core.ui.components.DefaultTextField
import ru.andmar.flint.core.ui.components.DefaultTopAppBar
import ru.andmar.flint.core.ui.components.button.DefaultButton
import ru.andmar.flint.core.ui.components.text.DefaultScreenText
import ru.andmar.flint.features.note.ui.components.cards.NoteDetailsCard
import ru.andmar.flint.features.security.ui.entry.EntrySecurityPinCodeForm
import ru.andmar.flint.navigation.NavigationRoutes

@Composable
fun SecurityScreen(
    viewModel: SecurityViewModel = koinViewModel(),
    onNavigationRoutes: (NavigationRoutes) -> Unit,
    onNavBack: () -> Unit
) {

    val securityUiState = viewModel.securityUiState.collectAsStateWithLifecycle()
    val securityContentState = viewModel.securityContentState.collectAsStateWithLifecycle()

    var snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        topBar = {
            DefaultTopAppBar(
                title = "Блокнот",
                navIcon = R.drawable.arrow_back,
                navDes = "back",
                onNavIcon = onNavBack
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onNavigationRoutes(NavigationRoutes.EntryNoteScreenRoute("", true)) }
            ) {
                Icon(
                    painter = painterResource(R.drawable.add),
                    contentDescription = null
                )
            }
        }
    ) { contentPadding ->
        SecurityBody(
            contentPaddingValues = contentPadding,
            securityUiState = securityUiState.value,
            securityContentState = securityContentState.value,
            onNavigationRoutes = onNavigationRoutes
        ) { viewModel.onActions(it) }
    }
}

@Composable
fun SecurityBody(
    contentPaddingValues: PaddingValues,
    securityUiState: SecurityUiState,
    securityContentState: SecurityContentState,
    onNavigationRoutes: (NavigationRoutes) -> Unit,
    onActions: (SecurityScreenActions) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = contentPaddingValues
    ) {
        items(
            key = { it.lazyKey },
            items = securityContentState.noteDetailsList
        ) { noteDetails ->
            NoteDetailsCard(
                modifier = Modifier.animateItem(),
                noteDetails = noteDetails,
                onClickCard = { onNavigationRoutes(NavigationRoutes.DetailsScreenRoute(it, true)) },
                onClickActions = { }
            )
        }
        item {
            AnimatedVisibility(securityContentState.noteDetailsListWhoDone.isNotEmpty()) {
                Text(
                    text = "Выполненные",
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
        items(
            key = { it.lazyKey },
            items = securityContentState.noteDetailsListWhoDone
        ) { noteDetails ->
            NoteDetailsCard(
                modifier = Modifier.animateItem(),
                noteDetails = noteDetails,
                onClickCard = { onNavigationRoutes(NavigationRoutes.DetailsScreenRoute(it, true)) },
                onClickActions = { }
            )
        }
        item {
            Box(
                modifier = Modifier.height(60.dp)
            )
        }
    }
}
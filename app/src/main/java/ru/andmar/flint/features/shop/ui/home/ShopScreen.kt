package ru.andmar.flint.features.shop.ui.home

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import ru.andmar.flint.R
import ru.andmar.flint.core.ui.components.DefaultTopAppBar
import ru.andmar.flint.features.shop.domain.model.ShopDetails

@Composable
fun ShopScreen(
    viewModel: ShopViewModel = koinViewModel(),
    onNavBack: () -> Unit
) {

    val shopUiState = viewModel.shopUiState.collectAsStateWithLifecycle()
    val userDetailsState = viewModel.userDetailsState.collectAsStateWithLifecycle()
    val shopDetailsListState = viewModel.shopDetailsListState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            DefaultTopAppBar(
                title = stringResource(R.string.archive_title),
                navIcon = R.drawable.arrow_back,
                onNavIcon = onNavBack
            )
        }
    ) { contentPadding ->
        ShopBody(
            contentPadding = contentPadding,
            shopUiState = shopUiState.value,
            userDetailsState = userDetailsState.value,
            shopDetailsListState = shopDetailsListState.value
        )
    }
}

@Composable
fun ShopBody(
    contentPadding: PaddingValues,
    shopUiState: ShopUiState,
    userDetailsState: UserDetailsState,
    shopDetailsListState: ShopDetailsListState
) {

    LazyColumn(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = contentPadding
    ) {
        item {
            Text(
                text = userDetailsState.userDetails.andmarCoins.toString(),
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(15.dp)
            )
        }
        item {
            OutlinedButton(
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
            ) {
                Text("Смотреть рекламу")
            }
        }

        item {
            Text(
                text = "Улучшения",
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(10.dp)
            )
        }
        items(shopDetailsListState.shopImproveList) { item ->
            ShopItemCard(
                title = item.title,
                cost = item.cost.toString()
            )
        }
        item {
            Text(
                text = "Убрать рекламу",
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(10.dp)
            )
        }
        items(shopDetailsListState.shopRemoveAdsList) { item ->
            ShopItemCard(
                title = item.title,
                cost = item.cost.toString()
            )
        }
    }
}

@Composable
fun ShopItemCard(
    title: String,
    cost: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = title,
                modifier = Modifier.padding(10.dp)
            )
            Text(
                text = cost,
                modifier = Modifier.padding(10.dp)
            )
        }
    }
}


/*
val shopItemList = listOf(
    ShopDetails(
        title = "Увеличить лимит категорий на 1",
        category = "improve",
        cost = "10"
    ),
    ShopDetails(
        title = "Увеличить лимит ярлыков на 1",
        category = "improve",
        cost = "10"
    ),
    ShopDetails(
        title = "Отключить рекламу на 1 день",
        category = "remove ads",
        cost = "5"
    ),
    ShopDetails(
        title = "Отключить рекламу на неделю",
        category = "remove ads",
        cost = "50"
    ),
    ShopDetails(
        title = "Отключить рекламу на месяц",
        category = "remove ads",
        cost = "150"
    ),
    ShopDetails(
        title = "Отключить рекламу на год",
        category = "remove ads",
        cost = "1500"
    ),
    ShopDetails(
        title = "Отключить рекламу навсегда",
        category = "remove ads",
        cost = "10000"
    )
)

 */
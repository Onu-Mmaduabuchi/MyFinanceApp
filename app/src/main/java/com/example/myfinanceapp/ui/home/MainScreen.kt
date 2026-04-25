package com.example.myfinanceapp.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myfinanceapp.R
import com.example.myfinanceapp.core.components.ActionButtonSection
import com.example.myfinanceapp.core.components.CardSection
import com.example.myfinanceapp.core.components.ExpenseItem
import com.example.myfinanceapp.core.components.HeaderSection
import com.example.myfinanceapp.data.repository.MainRepository
import com.example.myfinanceapp.domain.ExpenseDomain
import com.example.myfinanceapp.ui.theme.MyFinanceAppTheme

@Composable
fun MainScreen(
    expenses: List<ExpenseDomain>,
    onCardClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.background),
    ) {
        LazyColumn(
            modifier = Modifier
                .padding(top = 32.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            item {
                HeaderSection(
                    name = "DevDroid",
                    email = "mmaduabuchionu@yahoo.com",
                    profileImgPainter = painterResource(R.drawable.men)
                )
            }

            item {
                CardSection(
                    onClick = onCardClick
                )
            }

            item {
                ActionButtonSection()
            }

            items(expenses) { item -> ExpenseItem(item) }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    MyFinanceAppTheme {
        MainScreen(
            expenses = MainRepository().items,
            onCardClick = {}
        )
    }
}

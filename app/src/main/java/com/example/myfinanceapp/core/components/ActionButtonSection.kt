package com.example.myfinanceapp.core.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myfinanceapp.R
import com.example.myfinanceapp.ui.theme.MyFinanceAppTheme

@Composable
fun ActionButtonSection() {
    Row(
        modifier = Modifier
            .padding(vertical = 16.dp)
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ActionButton(R.drawable.btn_1, stringResource(R.string.deposit))
        ActionButton(R.drawable.btn_2, stringResource(R.string.withdraw))
        ActionButton(R.drawable.btn_3, stringResource(R.string.add_card))
        ActionButton(R.drawable.btn_4, stringResource(R.string.view_all))
    }
}

@Preview
@Composable
fun ActionButtonSectionPreview() {
    MyFinanceAppTheme {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ActionButtonSection()
        }
    }
}
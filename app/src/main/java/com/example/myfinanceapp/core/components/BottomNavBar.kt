package com.example.myfinanceapp.core.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myfinanceapp.R
import com.example.myfinanceapp.navigation.AppRoute
import com.example.myfinanceapp.ui.theme.MyFinanceAppTheme

@Composable
fun BottomNavigationBar(
//    onItemSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedRoute by rememberSaveable { mutableStateOf(AppRoute.WalletScreen.route) }

    NavigationBar(
        containerColor = colorResource(R.color.lightBlue),
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .height(60.dp)
    ) {
        NavigationBarItem(
            selected = selectedRoute == AppRoute.WalletScreen.route,
            onClick = { selectedRoute = AppRoute.WalletScreen.route },
            icon = {
                Icon(
                    painter = painterResource(R.drawable.wallet),
                    contentDescription = null
                )
            },
            label = { Text(text = "Home") },
            modifier = Modifier.padding(4.dp)
        )
        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = {
                Icon(
                    painter = painterResource(R.drawable.market),
                    contentDescription = null
                )
            },
            label = { Text("Market") },
            modifier = Modifier.padding(4.dp)
        )
        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = {
                Icon(
                    painter = painterResource(R.drawable.trade),
                    contentDescription = null
                )
            },
            label = { Text("Trade") },
            modifier = Modifier.padding(4.dp)
        )

        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = {
                Icon(
                    painter = painterResource(R.drawable.futures),
                    contentDescription = null
                )
            },
            label = { Text("Futures") },
            modifier = Modifier.padding(4.dp)
        )
        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = {
                Icon(
                    painter = painterResource(R.drawable.profile),
                    contentDescription = null
                )
            },
            label = { Text("Profile") },
            modifier = Modifier.padding(4.dp)
        )
    }
}

@Preview
@Composable
fun BottomNavBarPreview() {
    MyFinanceAppTheme {
        BottomNavigationBar()
    }
}
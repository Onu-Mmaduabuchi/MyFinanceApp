package com.example.myfinanceapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myfinanceapp.ui.ViewModel.MainViewModel
import com.example.myfinanceapp.ui.home.MainScreen
import com.example.myfinanceapp.ui.report.ReportScreen

@Composable
fun AppNavHost(
    navHostController: NavHostController,
    mainViewModel: MainViewModel,
    modifier: Modifier
) {
    NavHost(
        navController = navHostController,
        startDestination = AppRoute.WalletScreen.route,
    ) {
        composable(
            route = AppRoute.WalletScreen.route
        ) {
            MainScreen(
                expenses = mainViewModel.loadData(),
                onCardClick = { navHostController.navigate(AppRoute.ReportScreen.route) },
                modifier = modifier
            )
        }

        composable(
            route = AppRoute.ReportScreen.route
        ) {
            ReportScreen(
                budgets = mainViewModel.loadBudget(),
                onBackClick = { navHostController.popBackStack() },
                modifier = Modifier
            )
        }
    }
}
package com.example.myfinanceapp.navigation

sealed class AppRoute(val route: String) {
    object IntroScreen : AppRoute("intro")
    object WalletScreen : AppRoute("wallet")
    object MarketScreen : AppRoute("market")
    object ReportScreen : AppRoute("report")
    object TradeScreen : AppRoute("trade")
    object FuturesScreen : AppRoute("futures")
    object ProfileScreen : AppRoute("profile")
}
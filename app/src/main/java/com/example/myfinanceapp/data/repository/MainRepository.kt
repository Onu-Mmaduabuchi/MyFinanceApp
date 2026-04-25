package com.example.myfinanceapp.data.repository

import com.example.myfinanceapp.domain.BudgetDomain
import com.example.myfinanceapp.domain.ExpenseDomain

open class MainRepository {
    val items = mutableListOf<ExpenseDomain>(
        ExpenseDomain("Restaurant", 573.12, "restaurant", "17 Jun 2025 19:15"),
        ExpenseDomain("McDonald", 573.12, "mcdonald", "16 Jun 2025 13:57"),
        ExpenseDomain("Cinema", 573.12, "cinema", "16 Jun 2025 20:45"),
        ExpenseDomain("Restaurant", 573.12, "restaurant", "15 Jun 2025 22:18")
    )

    val budgets = mutableListOf<BudgetDomain>(
        BudgetDomain("Home Load", 1200.0, 80.8),
        BudgetDomain("Subscription", 1200.0, 10.0),
        BudgetDomain("Car Loan", 1200.0, 30.0),
        BudgetDomain("Dodge Challenger", 1200.0, 99.9),
    )

}
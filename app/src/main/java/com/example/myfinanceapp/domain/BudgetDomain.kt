package com.example.myfinanceapp.domain

data class BudgetDomain(
    val title: String,
    val price: Double = 0.0,
    val percentage: Double = 0.0
)

package com.example.myfinanceapp.ui.ViewModel

import androidx.lifecycle.ViewModel
import com.example.myfinanceapp.data.repository.MainRepository

class MainViewModel( val repo: MainRepository ): ViewModel() {
    constructor(): this(MainRepository())

    fun loadData() = repo.items

    fun loadBudget() = repo.budgets
}
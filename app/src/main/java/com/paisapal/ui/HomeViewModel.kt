package com.paisapal.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.paisapal.data.local.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class HomeViewModel(private val db: AppDatabase) : ViewModel() {
    val expenses = db.expenseDao().getAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val groups = db.groupDao().getAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val balances = expenses.map { list ->
        list.groupBy { it.person }.mapValues { (_, v) -> v.sumOf { it.amount } }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    fun addExpense(person: String, amount: Double, note: String, groupId: Long = 0) {
        viewModelScope.launch { db.expenseDao().insert(Expense(person = person, amount = amount, note = note, groupId = groupId)) }
    }

    fun deleteExpense(e: Expense) { viewModelScope.launch { db.expenseDao().delete(e) } }
}
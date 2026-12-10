package com.paisapal.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.paisapal.ui.HomeViewModel

@Composable
fun AddExpenseScreen(vm: HomeViewModel, nav: NavController) {
    var person by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    Column(Modifier.padding(16.dp)) {
        Text("Add Expense", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = person, onValueChange = { person = it }, label = { Text("Person") })
        OutlinedTextField(value = amount, onValueChange = { amount = it }, label = { Text("Amount") })
        OutlinedTextField(value = note, onValueChange = { note = it }, label = { Text("Note") })
        Spacer(Modifier.height(8.dp))
        Button(onClick = {
            vm.addExpense(person, amount.toDoubleOrNull() ?: 0.0, note)
            nav.popBackStack()
        }) { Text("Save") }
    }
}
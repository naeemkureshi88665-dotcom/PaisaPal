package com.paisapal.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.paisapal.ui.HomeViewModel

@Composable
fun HistoryScreen(vm: HomeViewModel, nav: NavController) {
    val expenses by vm.expenses.collectAsState()
    Column(Modifier.padding(16.dp)) {
        Text("History", style = MaterialTheme.typography.titleLarge)
        expenses.forEach { e ->
            Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Row(Modifier.padding(8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text(e.person, style = MaterialTheme.typography.titleMedium)
                        Text(e.note)
                    }
                    Text("₹${e.amount}")
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Button(onClick = { nav.popBackStack() }) { Text("Back") }
    }
}
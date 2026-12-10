package com.paisapal.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.paisapal.ui.HomeViewModel

@Composable
fun HomeScreen(vm: HomeViewModel, nav: NavController) {
    val balances by vm.balances.collectAsState()
    val expenses by vm.expenses.collectAsState()
    Scaffold(
        topBar = { TopAppBar(title = { Text("PaisaPal") }) },
        floatingActionButton = { FloatingActionButton(onClick = { nav.navigate("add") }) { Text("+") } }
    ) { pad ->
        Column(Modifier.padding(pad).padding(16.dp)) {
            Text("Balances", style = MaterialTheme.typography.titleMedium)
            balances.forEach { (person, amt) ->
                Text("$person: ₹${"%.2f".format(amt)}")
            }
            Spacer(Modifier.height(16.dp))
            Text("Recent", style = MaterialTheme.typography.titleMedium)
            expenses.take(10).forEach { e ->
                Text("${e.person} paid ₹${e.amount} — ${e.note}")
            }
            Spacer(Modifier.height(16.dp))
            Row {
                Button(onClick = { nav.navigate("groups") }) { Text("Groups") }
                Spacer(Modifier.width(8.dp))
                Button(onClick = { nav.navigate("history") }) { Text("History") }
            }
        }
    }
}
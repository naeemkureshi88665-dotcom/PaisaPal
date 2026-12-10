package com.paisapal.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.paisapal.data.local.AppDatabase
import com.paisapal.data.local.Group
import kotlinx.coroutines.launch

@Composable
fun GroupsScreen(db: AppDatabase, nav: NavController) {
    val groups by db.groupDao().getAll().collectAsState(initial = emptyList())
    var name by remember { mutableStateOf("") }
    var members by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    Column(Modifier.padding(16.dp)) {
        Text("Groups", style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Group name") })
        OutlinedTextField(value = members, onValueChange = { members = it }, label = { Text("Members (comma sep)") })
        Button(onClick = {
            scope.launch { db.groupDao().insert(Group(name = name, members = members)) }
            name = ""; members = ""
        }) { Text("Create Group") }
        Spacer(Modifier.height(8.dp))
        groups.forEach { g ->
            Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Column(Modifier.padding(8.dp)) {
                    Text(g.name, style = MaterialTheme.typography.titleMedium)
                    Text("Members: ${g.members}")
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Button(onClick = { nav.popBackStack() }) { Text("Back") }
    }
}
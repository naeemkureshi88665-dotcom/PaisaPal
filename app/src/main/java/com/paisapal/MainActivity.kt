package com.paisapal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.navigation.compose.*
import com.paisapal.data.local.AppDatabase
import com.paisapal.ui.screens.AddExpenseScreen
import com.paisapal.ui.screens.GroupsScreen
import com.paisapal.ui.screens.HistoryScreen
import com.paisapal.ui.screens.HomeScreen

class MainActivity : ComponentActivity() {
    private val db by lazy { AppDatabase.create(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val vm = HomeViewModel(db)
        setContent {
            MaterialTheme {
                val nav = rememberNavController()
                NavHost(nav, startDestination = "home") {
                    composable("home") { HomeScreen(vm, nav) }
                    composable("add") { AddExpenseScreen(vm, nav) }
                    composable("groups") { GroupsScreen(db, nav) }
                    composable("history") { HistoryScreen(vm, nav) }
                }
            }
        }
    }
}
package com.paisapal.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Expense::class, Group::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun expenseDao(): ExpenseDao
    abstract fun groupDao(): GroupDao

    companion object {
        fun create(ctx: android.content.Context): AppDatabase =
            androidx.room.Room.databaseBuilder(ctx, AppDatabase::class.java, "paisapal.db").build()
    }
}
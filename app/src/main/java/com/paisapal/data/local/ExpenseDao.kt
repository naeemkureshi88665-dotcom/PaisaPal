package com.paisapal.data.local

import androidx.room.*

@Dao
interface ExpenseDao {
    @Query("SELECT * FROM expenses ORDER BY timestamp DESC")
    fun getAll(): kotlinx.coroutines.flow.Flow<List<Expense>>

    @Query("SELECT * FROM expenses WHERE groupId = :gid ORDER BY timestamp DESC")
    fun getByGroup(gid: Long): kotlinx.coroutines.flow.Flow<List<Expense>>

    @Insert
    suspend fun insert(e: Expense): Long

    @Update
    suspend fun update(e: Expense)

    @Delete
    suspend fun delete(e: Expense)
}
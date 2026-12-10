package com.paisapal.data.local

import androidx.room.*

@Entity(tableName = "groups")
data class Group(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val members: String, // comma-separated
    val createdAt: Long = System.currentTimeMillis()
)

@Dao
interface GroupDao {
    @Query("SELECT * FROM `groups` ORDER BY createdAt DESC")
    fun getAll(): kotlinx.coroutines.flow.Flow<List<Group>>

    @Insert
    suspend fun insert(g: Group): Long

    @Delete
    suspend fun delete(g: Group)
}
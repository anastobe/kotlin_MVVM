package com.example.auththree.data.local

import androidx.room.*
import com.example.auththree.data.model.ClockItem

@Dao
interface ClockDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(clockItems: List<ClockItem>)

    @Query("SELECT * FROM clock_items")
    suspend fun getAll(): List<ClockItem>

    @Query("DELETE FROM clock_items")
    suspend fun clearAll()
}

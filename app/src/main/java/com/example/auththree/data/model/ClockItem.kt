// data/model/ClockItem.kt
package com.example.auththree.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "clock_items")
data class ClockItem(
    @PrimaryKey val id: Int,
    val title: String
)

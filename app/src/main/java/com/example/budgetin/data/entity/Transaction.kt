package com.example.budgetin.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0, // ID otomatis naik (1, 2, 3...)
    val title: String,
    val amount: Double,
    val type: String // Masuk/Keluar
)
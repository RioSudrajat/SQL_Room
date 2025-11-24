package com.example.budgetin

import android.app.Application
import com.example.budgetin.data.database.AppDatabase

class BudgetInApp : Application() {
    // Database dibuat saat aplikasi pertama kali dibuka
    val database by lazy { AppDatabase.getDatabase(this) }
}
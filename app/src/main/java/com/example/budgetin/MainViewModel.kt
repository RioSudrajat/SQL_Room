package com.example.budgetin

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.budgetin.data.dao.TransactionDao
import com.example.budgetin.data.entity.Transaction
import kotlinx.coroutines.launch

class MainViewModel(private val dao: TransactionDao) : ViewModel() {

    // Mengubah Flow dari DAO menjadi LiveData agar mudah dibaca Activity
    val allTransactions: LiveData<List<Transaction>> = dao.getAllTransactions().asLiveData()

    fun addTransaction(title: String, amount: Double, type: String) {
        // Menjalankan insert di background thread (viewModelScope)
        viewModelScope.launch {
            val newTrx = Transaction(title = title, amount = amount, type = type)
            dao.insert(newTrx)
        }
    }
    fun deleteTransaction(transaction: Transaction) {
        viewModelScope.launch {
            dao.delete(transaction)
        }
    }
}

// Factory boilerplate (diperlukan karena ViewModel kita butuh parameter 'dao')
class MainViewModelFactory(private val dao: TransactionDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MainViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
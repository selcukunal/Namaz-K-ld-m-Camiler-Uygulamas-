package com.example.ui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.PrayerLog
import com.example.data.PrayerRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PrayerViewModel(private val repository: PrayerRepository) : ViewModel() {

    val allLogs: StateFlow<List<PrayerLog>> = repository.allLogs
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _selectedMosque = MutableStateFlow<String?>(null)
    val selectedMosque: StateFlow<String?> = _selectedMosque.asStateFlow()

    fun selectMosque(mosqueName: String?) {
        _selectedMosque.value = mosqueName
    }

    fun toggleMosque(mosqueName: String) {
        if (_selectedMosque.value == mosqueName) {
            _selectedMosque.value = null
        } else {
            _selectedMosque.value = mosqueName
        }
    }

    fun logPrayer(mosqueName: String, prayerName: String, isCongregational: Boolean, notes: String = "") {
        viewModelScope.launch {
            val log = PrayerLog(
                mosqueName = mosqueName,
                prayerName = prayerName,
                isCongregational = isCongregational,
                notes = notes,
                timestamp = System.currentTimeMillis()
            )
            repository.insert(log)
        }
    }

    fun deleteLog(id: Int) {
        viewModelScope.launch {
            repository.deleteById(id)
        }
    }

    fun clearAllLogs() {
        viewModelScope.launch {
            repository.clearAll()
        }
    }

    class Factory(private val context: Context) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(PrayerViewModel::class.java)) {
                val database = AppDatabase.getDatabase(context)
                val repository = PrayerRepository(database.prayerDao())
                @Suppress("UNCHECKED_CAST")
                return PrayerViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}

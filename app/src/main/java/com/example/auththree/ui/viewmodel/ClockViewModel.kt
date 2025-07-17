//// ui/viewmodel/ClockViewModel.kt
//package com.example.auththree.ui.viewmodel
//
//import androidx.lifecycle.LiveData
//import androidx.lifecycle.MutableLiveData
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.example.auththree.data.model.ClockItem
//import com.example.auththree.data.repository.ClockRepository
//import kotlinx.coroutines.launch
//
//class ClockViewModel : ViewModel() {
//
//    private val repository = ClockRepository()
//
//    private val _clocks = MutableLiveData<List<ClockItem>>()
//    val clocks: LiveData<List<ClockItem>> = _clocks
//
//    private val _error = MutableLiveData<String>()
//    val error: LiveData<String> = _error
//
//    fun fetchClock() {
//        viewModelScope.launch {
//            try {
//                val response = repository.getClockItems()
//
//                println("print=$response")
//
//                if (response.isSuccessful && response.body() != null) {
//                    _clocks.value = response.body()
//                } else {
//                    _error.value = "API Error: ${response.code()}"
//                }
//            } catch (e: Exception) {
//                _error.value = "Exception: ${e.message}"
//            }
//        }
//    }
//}
//



// ui/viewmodel/ClockViewModel.kt
package com.example.auththree.ui.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.example.auththree.data.model.ClockItem
import com.example.auththree.data.repository.ClockRepository
import kotlinx.coroutines.launch

class ClockViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ClockRepository(application)

    private val _clocks = MutableLiveData<List<ClockItem>>()
    val clocks: LiveData<List<ClockItem>> = _clocks

    fun fetchClocksFromApi() {
        viewModelScope.launch {
            val clocks = repository.fetchAndStoreClocks()
            _clocks.value = clocks
        }
    }

    fun loadFromDb() {
        viewModelScope.launch {
            _clocks.value = repository.getLocalClocks()
        }
    }
}

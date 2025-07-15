package com.example.auththree.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.auththree.data.model.ClockItem

class ClockViewModel : ViewModel() {

    private val _clocks = MutableLiveData<List<ClockItem>>()
    val clocks: LiveData<List<ClockItem>> = _clocks

    fun fetchClock() {
        // Hardcoded data
        val sampleList = listOf(
            ClockItem("1", "Android Exam", "10 July 2025"),
            ClockItem("2", "Kotlin Exam", "12 July 2025"),
            ClockItem("3", "UI Design", "15 July 2025"),
            ClockItem("4", "Android Exam", "10 July 2025"),
            ClockItem("5", "Kotlin Exam", "12 July 2025"),
            ClockItem("6", "UI Design", "15 July 2025"),
            ClockItem("7", "Android Exam", "10 July 2025"),
            ClockItem("8", "Kotlin Exam", "12 July 2025"),
            ClockItem("9", "UI Design", "15 July 2025"),
            ClockItem("10", "Android Exam", "10 July 2025"),
            ClockItem("11", "Kotlin Exam", "12 July 2025"),
            ClockItem("12", "UI Design", "15 July 2025")
        )

        _clocks.value = sampleList
    }
}

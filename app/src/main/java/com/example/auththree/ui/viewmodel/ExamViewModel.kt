package com.example.auththree.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.auththree.data.model.ExamItem

class ExamViewModel : ViewModel() {

    private val _exams = MutableLiveData<List<ExamItem>>()
    val exams: LiveData<List<ExamItem>> = _exams

    fun fetchExams() {
        // Hardcoded data
        val sampleList = listOf(
            ExamItem("1", "Android Exam", "10 July 2025"),
            ExamItem("2", "Kotlin Exam", "12 July 2025"),
            ExamItem("3", "UI Design", "15 July 2025")
        )

        _exams.value = sampleList
    }
}

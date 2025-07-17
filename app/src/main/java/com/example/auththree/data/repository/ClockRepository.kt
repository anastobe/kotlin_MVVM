package com.example.auththree.data.repository

import com.example.auththree.data.api.ApiClient
import com.example.auththree.data.model.ClockItem
import retrofit2.Response

class ClockRepository {
    suspend fun getClockItems(): Response<List<ClockItem>> {
        return ApiClient.apiService.getClockData()
    }
}
//package com.example.auththree.data.repository
//
//import com.example.auththree.data.api.ApiClient
//import com.example.auththree.data.model.ClockItem
//import retrofit2.Response
//
//class ClockRepository {
//    suspend fun getClockItems(): Response<List<ClockItem>> {
//        return ApiClient.apiService.getClockData()
//    }
//}
//
//




package com.example.auththree.data.repository

import android.content.Context
import com.example.auththree.data.api.ApiClient
import com.example.auththree.data.local.AppDatabase
import com.example.auththree.data.model.ClockItem

class ClockRepository(context: Context) {
    private val db = AppDatabase.getInstance(context)
    private val api = ApiClient.apiService

    suspend fun fetchAndStoreClocks(): List<ClockItem> {
        val response = api.getClockData()
        return if (response.isSuccessful && response.body() != null) {
            val items = response.body()!!
            db.clockDao().insertAll(items)
            items
        } else {
            emptyList()
        }
    }

    suspend fun getLocalClocks(): List<ClockItem> {
        return db.clockDao().getAll()
    }

    suspend fun clearDb() = db.clockDao().clearAll()
}

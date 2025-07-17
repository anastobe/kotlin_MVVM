package com.example.auththree.data.api
import com.example.auththree.data.model.ClockItem
import retrofit2.Call
import retrofit2.http.GET
import com.example.auththree.data.model.LoginRequest
import com.example.auththree.data.model.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @GET("posts")  // From https://jsonplaceholder.typicode.com/posts
    suspend fun getClockData(): Response<List<ClockItem>>
}


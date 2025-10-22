package com.example.auththree.data.model

data class LoginResponse(
    val success: Boolean,
    val message: String,
    val results: Any,
    val meta: Meta?
)

data class UserResult(
    val user_id: Int,
    val usename: String,
    val email: String,
    val token: String,
    val coreToken: String
)

typealias Meta = Any
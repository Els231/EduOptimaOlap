package com.example.eduoptimaolap.data.model.transaccional

data class LoginResponse(
    val token: String,
    val expiresIn: Long,
    val user: User
)

data class User(
    val id: Int,
    val username: String,
    val email: String,
    val role: String,
    val fullName: String
)
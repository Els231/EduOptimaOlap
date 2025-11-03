package com.example.eduoptimaolap.remote.api.transaccional

data class ApiUser(
    val id: Int,
    val username: String,
    val role: String,
    val name: String,
    val email: String?
)
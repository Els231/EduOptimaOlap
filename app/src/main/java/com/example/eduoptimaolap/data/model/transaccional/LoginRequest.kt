package com.example.eduoptimaolap.data.model.transaccional

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String
)

data class LoginResponse(
    @SerializedName("token") val token: String,
    @SerializedName("refreshToken") val refreshToken: String,
    @SerializedName("user") val user: User,
    @SerializedName("expiresIn") val expiresIn: Long
)

data class User(
    @SerializedName("id") val id: Int,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("email") val email: String,
    @SerializedName("rol") val rol: String,
    @SerializedName("avatar") val avatar: String?,
    @SerializedName("fechaRegistro") val fechaRegistro: String
)

data class RegisterRequest(
    @SerializedName("nombre") val nombre: String,
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String,
    @SerializedName("rol") val rol: String = "user"
)

data class RegisterResponse(
    @SerializedName("message") val message: String,
    @SerializedName("user") val user: User
)
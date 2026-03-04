package com.example.stickit_app

import com.google.gson.annotations.SerializedName

data class RegisterRequest(val name: String, val email: String, val password: String)
data class RegisterResponse(val status: String, val message: String)

data class LoginRequest(val email: String, val password: String)
data class LoginResponse(
    @SerializedName("status") val status: String,
    @SerializedName("message") val message: String,
    @SerializedName("data") val data: UserData?
)

data class UserData(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("email") val email: String,
    @SerializedName("role") val role: String // <--- INI BIAR 'role' GAK MERAH LAGI
)
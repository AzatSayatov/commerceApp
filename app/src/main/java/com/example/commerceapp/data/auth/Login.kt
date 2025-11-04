package com.example.commerceapp.data.auth

data class Login (
    val username: String,
    val password: String
)
data class LoginRes(
    val token: String
)
data class SignUp(
    val username: String,
    val password: String,
    val email: String
)
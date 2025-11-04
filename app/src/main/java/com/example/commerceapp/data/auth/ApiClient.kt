package com.example.commerceapp.data.auth

import retrofit2.Retrofit
import retrofit2.Retrofit.*
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.getValue

object ApiClient {
    val authApi: ApiService by lazy {
        Builder()
            .baseUrl(" https://fakestoreapi.com/") // 🔥 замени на свой API URL
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
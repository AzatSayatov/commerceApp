package com.example.commerceapp.data.auth

import com.example.commerceapp.data.products.Product
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @POST("auth/login")
    suspend fun login(@Body request: Login) : Response<LoginRes>

    @POST("users")
    suspend fun signUp(@Body request: SignUp) : Response<SignUp>

    @GET("products")
    suspend fun products(): Response<List<Product>>
}
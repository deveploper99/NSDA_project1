package com.example.rest01.Api

import com.example.rest01.Model.Product
import retrofit2.Response
import retrofit2.http.GET


interface ApiService {
    @GET("products")
    suspend fun getProducts(): Response<List<Product>>
}
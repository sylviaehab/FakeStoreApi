package com.example.fakeapi.networking


import com.example.fakeapi.model.Product
import retrofit2.http.GET

interface ApiService {
    @GET("products")
    suspend fun getProduct(): List<Product>
}
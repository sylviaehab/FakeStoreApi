package com.example.fakeapi.networking

import com.example.fakeapi.networking.RetrofitClient.okhttpClient
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val  BASE_URL="https://api.escuelajs.co/api/v1/"
    private val okhttpClient = OkHttpClient().newBuilder().build()
    private val retrofit= Retrofit.Builder().client(okhttpClient).baseUrl(BASE_URL).addConverterFactory(
        GsonConverterFactory.create()).build()
    val apiService=retrofit.create(ApiService::class.java)

}
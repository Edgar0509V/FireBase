package com.example.firebase.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // URL de tu proyecto de Firebase Realtime Database
    private const val BASE_URL = "https://fir-1a766-default-rtdb.firebaseio.com/"

    val apiService: FirebaseApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FirebaseApiService::class.java)
    }
}

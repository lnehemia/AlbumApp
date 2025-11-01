package com.example.albumapp.data.container

import com.example.albumapp.data.service.ArtistService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitContainer {
    private const val API_BASE_URL = "https://www.theaudiodb.com/api/v1/json/123/"

    private val retrofitInstance: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(API_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val apiService: ArtistService by lazy {
        retrofitInstance.create(ArtistService::class.java)
    }
}
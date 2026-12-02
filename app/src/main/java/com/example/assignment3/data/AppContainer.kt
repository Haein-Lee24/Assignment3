package com.example.assignment3.data

import com.example.assignment3.network.CityApiService
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

class DefaultAppContainer {

    private val cityApiService: CityApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://raw.githubusercontent.com/Haein-Lee24/Assignment4/main/")
            .addConverterFactory(
                Json.asConverterFactory("application/json".toMediaType())
            )
            .build()
            .create(CityApiService::class.java)
    }
    val cityRepository: CityRepository by lazy {
        NetworkCityRepository(cityApiService)
    }
}
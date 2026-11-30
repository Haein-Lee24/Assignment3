package com.example.assignment3.network

import com.example.assignment3.data.DistrictResponse
import retrofit2.http.GET

interface CityApiService {
    @GET("city.json")
    suspend fun getDistricts(): List<DistrictResponse>
}
package com.example.assignment3.data

import com.example.assignment3.network.CityApiService

interface CityRepository {
    suspend fun getDistricts(): List<DistrictResponse>
}

class NetworkCityRepository(
    private val cityApiService: CityApiService
) : CityRepository {
    override suspend fun getDistricts(): List<DistrictResponse> {
        return cityApiService.getDistricts()
    }
}
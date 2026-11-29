package com.example.assignment3.ui

import com.example.assignment3.data.Cafe
import com.example.assignment3.data.District

data class MyCityUiState(
    val districts: List<District> = emptyList(),
    val cafes: List<Cafe> = emptyList(),
    val selectedDistrictId: Int? = null,
    val selectedCafeId: Int? = null
) {
    val selectedDistrict: District?
        get() = districts.firstOrNull { it.id == selectedDistrictId }

    val cafesInSelectedDistrict: List<Cafe>
        get() = cafes.filter { it.districtId == selectedDistrictId }

    val selectedCafe: Cafe?
        get() = cafes.firstOrNull {
            it.id == selectedCafeId && it.districtId == selectedDistrictId
        }
}
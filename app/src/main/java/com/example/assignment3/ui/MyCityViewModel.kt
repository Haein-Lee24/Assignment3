package com.example.assignment3.ui

import androidx.lifecycle.ViewModel
import com.example.assignment3.data.CityData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MyCityViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        MyCityUiState(
            districts = CityData.districts,
            cafes = CityData.cafes
        )
    )

    val uiState = _uiState.asStateFlow()

    fun selectDistrict(districtId: Int) {
        _uiState.update { state ->
            state.copy(
                selectedDistrictId = districtId,
                selectedCafeId = null
            )
        }
    }

    fun selectCafe(cafeId: Int) {
        _uiState.update { state ->
            state.copy(selectedCafeId = cafeId)
        }
    }

    fun toggleFavorite(cafeId: Int) {
        _uiState.update { state ->
            state.copy(
                cafes = state.cafes.map { cafe ->
                    if (cafe.id == cafeId) {
                        cafe.copy(isFavorite = !cafe.isFavorite)
                    } else {
                        cafe
                    }
                }
            )
        }
    }
}
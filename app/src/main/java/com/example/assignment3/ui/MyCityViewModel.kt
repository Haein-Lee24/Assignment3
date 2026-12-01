package com.example.assignment3.ui

import androidx.lifecycle.ViewModel
import com.example.assignment3.data.CityData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import android.util.Log
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.assignment3.MyCityApplication
import com.example.assignment3.data.CityRepository
import com.example.assignment3.data.DistrictResponse
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

sealed interface CityLoadState {
    data object Loading : CityLoadState
    data class Success(val districts: List<DistrictResponse>) : CityLoadState
    data object Error : CityLoadState
}

class MyCityViewModel(
    private val cityRepository: CityRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MyCityUiState())

    val uiState = _uiState.asStateFlow()

    private val _cityLoadState = MutableStateFlow<CityLoadState>(CityLoadState.Loading)
    val cityLoadState = _cityLoadState.asStateFlow()

    init {
        loadCity()
    }

    fun loadCity() {
        viewModelScope.launch {
            _cityLoadState.value = CityLoadState.Loading

            try {
                val districts = cityRepository.getDistricts()
                _cityLoadState.value = CityLoadState.Success(districts)
                Log.d("MyCityViewModel", "Loaded ${districts.size} districts")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _cityLoadState.value = CityLoadState.Error
                Log.e("MyCityViewModel", "Failed to load city data", e)
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                        as MyCityApplication
                MyCityViewModel(app.container.cityRepository)
            }
        }
    }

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
            val ids = state.favoriteIds
            state.copy(
                favoriteIds = if (cafeId in ids) ids - cafeId else ids + cafeId
            )
        }
    }
}
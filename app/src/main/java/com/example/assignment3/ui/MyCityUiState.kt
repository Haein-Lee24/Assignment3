package com.example.assignment3.ui

data class MyCityUiState(
    val selectedDistrictId: Int? = null,
    val selectedCafeId: Int? = null,
    val favoriteIds: Set<Int> = emptySet()
)
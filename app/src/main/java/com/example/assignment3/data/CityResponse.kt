package com.example.assignment3.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CafeResponse(
    val id: Int,
    val name: String,
    val description: String,
    val address: String,
    val hours: String,
    @SerialName("img_src") val imageUrl: String
)
@Serializable
data class DistrictResponse(
    val id: Int,
    val name: String,
    @SerialName("img_src") val imageUrl: String,
    val spots: List<CafeResponse>
)


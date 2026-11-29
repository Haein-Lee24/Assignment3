package com.example.assignment3.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class District(
    val id: Int,
    @StringRes val nameRes: Int,
    @DrawableRes val imageRes: Int
)

data class Cafe(
    val id: Int,
    val districtId: Int,
    @StringRes val nameRes: Int,
    @StringRes val descriptionRes: Int,
    @StringRes val addressRes: Int,
    @StringRes val hoursRes: Int,
    @DrawableRes val imageRes: Int,
    val isFavorite: Boolean = false
)
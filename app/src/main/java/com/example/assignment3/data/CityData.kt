package com.example.assignment3.data

import com.example.assignment3.R

object CityData {
    private const val YONGSAN_ID = 1
    private const val MULLAE_ID = 2

    val districts: List<District> = listOf(
        District(
            id = YONGSAN_ID,
            nameRes = R.string.district_yongsan,
            imageRes = R.drawable.yongsan
        ),
        District(
            id = MULLAE_ID,
            nameRes = R.string.district_mullae,
            imageRes = R.drawable.mullae
        )
    )

    val cafes: List<Cafe> = listOf(
        Cafe(
            id = 1,
            districtId = MULLAE_ID,
            nameRes = R.string.spot_01_cafe_name,
            descriptionRes = R.string.spot_01_cafe_description,
            addressRes = R.string.spot_01_cafe_address,
            hoursRes = R.string.spot_01_cafe_hours,
            imageRes = R.drawable.spot_01
        ),
        Cafe(
            id = 2,
            districtId = MULLAE_ID,
            nameRes = R.string.spot_02_cafe_name,
            descriptionRes = R.string.spot_02_cafe_description,
            addressRes = R.string.spot_02_cafe_address,
            hoursRes = R.string.spot_02_cafe_hours,
            imageRes = R.drawable.spot_02
        ),
        Cafe(
            id = 3,
            districtId = MULLAE_ID,
            nameRes = R.string.spot_03_cafe_name,
            descriptionRes = R.string.spot_03_cafe_description,
            addressRes = R.string.spot_03_cafe_address,
            hoursRes = R.string.spot_03_cafe_hours,
            imageRes = R.drawable.spot_03
        ),
        Cafe(
            id = 4,
            districtId = MULLAE_ID,
            nameRes = R.string.spot_04_cafe_name,
            descriptionRes = R.string.spot_04_cafe_description,
            addressRes = R.string.spot_04_cafe_address,
            hoursRes = R.string.spot_04_cafe_hours,
            imageRes = R.drawable.spot_04
        ),
        Cafe(
            id = 5,
            districtId = YONGSAN_ID,
            nameRes = R.string.spot_05_cafe_name,
            descriptionRes = R.string.spot_05_cafe_description,
            addressRes = R.string.spot_05_cafe_address,
            hoursRes = R.string.spot_05_cafe_hours,
            imageRes = R.drawable.spot_05
        ),
        Cafe(
            id = 6,
            districtId = YONGSAN_ID,
            nameRes = R.string.spot_06_cafe_name,
            descriptionRes = R.string.spot_06_cafe_description,
            addressRes = R.string.spot_06_cafe_address,
            hoursRes = R.string.spot_06_cafe_hours,
            imageRes = R.drawable.spot_06
        )
    )
}
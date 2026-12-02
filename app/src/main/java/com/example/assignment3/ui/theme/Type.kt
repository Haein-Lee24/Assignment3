package com.example.assignment3.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.assignment3.R

private val cityFont = FontFamily(
    Font(R.font.ibm_plex_sans_kr_thin, FontWeight.Thin),
    Font(R.font.ibm_plex_sans_kr_extra_light, FontWeight.ExtraLight),
    Font(R.font.ibm_plex_sans_kr_light, FontWeight.Light),
    Font(R.font.ibm_plex_sans_kr_regular, FontWeight.Normal),
    Font(R.font.ibm_plex_sans_kr_medium, FontWeight.Medium),
    Font(R.font.ibm_plex_sans_kr_semi_bold, FontWeight.SemiBold),
    Font(R.font.ibm_plex_sans_kr_bold, FontWeight.Bold)
)

private val defaultTypography = Typography()

val Typography = Typography(
    headlineSmall = defaultTypography.headlineSmall.copy(fontFamily = cityFont),
    titleLarge = defaultTypography.titleLarge.copy(fontFamily = cityFont),
    titleMedium = defaultTypography.titleMedium.copy(fontFamily = cityFont),
    bodyLarge = defaultTypography.bodyLarge.copy(fontFamily = cityFont),
    bodyMedium = defaultTypography.bodyMedium.copy(fontFamily = cityFont),
    labelLarge = defaultTypography.labelLarge.copy(fontFamily = cityFont)
)
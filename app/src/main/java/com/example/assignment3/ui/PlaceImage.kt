package com.example.assignment3.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import coil.compose.AsyncImage
import com.example.assignment3.R

@Composable
internal fun PlaceImage(
    imageUrl: String,
    modifier: Modifier = Modifier
) {
    val errorImage = painterResource(R.drawable.broken_image)

    AsyncImage(
        model = imageUrl.ifBlank { null },
        contentDescription = null,
        placeholder = painterResource(R.drawable.loading),
        error = errorImage,
        fallback = errorImage,
        contentScale = ContentScale.Crop,
        modifier = modifier
    )
}
package com.example.assignment3.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.example.assignment3.R
import com.example.assignment3.data.Cafe

@Composable
fun CafeListScreen(
    cafes: List<Cafe>,
    onCafeClick: (Int) -> Unit,
    onFavoriteClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(dimensionResource(R.dimen.list_padding)),
        verticalArrangement = Arrangement.spacedBy(
            dimensionResource(R.dimen.list_item_spacing)
        )
    ) {
        items(cafes, key = { it.id }) { cafe ->
            CafeCard(
                cafe = cafe,
                onClick = { onCafeClick(cafe.id) },
                onFavoriteClick = { onFavoriteClick(cafe.id) },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun CafeCard(
    cafe: Cafe,
    onClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val favoriteDescription = stringResource(
        if (cafe.isFavorite) R.string.action_remove_favorite
        else R.string.action_add_favorite
    )

    Card(onClick = onClick, modifier = modifier) {
        Row(
            modifier = Modifier.padding(dimensionResource(R.dimen.card_padding)),
            horizontalArrangement = Arrangement.spacedBy(
                dimensionResource(R.dimen.card_padding)
            ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(cafe.imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(
                    dimensionResource(R.dimen.list_thumbnail_size)
                )
            )

            Text(
                text = stringResource(cafe.nameRes),
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.weight(1f)
            )

            IconButton(
                onClick = onFavoriteClick,
                modifier = Modifier.semantics {
                    contentDescription = favoriteDescription
                }
            ) {
                Text(
                    text = if (cafe.isFavorite) "★" else "☆",
                    style = MaterialTheme.typography.titleLarge
                )
            }
        }
    }
}
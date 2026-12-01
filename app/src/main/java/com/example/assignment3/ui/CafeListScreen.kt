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
import com.example.assignment3.data.CafeResponse
import coil.compose.AsyncImage

@Composable
fun CafeListScreen(
    cafes: List<CafeResponse>,
    onCafeClick: (Int) -> Unit,
    onFavoriteClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
    favoriteIds: Set<Int>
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
                isFavorite = cafe.id in favoriteIds,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun CafeCard(
    cafe: CafeResponse,
    onClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    isFavorite: Boolean,
    modifier: Modifier = Modifier
) {
    val favoriteDescription = stringResource(
        if (isFavorite) R.string.action_remove_favorite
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
            PlaceImage(
                imageUrl = cafe.imageUrl,
                modifier = Modifier.size(
                    dimensionResource(R.dimen.list_thumbnail_size)
                )
            )

            Text(
                text = cafe.name,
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
                    text = stringResource(
                        if (isFavorite) R.string.favorite_on
                        else R.string.favorite_off
                    ),
                    style = MaterialTheme.typography.titleLarge
                )
            }
        }
    }
}
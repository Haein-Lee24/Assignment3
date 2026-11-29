package com.example.assignment3.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.tooling.preview.Preview
import com.example.assignment3.R
import com.example.assignment3.data.Cafe
import com.example.assignment3.data.CityData
import com.example.assignment3.ui.theme.Assignment3Theme

@Composable
fun CafeDetailScreen(
    cafe: Cafe,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val favoriteDescription = stringResource(
        if (cafe.isFavorite) R.string.action_remove_favorite
        else R.string.action_add_favorite
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(dimensionResource(R.dimen.list_padding)),
        verticalArrangement = Arrangement.spacedBy(
            dimensionResource(R.dimen.card_padding)
        )
    ) {
        Image(
            painter = painterResource(cafe.imageRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(dimensionResource(R.dimen.detail_image_height))
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(cafe.nameRes),
                style = MaterialTheme.typography.headlineSmall,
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
                        if (cafe.isFavorite) R.string.favorite_on
                        else R.string.favorite_off
                    ),
                    style = MaterialTheme.typography.titleLarge
                )
            }
        }

        Text(
            text = stringResource(cafe.descriptionRes),
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = stringResource(
                R.string.spot_address_format,
                stringResource(cafe.addressRes)
            ),
            style = MaterialTheme.typography.bodyMedium
        )

        Text(
            text = stringResource(
                R.string.spot_hours_format,
                stringResource(cafe.hoursRes)
            ),
            style = MaterialTheme.typography.bodyMedium
        )
    }
}


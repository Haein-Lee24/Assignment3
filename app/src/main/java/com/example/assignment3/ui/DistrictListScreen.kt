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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.assignment3.R
import com.example.assignment3.data.District

@Composable
fun DistrictListScreen(
    districts: List<District>,
    onDistrictClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(dimensionResource(R.dimen.list_padding)),
        verticalArrangement = Arrangement.spacedBy(
            dimensionResource(R.dimen.list_item_spacing)
        )
    ) {
        items(districts, key = { it.id }) { district ->
            DistrictCard(
                district = district,
                onClick = { onDistrictClick(district.id) },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun DistrictCard(
    district: District,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(onClick = onClick, modifier = modifier) {
        Row(
            modifier = Modifier.padding(dimensionResource(R.dimen.card_padding)),
            horizontalArrangement = Arrangement.spacedBy(
                dimensionResource(R.dimen.card_padding)
            ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(district.imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(
                    dimensionResource(R.dimen.list_thumbnail_size)
                )
            )
            Text(
                text = stringResource(district.nameRes),
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}
package com.example.assignment3.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.assignment3.R
import com.example.assignment3.data.CafeResponse
import com.example.assignment3.data.DistrictResponse
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.dimensionResource

private enum class MyCityScreen {
    Districts,
    Cafes,
    CafeDetail
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCityApp(
    modifier: Modifier = Modifier,
    viewModel: MyCityViewModel = viewModel(factory = MyCityViewModel.Factory)
) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsState()
    val cityLoadState by viewModel.cityLoadState.collectAsState()
    val districts: List<DistrictResponse> =
        (cityLoadState as? CityLoadState.Success)?.districts.orEmpty()

    val selectedDistrict = districts.firstOrNull { it.id == uiState.selectedDistrictId }
    val cafes: List<CafeResponse> = selectedDistrict?.spots.orEmpty()
    val selectedCafe = cafes.firstOrNull { it.id == uiState.selectedCafeId }
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showNavigation = navController.previousBackStackEntry != null

    val appName = stringResource(R.string.app_name)
    val title = when (currentRoute) {
        MyCityScreen.Cafes.name -> selectedDistrict?.name ?: appName
        MyCityScreen.CafeDetail.name -> selectedCafe?.name ?: appName
        else -> appName
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    if (showNavigation) {
                        TextButton(onClick = { navController.navigateUp() }) {
                            Text(stringResource(R.string.action_back))
                        }
                    }
                },
                actions = {
                    if (showNavigation) {
                        TextButton(
                            onClick = {
                                navController.popBackStack(
                                    route = MyCityScreen.Districts.name,
                                    inclusive = false
                                )
                            }
                        ) {
                            Text(stringResource(R.string.action_home))
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = MyCityScreen.Districts.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(MyCityScreen.Districts.name) {
                when (val state = cityLoadState) {
                    CityLoadState.Loading -> {
                        CityLoadMessage {
                            CircularProgressIndicator()
                            Text(stringResource(R.string.city_loading))
                        }
                    }

                    CityLoadState.Error -> {
                        CityLoadMessage {
                            Text(stringResource(R.string.city_load_error))
                            Button(onClick = viewModel::loadCity) {
                                Text(stringResource(R.string.action_retry))
                            }
                        }
                    }

                    is CityLoadState.Success -> {
                        DistrictListScreen(
                            districts = state.districts,
                            onDistrictClick = { districtId ->
                                viewModel.selectDistrict(districtId)
                                navController.navigate(MyCityScreen.Cafes.name)
                            }
                        )
                    }
                }
            }

            composable(MyCityScreen.Cafes.name) {
                CafeListScreen(
                    cafes = cafes,
                    favoriteIds = uiState.favoriteIds,
                    onCafeClick = { cafeId ->
                        viewModel.selectCafe(cafeId)
                        navController.navigate(MyCityScreen.CafeDetail.name)
                    },
                    onFavoriteClick = viewModel::toggleFavorite
                )
            }
            composable(MyCityScreen.CafeDetail.name) {
                selectedCafe?.let { cafe ->
                    CafeDetailScreen(
                        cafe = cafe,
                        isFavorite = cafe.id in uiState.favoriteIds,
                        onFavoriteClick = { viewModel.toggleFavorite(cafe.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun CityLoadMessage(content: @Composable () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.screen_padding)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            dimensionResource(R.dimen.list_item_spacing),
            Alignment.CenterVertically
        )
    ) {
        content()
    }
}
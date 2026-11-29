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

private enum class MyCityScreen {
    Districts,
    Cafes,
    CafeDetail
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCityApp(
    modifier: Modifier = Modifier,
    viewModel: MyCityViewModel = viewModel()
) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsState()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showNavigation = navController.previousBackStackEntry != null

    val titleRes = when (currentRoute) {
        MyCityScreen.Cafes.name ->
            uiState.selectedDistrict?.nameRes ?: R.string.app_name

        MyCityScreen.CafeDetail.name ->
            uiState.selectedCafe?.nameRes ?: R.string.app_name

        else -> R.string.app_name
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(stringResource(titleRes)) },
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
                DistrictListScreen(
                    districts = uiState.districts,
                    onDistrictClick = { districtId ->
                        viewModel.selectDistrict(districtId)
                        navController.navigate(MyCityScreen.Cafes.name)
                    }
                )
            }

            composable(MyCityScreen.Cafes.name) {
                CafeListScreen(
                    cafes = uiState.cafesInSelectedDistrict,
                    onCafeClick = { cafeId ->
                        viewModel.selectCafe(cafeId)
                        navController.navigate(MyCityScreen.CafeDetail.name)
                    },
                    onFavoriteClick = viewModel::toggleFavorite
                )
            }

            composable(MyCityScreen.CafeDetail.name) {
                uiState.selectedCafe?.let { cafe ->
                    CafeDetailScreen(
                        cafe = cafe,
                        onFavoriteClick = { viewModel.toggleFavorite(cafe.id) }
                    )
                }
            }
        }
    }
}
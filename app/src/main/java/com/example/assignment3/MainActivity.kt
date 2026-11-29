package com.example.assignment3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.assignment3.ui.MyCityApp
import com.example.assignment3.ui.theme.Assignment3Theme
import com.example.assignment3.data.CityData
import com.example.assignment3.ui.DistrictListScreen
import com.example.assignment3.ui.MyCityUiState
import com.example.assignment3.ui.CafeDetailScreen
import com.example.assignment3.ui.MyCityViewModel
import com.example.assignment3.ui.CafeListScreen
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Assignment3Theme {
                MyCityApp()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MyCityHomePreview() {
    Assignment3Theme {
        DistrictListScreen(
            districts = CityData.districts,
            onDistrictClick = {}
        )
    }
}



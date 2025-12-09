package com.example.wifistrength.feature.homeScreen.presentation

import com.example.wifistrength.feature.homeScreen.domain.model.WifiNetwork

data class HomeScreenUiState(
    val wifiName: String = "UNKNOWN",
    val networks: List<WifiNetwork> = emptyList(),
    val wifiState: String = "UNKNOWN",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)
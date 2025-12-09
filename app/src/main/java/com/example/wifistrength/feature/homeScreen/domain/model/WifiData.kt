package com.example.wifistrength.feature.homeScreen.domain.model

data class WifiData(
    val networks: List<WifiNetwork>,
    val connection: WifiConnectionInfo
)
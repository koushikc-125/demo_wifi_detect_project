package com.example.wifistrength.feature.homeScreen.domain.model

data class WifiConnectionInfo(
    val isConnected: Boolean = false,
    val connectedSsid: String? = null,
    val connectionSpeed: Int? = null,
)
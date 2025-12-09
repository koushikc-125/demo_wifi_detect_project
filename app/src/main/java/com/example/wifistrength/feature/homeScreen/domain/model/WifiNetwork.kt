package com.example.wifistrength.feature.homeScreen.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class WifiNetwork(
    val ssid: String,
    val bssid: String,
    val signalStrength: Int,
    val signalLevel: Int,
    val frequency: Int,
    val channel: Int,
    val isSecure: Boolean,
    val securityType: String,
    val timestamp: Long = System.currentTimeMillis(),
)
package com.example.wifistrength.feature.homeScreen.data.mapper

import android.net.wifi.ScanResult
import android.net.wifi.WifiManager
import com.example.wifistrength.feature.homeScreen.domain.model.WifiNetwork

fun ScanResult.toWifiNetwork(): WifiNetwork {
    return WifiNetwork(
        ssid = SSID,
        bssid = BSSID,
        signalStrength = level,
        signalLevel = WifiManager.calculateSignalLevel(level, 5),
        frequency = frequency,
        channel = frequencyToChannel(frequency),
        isSecure = capabilities.contains("WPA") || capabilities.contains("WEP"),
        securityType = parseSecurityType(capabilities)
    )
}

private fun frequencyToChannel(frequency: Int): Int {
    return when {
        frequency in 2412..2484 -> (frequency - 2412) / 5 + 1  // 2.4GHz
        frequency in 5170..5825 -> (frequency - 5170) / 5 + 34 // 5GHz
        else -> 0
    }
}

private fun parseSecurityType(capabilities: String): String {
    return when {
        capabilities.contains("WPA3") -> "WPA3"
        capabilities.contains("WPA2") -> "WPA2"
        capabilities.contains("WPA") -> "WPA"
        capabilities.contains("WEP") -> "WEP"
        else -> "Open"
    }
}

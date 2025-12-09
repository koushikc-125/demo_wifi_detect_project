package com.example.wifistrength.feature.homeScreen.presentation.component.mock

import com.example.wifistrength.feature.homeScreen.domain.model.WifiNetwork


val mockWifiItemList = listOf(
    MockWifiItem("Android", 1),
    MockWifiItem("Realme", 2),
    MockWifiItem("iPhone", 3),
    MockWifiItem("Lenovo", 4),
    MockWifiItem("AMD", 5),
    MockWifiItem("Vivo", 6),
    MockWifiItem("Google", 7),
    MockWifiItem("Pixel", 8),
    MockWifiItem("Motorola", 9),
    /*    WifiItem("Xiaomi", 10),
        WifiItem("Xiaomi", 11),
        WifiItem("Xiaomi", 12),
        WifiItem("Xiaomi", 13),
        WifiItem("Xiaomi", 14),
        WifiItem("Xiaomi", 15),
        WifiItem("Xiaomi", 16),
        WifiItem("Xiaomi", 17),
        WifiItem("Xiaomi", 18),
        WifiItem("Xiaomi", 19),
        WifiItem("Xiaomi", 20),*/
)

val mockWifiNetworkList = List(20) {
    WifiNetwork(
        ssid = "Home_WiFi_5G",
        bssid = "A4:B2:3F:9C:11:2D",
        signalStrength = -52,
        signalLevel = 4,
        frequency = 5180,
        channel = 36,
        isSecure = true,
        securityType = "WPA2",
        timestamp = System.currentTimeMillis()
    )
}

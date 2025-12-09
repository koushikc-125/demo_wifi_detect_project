package com.example.wifistrength.feature.homeScreen.data.platform

import android.Manifest.permission.ACCESS_FINE_LOCATION
import android.Manifest.permission.ACCESS_WIFI_STATE
import android.net.wifi.ScanResult
import android.net.wifi.WifiInfo
import android.net.wifi.WifiManager
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission

class WifiManagerWrapper(
    private val wifiManager: WifiManager,
) {
    fun enableWifi() {}
    fun isWifiEnabled(): Boolean = wifiManager.isWifiEnabled
    fun disableWifi() {}
    fun startScan(): Boolean = wifiManager.startScan()

    @RequiresPermission(
        anyOf = [ACCESS_FINE_LOCATION, ACCESS_WIFI_STATE]
    )
    fun getScanResults(): List<ScanResult> = wifiManager.scanResults

    fun getConnectionInfo(): WifiInfo = wifiManager.connectionInfo

    fun is5GHzBand(): Boolean = wifiManager.is5GHzBandSupported

    @RequiresApi(Build.VERSION_CODES.R)
    fun is6GHzBand(): Boolean = wifiManager.is6GHzBandSupported

    @RequiresApi(Build.VERSION_CODES.S)
    fun is24GHzBand(): Boolean = wifiManager.is24GHzBandSupported

    @RequiresApi(Build.VERSION_CODES.S)
    fun is60GHzBand(): Boolean = wifiManager.is60GHzBandSupported

}
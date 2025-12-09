package com.example.wifistrength.feature.homeScreen.data.platform

import android.content.Context
import android.content.Intent
import android.location.LocationManager
import android.provider.Settings

class LocationDataSource(
    private val locationManager: LocationManager
) {
    fun isLocationEnabled(): Boolean = locationManager.isLocationEnabled

    fun openLocationSettings(context: Context) {
        val intent = Intent(
            Settings.ACTION_LOCATION_SOURCE_SETTINGS
        )
        context.startActivity(intent)
    }
}
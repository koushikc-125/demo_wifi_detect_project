package com.example.wifistrength.app

import androidx.navigation3.runtime.NavKey
import com.example.wifistrength.feature.homeScreen.domain.model.WifiNetwork
import kotlinx.serialization.Serializable

@Serializable
data object HomeScreenList : NavKey

@Serializable
data class DetailScreen(val network: WifiNetwork) : NavKey

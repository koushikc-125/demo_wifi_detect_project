package com.example.wifistrength.feature.homeScreen.presentation

import com.example.wifistrength.feature.homeScreen.domain.model.WifiNetwork

sealed interface HomeScreenAction {
    data class OnItemClick(val wifiNetwork: WifiNetwork) : HomeScreenAction
    data object OnRefresh : HomeScreenAction
}
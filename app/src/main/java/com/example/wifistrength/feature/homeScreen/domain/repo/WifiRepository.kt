package com.example.wifistrength.feature.homeScreen.domain.repo

import com.example.wifistrength.feature.homeScreen.domain.model.WifiNetwork
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface WifiRepository {
    fun getCurrentNetwork(): StateFlow<String>
    fun getAllNetworks(): Flow<List<WifiNetwork>>
    fun startMonitoring()
    fun stopMonitoring()
}
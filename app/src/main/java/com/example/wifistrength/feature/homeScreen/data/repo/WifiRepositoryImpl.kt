package com.example.wifistrength.feature.homeScreen.data.repo

import com.example.wifistrength.feature.homeScreen.data.mapper.toWifiNetwork
import com.example.wifistrength.feature.homeScreen.data.platform.ConnectionManagerWrapper
import com.example.wifistrength.feature.homeScreen.domain.model.WifiNetwork
import com.example.wifistrength.feature.homeScreen.domain.repo.WifiRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map

class WifiRepositoryImpl(
    private val connectionManagerWrapper: ConnectionManagerWrapper,
) : WifiRepository {

    override fun getCurrentNetwork(): StateFlow<String> =
        connectionManagerWrapper.wifiName

    init {
        connectionManagerWrapper.startListening()
    }

    override fun getAllNetworks(): Flow<List<WifiNetwork>> =
        connectionManagerWrapper
            .allWifiNetworks
            .map { scanResults ->
                scanResults.map { it.toWifiNetwork() }
            }

    override fun startMonitoring() {
        connectionManagerWrapper.startListening()
    }

    override fun stopMonitoring() {
        connectionManagerWrapper.stopListening()
    }
}
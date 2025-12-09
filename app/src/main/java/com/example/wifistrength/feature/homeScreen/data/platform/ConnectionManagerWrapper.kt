package com.example.wifistrength.feature.homeScreen.data.platform

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import android.net.wifi.ScanResult
import android.net.wifi.WifiInfo
import android.net.wifi.WifiManager
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import com.example.wifistrength.feature.homeScreen.domain.model.WifiNetwork
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.NonCancellable.isActive
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ConnectionManagerWrapper(private val context: Context) {
    private val _wifiName = MutableStateFlow("UNKNOWN_WIFI_NAME")
    val wifiName: StateFlow<String> = _wifiName.asStateFlow()
    private val _allWifiNetworks = MutableStateFlow<List<ScanResult>>(emptyList())
    val allWifiNetworks: StateFlow<List<ScanResult>> = _allWifiNetworks.asStateFlow()
    private val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
    private val wifiManager = context.applicationContext.getSystemService(Context.WIFI_SERVICE) as WifiManager
    private var networkCallback: ConnectivityManager.NetworkCallback? = null
    private var scanReceiver: BroadcastReceiver? = null
    private val coroutineScope = CoroutineScope(Dispatchers.Default + SupervisorJob())

    fun startListening() {
        Log.d("ConnectionManager", "startListening called")
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            networkCallback = setCallBack()
            val request = NetworkRequest.Builder()
                .addTransportType(NetworkCapabilities.TRANSPORT_WIFI)
                .build()
            connectivityManager.registerNetworkCallback(request, networkCallback!!)
            Log.d("ConnectionManager", "Network callback registered")

            getCurrentWifiName()
            startWifiScanning()
        }
    }
    fun stopListening() {
        networkCallback?.let {
            connectivityManager.unregisterNetworkCallback(it)
            Log.d("ConnectionManager", "Network callback unregistered")
        }
        stopWifiScanning()
        coroutineScope.cancel()
    }
    private fun startWifiScanning() {
        // Register broadcast receiver for scan results
        scanReceiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context, intent: Intent) {
                val success = intent.getBooleanExtra(WifiManager.EXTRA_RESULTS_UPDATED, false)
                if (success) {
                    Log.d("ConnectionManager", "Scan completed successfully")
                    updateNetworkList()
                } else {
                    Log.w("ConnectionManager", "Scan failed, using cached results")
                    updateNetworkList()
                }
            }
        }

        val intentFilter = IntentFilter(WifiManager.SCAN_RESULTS_AVAILABLE_ACTION)
        context.registerReceiver(scanReceiver, intentFilter)

        // Start periodic scanning
        coroutineScope.launch {
            while (isActive) {
                val success = wifiManager.startScan()
                Log.d("ConnectionManager", "WiFi scan triggered: $success")

                // Wait before next scan (Android 10+ limits scans to ~4 per 2 minutes)
                // So we scan every 30 seconds
                delay(30000)
            }
        }

        // Initial network list update
        updateNetworkList()
    }
    private fun stopWifiScanning() {
        scanReceiver?.let {
            try {
                context.unregisterReceiver(it)
                Log.d("ConnectionManager", "Scan receiver unregistered")
            } catch (e: Exception) {
                Log.e("ConnectionManager", "Error unregistering receiver: ${e.message}")
            }
        }
        scanReceiver = null
    }
    private fun updateNetworkList() {
        try {
            val results = wifiManager.scanResults
            Log.d("ConnectionManager", "Total scan results: ${results.size}")

            val networkNames = results
                .filter { it.SSID.isNotEmpty() && it.SSID != "<unknown ssid>" }
                .distinctBy { it.SSID }
                .sortedBy { it.SSID }

            _allWifiNetworks.value = networkNames
            Log.d("ConnectionManager", "Available networks: $networkNames")
        } catch (e: SecurityException) {
            Log.e("ConnectionManager", "Security exception: ${e.message}")
            _allWifiNetworks.value = emptyList()
        } catch (e: Exception) {
            Log.e("ConnectionManager", "Error updating network list: ${e.message}")
        }
    }
    @RequiresApi(Build.VERSION_CODES.S)
    private fun setCallBack(): ConnectivityManager.NetworkCallback {
        return object : ConnectivityManager.NetworkCallback(
            FLAG_INCLUDE_LOCATION_INFO
        ) {
            override fun onCapabilitiesChanged(
                network: Network,
                networkCapabilities: NetworkCapabilities,
            ) {
                super.onCapabilitiesChanged(network, networkCapabilities)
                Log.d("ConnectionManager", "onCapabilitiesChanged called")

                val wifiInfo = networkCapabilities.transportInfo as? WifiInfo
                if (wifiInfo != null) {
                    Log.d("ConnectionManager", "WifiInfo: ${wifiInfo.ssid}")
                    setUpWifiName(wifiInfo)
                } else {
                    Log.w("ConnectionManager", "WifiInfo is null")
                }
            }

            override fun onLost(network: Network) {
                super.onLost(network)
                Log.d("ConnectionManager", "Network lost - WiFi disconnected")
                val active = connectivityManager.activeNetwork
                if(active == null ) {
                    _wifiName.value = "UNAVAILABLE_WIFI"
                }
            }

            override fun onUnavailable() {
                super.onUnavailable()
                Log.d("ConnectionManager", "Network unavailable")
                _wifiName.value = "UNKNOWN_WIFI_NAME"
            }
        }
    }
    private fun getCurrentWifiName() {
        Log.d("ConnectionManager", "getCurrentWifiName called")
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val network = connectivityManager.activeNetwork
            val capabilities = connectivityManager.getNetworkCapabilities(network)
            val wifiInfo = capabilities?.transportInfo as? WifiInfo

            if (wifiInfo != null) {
                Log.d("ConnectionManager", "Current WiFi: ${wifiInfo.ssid}")
                setUpWifiName(wifiInfo)
            } else {
                Log.w("ConnectionManager", "No current WiFi connection")
                _wifiName.value = "UNKNOWN_WIFI_NAME"
            }
        }
    }
    private fun setUpWifiName(wifiInfo: WifiInfo) {
        val rawSsid = wifiInfo.ssid
        Log.d("ConnectionManager", "Raw SSID: $rawSsid")

        _wifiName.value = rawSsid.replace("\"", "")

        Log.d("ConnectionManager", "WiFi name set to: ${_wifiName.value}")
    }
}

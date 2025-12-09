package com.example.wifistrength.app

import android.app.Application
import android.content.Context
import android.net.wifi.WifiManager
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.wifistrength.DetailScreenContent
import com.example.wifistrength.feature.homeScreen.data.platform.ConnectionManagerWrapper
import com.example.wifistrength.feature.homeScreen.data.repo.WifiRepositoryImpl
import com.example.wifistrength.feature.homeScreen.presentation.HomeScreenRoot
import com.example.wifistrength.feature.homeScreen.presentation.HomeScreenViewModel

@Composable
fun App(
    application: Application,
    modifier: Modifier = Modifier,
) {
    val backStack = rememberNavBackStack(HomeScreenList)
    val wifiManager = LocalContext.current.getSystemService(Context.WIFI_SERVICE) as WifiManager
    val viewModel = remember {
        HomeScreenViewModel(
            wifiRepository = WifiRepositoryImpl(
                connectionManagerWrapper = ConnectionManagerWrapper(application)
            )
        )
    }

    NavDisplay(
        modifier = modifier
            .background(MaterialTheme.colorScheme.background),
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<HomeScreenList> {
                HomeScreenRoot(
                    viewModel = viewModel,
                    onItemClick = { network ->
                        backStack.add(
                            DetailScreen(
                                network
                            )
                        )
                    }
                )
            }

            entry<DetailScreen> { navKey ->
                DetailScreenContent(
                    ssid = navKey.network.ssid,
                    bssid = navKey.network.bssid,
                    frequency = navKey.network.frequency,
                    level = navKey.network.signalLevel,
                    onBack = { backStack.removeLastOrNull() }
                )
            }

        },
        transitionSpec = {
            slideInHorizontally(initialOffsetX = { it }) togetherWith
                    slideOutHorizontally(targetOffsetX = { -it })
        },
        popTransitionSpec = {
            slideInHorizontally(initialOffsetX = { -it }) togetherWith
                    slideOutHorizontally(targetOffsetX = { it })
        },
        predictivePopTransitionSpec = {
            slideInHorizontally(initialOffsetX = { -it }) togetherWith
                    slideOutHorizontally(targetOffsetX = { it })
        }
    )
}

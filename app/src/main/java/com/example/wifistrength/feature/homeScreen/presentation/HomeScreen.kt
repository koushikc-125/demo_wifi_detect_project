@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.wifistrength.feature.homeScreen.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wifistrength.core.presentation.designsystem.components.ApplicationCard
import com.example.wifistrength.core.presentation.designsystem.theme.WifiStrengthTheme
import com.example.wifistrength.feature.homeScreen.domain.model.WifiNetwork
import com.example.wifistrength.feature.homeScreen.presentation.component.ApplicationList
import com.example.wifistrength.feature.homeScreen.presentation.component.ApplicationScaffold
import com.example.wifistrength.feature.homeScreen.presentation.component.DescriptionHeader

@Composable
fun HomeScreenRoot(
    viewModel: HomeScreenViewModel,
    onItemClick: (WifiNetwork) -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    HomeScreen(
        state = state,
        onAction = { action ->
            when (action) {
                is HomeScreenAction.OnItemClick -> {
                    onItemClick(action.wifiNetwork)
                }

                else -> {}
            }
        }
    )
}

@Composable
private fun HomeScreen(
    state: HomeScreenUiState,
    onAction: (HomeScreenAction) -> Unit,
) {
    ApplicationScaffold {
        Box(
            Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                Modifier
                    .padding(horizontal = 22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                contentPadding = PaddingValues(
                    top = it.calculateTopPadding(),
                    bottom = it.calculateBottomPadding()
                )
            ) {
                item {
                    ApplicationCard { onCardColor ->
                        Row(
                            Modifier
                                .wrapContentHeight(),
                            horizontalArrangement = Arrangement.SpaceAround,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    "Wifi",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = onCardColor
                                )
                                Text(
                                    state.wifiName,
                                    fontSize = 12.sp,
                                    color = onCardColor

                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(22.dp))
                    DescriptionHeader(
                        "Available Network",
                        "Refresh",
                        {}
                    )
                    Spacer(Modifier.height(2.dp))
                    ApplicationList(
                        list = state.networks,
                        onItemClick = { onAction(HomeScreenAction.OnItemClick(it)) },
                        error = state.errorMessage ?: ""
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun HomeScreenPreview() {
    WifiStrengthTheme {
        HomeScreen(
            HomeScreenUiState(),
            {}
        )
    }
}

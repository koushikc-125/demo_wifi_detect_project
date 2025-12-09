@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package com.example.wifistrength.feature.homeScreen.presentation.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.wifistrength.core.presentation.designsystem.components.ApplicationCard
import com.example.wifistrength.core.presentation.designsystem.icon.ApplicationIcon
import com.example.wifistrength.feature.homeScreen.domain.model.WifiNetwork

@Composable
fun ApplicationList(
    //list: List<WifiNetwork> = mockWifiNetworkList,
    list: List<WifiNetwork>,
    onItemClick: (WifiNetwork) -> Unit,
    error: String = "",
) {
    ApplicationCard {
        Column {
            if (list.isEmpty()) {
                Text(
                    "No Network Available", fontSize = 16.sp, color = Color(0xFFD5D1D1)
                )
            }
            if (error.isNotEmpty()) {
                Text(
                    error, fontSize = 16.sp, color = Color(0xFFD5D1D1)
                )
            }
            list.forEachIndexed { idx, scanResult ->
                InfoCard(scanResult.ssid, { onItemClick(scanResult) })
            }
        }
    }
}

@Composable
private fun InfoCard(
    title: String,
    onClick: () -> Unit,
) {
    val onCardColor = MaterialTheme.colorScheme.onSurface

    Row(
        Modifier
            .wrapContentHeight()
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier.size(IconButtonDefaults.smallContainerSize()),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painterResource(ApplicationIcon.Wifi),
                    "Wifi Signal Strength",
                )
            }
            Spacer(Modifier.width(8.dp))
            Text(
                title, fontSize = 18.sp, fontWeight = FontWeight.Medium, color = onCardColor
            )
        }
        IconButton({ onClick() }) {
            Icon(
                painterResource(ApplicationIcon.Info), "Information"
            )
        }
    }
}

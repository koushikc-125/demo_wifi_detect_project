@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.wifistrength

import android.R.attr.contentDescription
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.wifistrength.core.presentation.designsystem.icon.ApplicationIcon

@Composable
fun DetailScreenContent(
    ssid: String,
    bssid: String,
    frequency: Int,
    level: Int,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Network Details") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = painterResource(ApplicationIcon.Back),
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // SSID in center (as requested)
            Text(
                text = ssid,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Additional network details
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    DetailRow(
                        label = "BSSID",
                        value = bssid
                    )

                    DetailRow(
                        label = "Frequency",
                        value = "$frequency MHz (${getChannelFromFrequency(frequency)})"
                    )

                    DetailRow(
                        label = "Signal Strength",
                        value = "$level dBm (${getSignalQuality(level)})"
                    )

                    DetailRow(
                        label = "Band",
                        value = getBand(frequency)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Signal strength indicator
            SignalStrengthIndicator(level = level)
        }
    }
}

@Composable
private fun DetailRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun SignalStrengthIndicator(level: Int) {
    val quality = getSignalQuality(level)
    val color = when {
        level >= -50 -> Color(0xFF4CAF50)
        level >= -60 -> Color(0xFFFF9800)
        level >= -70 -> Color(0xFFFF5722)
        else -> Color(0xFFB71C1C)
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = quality,
            style = MaterialTheme.typography.titleLarge,
            color = color,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        LinearProgressIndicator(
            progress = { (level + 100f) / 100f }, // Normalize -100 to 0 → 0 to 1
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = color,
        )
    }
}

// Helper functions
private fun getChannelFromFrequency(freq: Int): String {
    return when {
        freq in 2412..2484 -> {
            val channel = (freq - 2412) / 5 + 1
            if (freq == 2484) "Channel 14" else "Channel $channel"
        }
        freq in 5170..5825 -> {
            val channel = (freq - 5170) / 5 + 34
            "Channel $channel"
        }
        freq in 5955..7115 -> {
            val channel = (freq - 5955) / 5 + 1
            "Channel $channel"
        }
        else -> "Unknown"
    }
}

private fun getBand(freq: Int): String {
    return when {
        freq in 2412..2484 -> "2.4 GHz"
        freq in 5170..5825 -> "5 GHz"
        freq in 5955..7115 -> "6 GHz (WiFi 6E)"
        else -> "Unknown"
    }
}

private fun getSignalQuality(level: Int): String {
    return when {
        level >= -50 -> "Excellent"
        level >= -60 -> "Good"
        level >= -70 -> "Fair"
        level >= -80 -> "Weak"
        else -> "Very Weak"
    }
}
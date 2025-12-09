package com.example.wifistrength.feature.homeScreen.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.wifistrength.core.presentation.designsystem.theme.WifiStrengthTheme

@Composable
fun DescriptionHeader(
    title: String,
    actionTitle: String,
    onAction: () -> Unit,
) {
    val cardColor = MaterialTheme.colorScheme.surface.copy(0f)

    Box(
        Modifier
            .widthIn(max = 344.dp)
            .fillMaxWidth()
            .padding(horizontal = 18.dp)
        //.background(Color.Red)
    ) {
        Row(
            Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                title,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF8F8F8F)
            )
            Box(
                Modifier
                    .clip(RoundedCornerShape(2.dp))
                    .background(cardColor)
                    .padding(
                        horizontal = 6.dp,
                        vertical = 2.dp
                    )

            ) {
                Text(
                    actionTitle,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}


@Preview
@Composable
private fun DescriptionHeaderPreview() {
    WifiStrengthTheme {
        DescriptionHeader(
            "Available Network",
            "Refresh",
            {}
        )
    }
}


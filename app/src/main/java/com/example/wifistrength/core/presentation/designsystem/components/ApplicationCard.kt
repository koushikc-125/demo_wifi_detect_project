package com.example.wifistrength.core.presentation.designsystem.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ApplicationCard(
    content: @Composable (Color) -> Unit,
) {
    val cardColor = MaterialTheme.colorScheme.surface
    val cardOutlineColor = MaterialTheme.colorScheme.outline
    val onCardColor = MaterialTheme.colorScheme.onSurface
    val cornerShape = RoundedCornerShape(22.dp)

    Box(
        Modifier
            .widthIn(max = 344.dp)
            .fillMaxWidth()
            .wrapContentHeight()
            .border(
                1.dp,
                cardOutlineColor,
                cornerShape
            )
            .clip(cornerShape)
            .background(
                cardColor
            )
            .padding(
                horizontal = 18.dp,
                vertical = 18.dp
            )
    ) {
        content(onCardColor)
    }
}
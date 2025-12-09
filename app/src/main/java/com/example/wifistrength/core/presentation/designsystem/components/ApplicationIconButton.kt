@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package com.example.wifistrength.core.presentation.designsystem.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ApplicationIconButton(
    content: @Composable () -> Unit,
) {
    val iconButtonOutlineColor = MaterialTheme.colorScheme.outline

    Surface(
        shape = IconButtonDefaults.filledShape,
        border = BorderStroke(1.dp,iconButtonOutlineColor)
    ) {
        Box(
            modifier = Modifier
                .size(IconButtonDefaults.smallContainerSize())
                ,
            contentAlignment = Alignment.Center,
        ) {
            content()
        }
    }
}

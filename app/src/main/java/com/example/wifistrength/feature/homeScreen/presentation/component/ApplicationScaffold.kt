@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)

package com.example.wifistrength.feature.homeScreen.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.wifistrength.core.presentation.designsystem.components.ApplicationIconButton
import com.example.wifistrength.core.presentation.designsystem.icon.ApplicationIcon

@Composable
fun ApplicationScaffold(
    actionButtonIcon: Int = ApplicationIcon.Person,
    content: @Composable (PaddingValues) -> Unit,
) {
    val backgroundColor = MaterialTheme.colorScheme.background
    val gradientColors = listOf(
        backgroundColor, Color.Transparent
    )

    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier
                    .background(
                        brush = Brush.verticalGradient(gradientColors),
                    ),
                title = {},
                actions = {
                    ApplicationIconButton {
                        Icon(
                            painterResource(actionButtonIcon),
                            "Person"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    Color.Transparent
                ),
                contentPadding = PaddingValues(
                    horizontal = 14.dp
                )
            )
        }
    ) {
        content(it)
    }
}
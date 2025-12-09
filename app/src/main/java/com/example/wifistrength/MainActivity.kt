package com.example.wifistrength

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.wifistrength.app.App
import com.example.wifistrength.core.presentation.designsystem.theme.WifiStrengthTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WifiStrengthTheme {
                App(
                    application
                )
            }
        }
    }
}

package com.example.wifistrength.core.presentation.designsystem.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    background = Color(0xFF1a1b1e),
    onBackground = Color(0xFFf0f0f0),
    surface = Color(0xFF222327),
    onSurface = Color(0xFFf0f0f0),
    primary = Color(0xFF8c5cff),
    onPrimary = Color(0xFFffffff),
    secondary = Color(0xFF2a2c33),
    onSecondary = Color(0xFFf0f0f0),
    outline = Color(0xFF33353a)
)

private val LightColorScheme = lightColorScheme(
    background = Color(0xFFfdfdfd),
    onBackground = Color(0xFF000000),
    surface = Color(0xFFfdfdfd),
    onSurface = Color(0xFF000000),
    primary = Color(0xFF7033ff),
    onPrimary = Color(0xFFffffff),
    secondary = Color(0xFFedf0f4),
    onSecondary = Color(0xFF080808),
    outline = Color(0xFFe7e7ee)

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun WifiStrengthTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
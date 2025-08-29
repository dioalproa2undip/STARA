package com.example.bps.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

val BPSBlue = Color(0xFF0033A0)
val BPSOrange = Color(0xFFFF9900)
val BPSTertiary = Color(0xFFCCCCCC)

private val DarkColorScheme = darkColorScheme(
    primary = BPSBlue,
    secondary = BPSOrange,
    tertiary = BPSTertiary
)

private val LightColorScheme = lightColorScheme(
    primary = BPSBlue,
    secondary = BPSOrange,
    tertiary = BPSTertiary
)

@Composable
fun BpsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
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

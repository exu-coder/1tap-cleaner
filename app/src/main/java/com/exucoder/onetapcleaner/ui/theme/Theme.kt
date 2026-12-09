package com.exucoder.onetapcleaner.ui.theme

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

private val LightColors = lightColorScheme(
    primary = Color(0xFF176B55),
    onPrimary = Color.White,
    secondary = Color(0xFF4D635A),
    background = Color(0xFFF7FAF7),
    surface = Color(0xFFF7FAF7)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF80D6B8),
    onPrimary = Color(0xFF003829),
    secondary = Color(0xFFB4CCC1),
    background = Color(0xFF101411),
    surface = Color(0xFF101411)
)

@Composable
fun OneTapCleanerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    amoledBlack: Boolean = false,
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val colorScheme = when {
        darkTheme && amoledBlack -> DarkColors.copy(
            background = Color.Black,
            surface = Color.Black,
            surfaceContainer = Color.Black
        )
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && darkTheme ->
            dynamicDarkColorScheme(context)
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S ->
            dynamicLightColorScheme(context)
        darkTheme -> DarkColors
        else -> LightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = androidx.compose.material3.Typography(),
        content = content
    )
}

package com.example.mobilestore.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ShopColorScheme = darkColorScheme(
    primary          = Color(0xFFFF6B35),
    onPrimary        = Color.White,
    primaryContainer = Color(0xFF2A1A0F),
    secondary        = Color(0xFFFFFFFF),
    onSecondary      = Color(0xFF121212),
    surface          = Color(0xFF1E1E1E),
    onSurface        = Color(0xFFFFFFFF),
    background       = Color(0xFF121212),
    onBackground     = Color(0xFFFFFFFF),
    error            = Color(0xFFCF6679),
    surfaceVariant   = Color(0xFF2C2C2C),
    onSurfaceVariant = Color(0xFFAAAAAA),
)

@Composable
fun MobileStoreTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ShopColorScheme,
        content = content
    )
}
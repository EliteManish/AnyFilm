package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val EliteDarkColorScheme = darkColorScheme(
    primary = EliteAccentPurple,
    onPrimary = Color.White,
    secondary = EliteSurfaceVariant,
    onSecondary = ElitePrimaryText,
    background = EliteBaseDark,
    onBackground = ElitePrimaryText,
    surface = EliteSurface,
    onSurface = ElitePrimaryText,
    tertiary = EliteBrandRed,
    surfaceVariant = EliteSurfaceVariant,
    onSurfaceVariant = EliteSecondaryText,
    error = EliteBrandRed
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = EliteDarkColorScheme,
        typography = Typography,
        content = content
    )
}

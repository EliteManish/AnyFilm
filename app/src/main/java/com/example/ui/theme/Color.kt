package com.example.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// ElitePlay Warm Cinematic Dark Theme Colors
val ElitePrimaryBg = Color(0xFF2B1D14)
val EliteDeepBg = Color(0xFF120D0A)
val EliteBaseDark = Color(0xFF09090B)
val EliteAccentPurple = Color(0xFFA78BFA)
val ElitePrimaryText = Color(0xFFFFFFFF)
val EliteSecondaryText = Color(0xADFFFFFF) // rgba(255,255,255,0.68)
val EliteMutedText = Color(0x73FFFFFF) // rgba(255,255,255,0.45)
val EliteBrandRed = Color(0xFFEF4444)
val EliteSuccessGreen = Color(0xFF4ADE80)
val EliteSurface = Color(0xFF1A120E)
val EliteSurfaceVariant = Color(0xFF261A13)
val EliteCardBg = Color(0xFF1F150F)
val EliteBorder = Color(0x26A78BFA) // subtle purple glassmorphism border

// Cinematic vertical ambient gradient: 180deg, #2B1D14 0%, #120D0A 35%, #09090B 100%
val EliteCinematicGradient = Brush.verticalGradient(
    colors = listOf(ElitePrimaryBg, EliteDeepBg, EliteBaseDark),
    startY = 0.0f,
    endY = Float.POSITIVE_INFINITY
)

// Legacy compatibility mapping to ElitePlay Theme
val ObsidianDark = ElitePrimaryBg
val ObsidianCard = EliteCardBg
val CinematicRed = EliteBrandRed
val CrimsonRed = EliteBrandRed
val AccentAmber = EliteAccentPurple
val TextPrimary = ElitePrimaryText
val TextSecondary = EliteSecondaryText

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)
val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

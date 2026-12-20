package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = BrandCyanSoft,
    onPrimary = MidnightBg,
    primaryContainer = Color(0xFF0E3A4A),
    onPrimaryContainer = Color(0xFFCFFAFE),
    secondary = BrandIndigoSoft,
    onSecondary = MidnightBg,
    secondaryContainer = Color(0xFF232559),
    onSecondaryContainer = Color(0xFFE0E7FF),
    tertiary = BrandVioletSoft,
    onTertiary = MidnightBg,
    tertiaryContainer = Color(0xFF332060),
    onTertiaryContainer = Color(0xFFEDE9FE),
    background = MidnightBg,
    onBackground = MidnightOnSurface,
    surface = MidnightSurface,
    onSurface = MidnightOnSurface,
    surfaceVariant = MidnightSurfaceVariant,
    onSurfaceVariant = MidnightOnSurfaceVariant,
    surfaceContainerLowest = MidnightBg,
    surfaceContainerLow = MidnightSurface,
    surfaceContainer = MidnightSurfaceVariant,
    surfaceContainerHigh = MidnightSurfaceHigh,
    surfaceContainerHighest = Color(0xFF253559),
    outline = MidnightOutline,
    outlineVariant = Color(0xFF1F2E4B),
    error = BrandError,
    errorContainer = BrandErrorContainer,
    onErrorContainer = BrandOnErrorContainer,
)

private val LightColorScheme = lightColorScheme(
    primary = BrandIndigo,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE0E7FF),
    onPrimaryContainer = Color(0xFF1E1B4B),
    secondary = BrandCyan,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFCFFAFE),
    onSecondaryContainer = Color(0xFF083344),
    tertiary = BrandViolet,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFEDE9FE),
    onTertiaryContainer = Color(0xFF2E1065),
    background = CloudBg,
    onBackground = CloudOnSurface,
    surface = CloudSurface,
    onSurface = CloudOnSurface,
    surfaceVariant = CloudSurfaceVariant,
    onSurfaceVariant = CloudOnSurfaceVariant,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFF8FAFC),
    surfaceContainer = CloudSurfaceVariant,
    surfaceContainerHigh = Color(0xFFE2E8F0),
    surfaceContainerHighest = Color(0xFFD6DEEC),
    outline = CloudOutline,
    outlineVariant = Color(0xFFE2E8F0),
    error = BrandError,
)

/**
 * Shared Netwerk Go brand gradient brushes matching the launcher emblem.
 */
object NetwerkGoGradients {
    val primaryBrand: Brush = Brush.linearGradient(
        colors = listOf(BrandCyan, BrandIndigo, BrandViolet),
    )

    val subtleBrandStroke: Brush = Brush.linearGradient(
        colors = listOf(
            BrandCyan.copy(alpha = 0.55f),
            BrandIndigo.copy(alpha = 0.45f),
            BrandViolet.copy(alpha = 0.55f),
        ),
    )

    val midnightHero: Brush = Brush.linearGradient(
        colors = listOf(
            Color(0xFF0B1120),
            Color(0xFF141E3A),
            Color(0xFF1E1B4B),
        ),
    )

    val brandAura: Brush = Brush.horizontalGradient(
        colors = listOf(
            BrandCyan.copy(alpha = 0.16f),
            BrandIndigo.copy(alpha = 0.14f),
            BrandViolet.copy(alpha = 0.16f),
        ),
    )
}

@Composable
fun NetwerkGoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = NetwerkGoTypography,
        shapes = NetwerkGoShapes,
        content = content,
    )
}

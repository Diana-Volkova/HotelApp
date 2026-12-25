package com.diai.hotelapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Green80,
    onPrimary = Green20,
    primaryContainer = Green30,
    onPrimaryContainer = Green90,

    secondary = Teal80,
    onSecondary = Teal20,
    secondaryContainer = Teal30,
    onSecondaryContainer = Teal90,

    tertiary = Amber80,
    onTertiary = Amber20,
    tertiaryContainer = Amber30,
    onTertiaryContainer = Amber90,

    background = DarkBackground,
    onBackground = DarkText,

    surface = DarkSurface,
    onSurface = DarkText,

    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkSecondaryText,

    surfaceContainerLowest = DarkBackground,
    surfaceContainerLow = DarkSurface,
    surfaceContainer = DarkSurface,
    surfaceContainerHigh = DarkSurfaceVariant,
    surfaceContainerHighest = DarkSurfaceVariant,

    outline = DarkOutline,
    outlineVariant = DarkSurfaceVariant,

    error = ErrorDark,
    onError = Color(0xFF690005),
    errorContainer = ErrorContainerDark,
    onErrorContainer = Color(0xFFFFDAD6),

    inverseSurface = LightSurface,
    inverseOnSurface = LightText,
    inversePrimary = Green40,

    scrim = Color.Black
)

private val LightColorScheme = lightColorScheme(
    primary = Green40,
    onPrimary = Color.White,
    primaryContainer = Green90,
    onPrimaryContainer = Green10,

    secondary = Teal40,
    onSecondary = Color.White,
    secondaryContainer = Teal90,
    onSecondaryContainer = Teal20,

    tertiary = Amber40,
    onTertiary = Color.White,
    tertiaryContainer = Amber90,
    onTertiaryContainer = Amber20,

    background = LightBackground,
    onBackground = LightText,

    surface = LightSurface,
    onSurface = LightText,

    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightSecondaryText,

    surfaceContainerLowest = Color.White,
    surfaceContainerLow = LightBackground,
    surfaceContainer = LightSurface,
    surfaceContainerHigh = LightSurfaceVariant,
    surfaceContainerHighest = LightSurfaceVariant,

    outline = LightOutline,
    outlineVariant = LightSurfaceVariant,

    error = ErrorLight,
    onError = Color.White,
    errorContainer = ErrorContainerLight,
    onErrorContainer = Color(0xFF410002),

    inverseSurface = DarkSurface,
    inverseOnSurface = DarkText,
    inversePrimary = Green80,

    scrim = Color.Black
)

@Composable
fun profitColor(): Color =
    if (isSystemInDarkTheme()) ProfitDark else ProfitLight

@Composable
fun profitContainerColor(): Color =
    if (isSystemInDarkTheme()) {
        ProfitContainerDark
    } else {
        ProfitContainerLight
    }

@Composable
fun lossColor(): Color =
    if (isSystemInDarkTheme()) LossDark else LossLight

@Composable
fun lossContainerColor(): Color =
    if (isSystemInDarkTheme()) {
        LossContainerDark
    } else {
        LossContainerLight
    }

@Composable
fun HotelAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = HotelShapes,
        content = content
    )
}
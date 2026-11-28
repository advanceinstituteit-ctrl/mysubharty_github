package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val SvsuLightColorScheme = lightColorScheme(
    primary = DeepNavy,
    onPrimary = Color.White,
    primaryContainer = DeepNavyContainer,
    onPrimaryContainer = DeepNavyDark,
    secondary = HeritageSaffron,
    onSecondary = Color.White,
    secondaryContainer = HeritageSaffronContainer,
    onSecondaryContainer = HeritageSaffronDarkContainer,
    tertiary = ScholarEmerald,
    onTertiary = Color.White,
    tertiaryContainer = ScholarEmeraldContainer,
    onTertiaryContainer = Color(0xFF063827),
    background = WarmParchment,
    onBackground = InkPrimary,
    surface = WarmParchment,
    onSurface = InkPrimary,
    surfaceVariant = WarmSurfaceHigh,
    onSurfaceVariant = InkSecondary,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = WarmSurfaceLow,
    surfaceContainer = WarmSurfaceLow,
    surfaceContainerHigh = WarmSurfaceHigh,
    outline = WarmOutline,
    outlineVariant = Color(0xFFE5DEC9),
    error = AlertCrimson,
    onError = Color.White,
    errorContainer = AlertCrimsonContainer,
    onErrorContainer = Color(0xFF410002)
)

private val SvsuDarkColorScheme = darkColorScheme(
    primary = Color(0xFF9EC5F8),
    onPrimary = DeepNavyDark,
    primaryContainer = Color(0xFF203A5C),
    onPrimaryContainer = DeepNavyContainer,
    secondary = HeritageSaffronLight,
    onSecondary = Color(0xFF4A1F03),
    secondaryContainer = HeritageSaffronDarkContainer,
    onSecondaryContainer = HeritageSaffronContainer,
    tertiary = ScholarEmeraldLight,
    onTertiary = Color(0xFF003826),
    tertiaryContainer = Color(0xFF0B523A),
    onTertiaryContainer = ScholarEmeraldContainer,
    background = DarkCanvas,
    onBackground = InkLightPrimary,
    surface = DarkCanvas,
    onSurface = InkLightPrimary,
    surfaceVariant = DarkSurfaceHigh,
    onSurfaceVariant = InkLightSecondary,
    surfaceContainerLowest = Color(0xFF0A1019),
    surfaceContainerLow = DarkSurfaceLow,
    surfaceContainer = DarkSurfaceLow,
    surfaceContainerHigh = DarkSurfaceHigh,
    outline = DarkOutline,
    outlineVariant = Color(0xFF25354A),
    error = AlertCrimsonLight,
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = AlertCrimsonContainer
)

val SvsuShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun SvsuCampusTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) SvsuDarkColorScheme else SvsuLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = SvsuShapes,
        content = content
    )
}

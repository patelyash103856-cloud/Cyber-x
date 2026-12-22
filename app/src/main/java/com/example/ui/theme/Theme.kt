package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val CyberXDarkColorScheme = darkColorScheme(
    primary = NeonCyan,
    onPrimary = ObsidianVoid,
    primaryContainer = ElectricBlue,
    onPrimaryContainer = IceWhite,
    secondary = MetallicGold,
    onSecondary = ObsidianVoid,
    secondaryContainer = GoldSubtle,
    onSecondaryContainer = GoldBright,
    tertiary = ElectricBlueBright,
    onTertiary = IceWhite,
    background = ObsidianVoid,
    onBackground = IceWhite,
    surface = DeepNavy,
    onSurface = IceWhite,
    surfaceVariant = SurfaceCard,
    onSurfaceVariant = SlateMuted,
    outline = DividerNavy,
    outlineVariant = CyanSubtle,
    error = AlertCrimson,
    onError = ObsidianVoid,
    errorContainer = CrimsonSubtle,
    onErrorContainer = AlertCrimson
)

val CyberXShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun CyberXTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = CyberXDarkColorScheme,
        typography = CyberXTypography,
        shapes = CyberXShapes,
        content = content
    )
}

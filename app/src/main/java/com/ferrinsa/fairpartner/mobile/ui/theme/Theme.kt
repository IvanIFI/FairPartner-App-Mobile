package com.ferrinsa.fairpartner.mobile.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = FairPartnerPrimary,
    secondary = FairPartnerSecondary,
    tertiary = FairPartnerTertiary,

    background = FairPartnerBackground,
    surface = FairPartnerSurface,
    surfaceVariant = FairPartnerSurfaceVariant,

    primaryContainer = FairPartnerPrimaryContainer,

    error = FairPartnerError,

    onPrimary = FairPartnerOnPrimary,
    onSecondary = FairPartnerOnPrimary,
    onTertiary = FairPartnerOnPrimaryContainer,

    onBackground = FairPartnerOnBackground,
    onSurface = FairPartnerOnSurface,
    onSurfaceVariant = FairPartnerOnSurfaceVariant,
    onPrimaryContainer = FairPartnerOnPrimaryContainer,

    outline = FairPartnerOutline
)

@Composable
fun FairPartnerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
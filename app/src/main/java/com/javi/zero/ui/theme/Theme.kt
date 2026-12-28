package com.javi.zero.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val ZeroColorScheme = darkColorScheme(
    primary = ZeroPrimary,
    onPrimary = ZeroTextPrimary,

    secondary = ZeroSecondary,
    onSecondary = ZeroBackground,

    tertiary = ZeroAccent,
    onTertiary = ZeroBackground,

    background = ZeroBackground,
    onBackground = ZeroTextPrimary,

    surface = ZeroSurface,
    onSurface = ZeroTextPrimary,

    surfaceVariant = ZeroSurfaceVariant,
    onSurfaceVariant = ZeroTextSecondary,

    error = ZeroError,
    onError = ZeroBackground
)

@Composable
fun ZeroTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ZeroColorScheme,
        typography = Typography,
        content = content
    )
}
package com.mindmatrix.shilpakala.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val ShilpaKalaColorScheme = lightColorScheme(
    primary = SandstonePrimary,
    secondary = SandstoneSecondary,
    background = OffWhiteBackground,
    surface = SurfaceColor,
    onPrimary = SurfaceColor,
    onSecondary = CharcoalText,
    onBackground = CharcoalText,
    onSurface = CharcoalText
)

@Composable
fun ShilpaKalaTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = ShilpaKalaColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

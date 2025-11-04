package br.edu.utfpr.rollthedice.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.wear.compose.material.Colors
import androidx.wear.compose.material.MaterialTheme

private val BlueLightWearColors  = Colors(
    primary = BlueLightPrimary,
    onPrimary = BlueLightOnPrimary,
    surface = BlueLightSurface,
    onSurface = BlueLightOnSurface,
    background = BlueLightBackground,
    secondary = Blue400,
    onSecondary = Color.White
)

private val BlueDarkWearColors  = Colors(
    primary = BlueDarkPrimary,
    onPrimary = BlueDarkOnPrimary,
    surface = BlueDarkSurface,
    onSurface = BlueDarkOnSurface,
    background = BlueDarkBackground,
    secondary = Blue300,
    onSecondary = Color.Black
)

@Composable
fun RollTheDiceTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val wearColors = if (darkTheme) {
        BlueDarkWearColors
    } else {
        BlueLightWearColors
    }

    MaterialTheme(
        colors = wearColors,
        content = content
    )
}
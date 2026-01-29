package com.example.bakumeter_simulator.ui.theme

import androidx.annotation.DrawableRes
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.bakumeter_simulator.R

enum class BakuganAttribute(
    val color: Color,
    @DrawableRes val iconRes: Int,
    val onColor: Color = Color.White
) {
    PYRUS(PyrusRed, R.drawable.pyrus),
    AQUOS(AquosBlue, R.drawable.aquos),
    HAOS(HaosWhite, R.drawable.haos, Color.Black),
    DARKUS(DarkusPurple, R.drawable.darkus),
    SUBTERRA(SubterraBrown, R.drawable.subterra),
    VENTUS(VentusGreen, R.drawable.ventus)
}

@Composable
fun BakuMeter_SimulatorTheme(
    attribute: BakuganAttribute = BakuganAttribute.PYRUS,
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        darkColorScheme(
            primary = attribute.color,
            secondary = BakuganSilver,
            tertiary = BakuganBlack,
            background = BakuganBlack,
            surface = BakuganBlack,
            onPrimary = attribute.onColor,
            onSecondary = BakuganBlack,
            onBackground = Color.White,
            onSurface = Color.White
        )
    } else {
        lightColorScheme(
            primary = attribute.color,
            secondary = BakuganBlack,
            tertiary = BakuganDarkRed,
            background = Color.White,
            surface = Color.White,
            onPrimary = attribute.onColor,
            onSecondary = Color.White,
            onBackground = BakuganBlack,
            onSurface = BakuganBlack
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

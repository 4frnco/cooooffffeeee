
package com.example.p1.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Burdeos80,
    secondary = Azul80,
    tertiary = GrisAzulado80,
    background = FondoOscuro,
    surface = SuperficieOscura,
    onPrimary = Color(0xFF20232B),
    onSecondary = Color(0xFF20232B),
    onTertiary = Color(0xFF20232B),
    onBackground = Color.White,
    onSurface = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = Burdeos40,
    secondary = Azul40,
    tertiary = GrisAzulado40,
    background = FondoClaro,
    surface = SuperficieClara,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF20232B),
    onSurface = Color(0xFF20232B)
)

@Composable
fun P1Theme(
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
        content = content
    )
}

package cz.cvut.fel.zan.moviedb.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme


val LightColors = lightColorScheme(
    primary = CustomPrimary,
    onPrimary = OnPrimary,
    secondary = CustomSecondary,
    onSecondary = OnSecondary,
    background = CustomBackground,
    onBackground = OnBackground,
    surface = CustomSurface,
    onSurface = OnSurface,
    error = CustomError,
    onError = OnError
)

val DarkColors = darkColorScheme(
    primary = CustomPrimaryDark,
    onPrimary = OnPrimaryDark,
    secondary = CustomSecondaryDark,
    onSecondary = OnSecondaryDark,
    background = CustomBackgroundDark,
    onBackground = OnBackgroundDark,
    surface = CustomSurfaceDark,
    onSurface = OnSurfaceDark,
    error = CustomError,
    onError = OnError
)
